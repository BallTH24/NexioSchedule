#!/usr/bin/env python3
"""Audit ThaiCatalog coverage & placeholder parity against upstream `*Str.kt` files.

Run after `git merge upstream/master` to detect:
1. New or edited `L(...)`/`Lp(...)` strings not yet in `ThaiCatalogPart*.kt`
2. Stale entries in `ThaiCatalogPart*.kt` no longer present in `*Str.kt`
3. Placeholder (`%s`, `%d`, `%N$s`) mismatches between EN and TH
"""
from __future__ import annotations

import argparse
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
STR_GLOBS = [
    "ui-shared/src/commonMain/kotlin/com/haooz/chedule/i18n/*Str.kt",
    "androidApp/src/main/java/com/haooz/chedule/i18n/*Str.kt",
    "desktopApp/src/jvmMain/kotlin/com/haooz/chedule/i18n/*Str.kt",
]
CATALOG_GLOB = "ui-shared/src/commonMain/kotlin/com/haooz/chedule/i18n/th/ThaiCatalogPart*.kt"

# Technical literals / native language autonyms intentionally identical across locales
PASSTHROUGH_ALLOWLIST = {
    "简体中文",
    "繁體中文（台灣）",
    "繁體中文（香港）",
    "日本語",
    "English",
    "ไทย",
    "Open-Meteo",
    "https://…/v1",
    "sk-...",
}

PLACEHOLDER_RE = re.compile(r"%(?:\d+\$)?[sd]")


def skip_ws_comments(s: str, i: int) -> int:
    n = len(s)
    while i < n:
        if s[i].isspace():
            i += 1
        elif s.startswith("//", i):
            j = s.find("\n", i)
            i = n if j == -1 else j + 1
        elif s.startswith("/*", i):
            j = s.find("*/", i + 2)
            i = n if j == -1 else j + 2
        else:
            break
    return i


def read_string_expr(s: str, i: int):
    start = i
    n = len(s)
    while i < n and s[i] == "$":
        i += 1
    if s.startswith('"""', i):
        i += 3
        end = s.find('"""', i)
        if end == -1:
            return None, start
        return s[start : end + 3], end + 3
    if i < n and s[i] == '"':
        i += 1
        while i < n:
            if s[i] == "\\":
                i += 2
            elif s[i] == '"':
                i += 1
                break
            else:
                i += 1
        return s[start:i], i
    return None, start


def eval_kotlin_string_expr(expr: str) -> str:
    """Evaluates concatenated pure Kotlin string literals (`"..."` / `$$"..."`)."""
    out = []
    i = 0
    n = len(expr)
    while i < n:
        if expr[i].isspace() or expr[i] == "+":
            i += 1
            continue
        dollars = 0
        while i < n and expr[i] == "$":
            dollars += 1
            i += 1
        if i < n and expr[i] == '"':
            i += 1
            buf = []
            while i < n:
                ch = expr[i]
                if ch == "\\" and i + 1 < n:
                    nxt = expr[i + 1]
                    if nxt == "n":
                        buf.append("\n")
                    elif nxt == "t":
                        buf.append("\t")
                    elif nxt == "r":
                        buf.append("\r")
                    elif nxt == "u" and i + 5 < n:
                        buf.append(chr(int(expr[i + 2 : i + 6], 16)))
                        i += 4
                    else:
                        buf.append(nxt)
                    i += 2
                elif ch == '"':
                    i += 1
                    break
                else:
                    buf.append(ch)
                    i += 1
            out.append("".join(buf))
        else:
            raise ValueError(f"Unsupported string expr near: {expr[i:i+40]}")
    return "".join(out)


def split_args(src: str, start_after_paren: int) -> list[str]:
    args, cur, depth, i, n = [], [], 1, start_after_paren, len(src)
    while i < n and depth > 0:
        j = skip_ws_comments(src, i)
        if j != i:
            i = j
            continue
        c = src[i]
        if c == "(":
            depth += 1
            cur.append(c)
            i += 1
        elif c == ")":
            depth -= 1
            if depth == 0:
                s = "".join(cur).strip()
                if s:
                    args.append(s)
                break
            cur.append(c)
            i += 1
        elif c == "," and depth == 1:
            s = "".join(cur).strip()
            if s:
                args.append(s)
            cur = []
            i += 1
        elif c in ('"', "$") and (c == '"' or (i + 1 < n and src[i + 1] in ('"', "$"))):
            expr, nxt = read_string_expr(src, i)
            if expr is not None:
                cur.append(expr)
                i = nxt
            else:
                cur.append(c)
                i += 1
        else:
            cur.append(c)
            i += 1
    return args


def collect_str_entries() -> dict[tuple[str, str], list[str]]:
    found: dict[tuple[str, str], list[str]] = {}
    for pattern in STR_GLOBS:
        for path in sorted(ROOT.glob(pattern)):
            src = path.read_text(encoding="utf-8")
            rel = path.relative_to(ROOT)
            for m in re.finditer(r"(?<![A-Za-z0-9_])(Lp?)\s*\(", src):
                fn = m.group(1)
                args = split_args(src, m.end())
                pos, named = [], {}
                for a in args:
                    eq = re.match(r"^([A-Za-z_][A-Za-z0-9_]*)\s*=\s*(.+)$", a, flags=re.S)
                    if eq:
                        named[eq.group(1)] = eq.group(2).strip()
                    else:
                        pos.append(a)
                zh_raw = named.get("zh", pos[0] if len(pos) > 0 else None)
                en_raw = (
                    named.get("en", pos[1] if len(pos) > 1 else None)
                    if fn == "L"
                    else named.get("enOther", pos[2] if len(pos) > 2 else None)
                )
                th_inline = named.get("th")
                if not zh_raw or not en_raw or th_inline:
                    continue
                zh = eval_kotlin_string_expr(zh_raw)
                en = eval_kotlin_string_expr(en_raw)
                if en in PASSTHROUGH_ALLOWLIST or zh == en:
                    continue
                found.setdefault((zh, en), []).append(str(rel))
    return found


def collect_catalog_entries() -> dict[tuple[str, str], str]:
    catalog: dict[tuple[str, str], str] = {}
    for path in sorted(ROOT.glob(CATALOG_GLOB)):
        src = path.read_text(encoding="utf-8")
        for m in re.finditer(r"(?<![A-Za-z0-9_])put\s*\(", src):
            args = split_args(src, m.end())
            if len(args) != 3:
                continue
            zh = eval_kotlin_string_expr(args[0])
            en = eval_kotlin_string_expr(args[1])
            th = eval_kotlin_string_expr(args[2])
            catalog[(zh, en)] = th
    return catalog


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--strict", action="store_true", help="Exit non-zero if any upstream string is missing from ThaiCatalog")
    args = parser.parse_args()

    str_entries = collect_str_entries()
    catalog = collect_catalog_entries()

    missing = [(k, locs[0]) for k, locs in str_entries.items() if k not in catalog]
    stale = [k for k in catalog if k not in str_entries]
    mismatched = []
    for (_, en), th in catalog.items():
        if sorted(PLACEHOLDER_RE.findall(en)) != sorted(PLACEHOLDER_RE.findall(th)):
            mismatched.append((en, th))

    print(f"Upstream L/Lp entries: {len(str_entries)}")
    print(f"ThaiCatalog entries:   {len(catalog)}")
    print(f"Missing in catalog:    {len(missing)}")
    print(f"Stale in catalog:      {len(stale)}")
    print(f"Placeholder mismatches:{len(mismatched)}")

    for (zh, en), loc in missing[:25]:
        print(f"  MISSING [{loc}]: zh={zh!r} | en={en!r}")
    for zh, en in stale[:15]:
        print(f"  STALE: zh={zh!r} | en={en!r}")
    for en, th in mismatched[:10]:
        print(f"  PLACEHOLDER MISMATCH: en={en!r} | th={th!r}")

    if mismatched:
        return 1
    if args.strict and missing:
        return 1
    return 0


if __name__ == "__main__":
    sys.exit(main())
