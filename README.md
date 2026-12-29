<div align="center">

<img src="docs/picture/app-icon.jpg" width="96" alt="Nexio Schedule" />

# Nexio Schedule (Thailand &amp; Global)

**One timetable, two views · Liquid Glass · Offline-first · Android &amp; Xiaomi Watch S4**

Week Grid &amp; Timeline views with customizable appearance, local SQLite storage (`nexio.db`), Global WebDAV backup, Thai &amp; Global holiday calendars, and real-time Xiaomi Watch S4 synchronization.

[![Stars](https://img.shields.io/github/stars/BallTH24/NexioSchedule?style=flat-square&color=yellow)](https://github.com/BallTH24/NexioSchedule/stargazers)
[![Downloads](https://img.shields.io/github/downloads/BallTH24/NexioSchedule/total?style=flat-square&color=orange)](https://github.com/BallTH24/NexioSchedule/releases)
[![Latest Release](https://img.shields.io/github/v/release/BallTH24/NexioSchedule?style=flat-square&color=blue)](https://github.com/BallTH24/NexioSchedule/releases/latest)
[![License](https://img.shields.io/badge/license-AGPL--3.0-black?style=flat-square)](LICENSE)

**Android 8.0+ (API 26+)** · Version: `v2.2.0-th` · Package: `com.haooz.chedule.th` · Website: [ballth24.github.io/NexioSchedule](https://ballth24.github.io/NexioSchedule/) · Maintainer: [@BallTH24](https://github.com/BallTH24) · Instagram: [@ball_dev_](https://www.instagram.com/ball_dev_/)

</div>

---

## Key Features (Thailand &amp; Global Edition)

- **Bilingual UI (EN / TH)**: Full English and Thai interface (`System / English / ไทย`) with Thai-safe typography and smart course/room abbreviations.
- **Thai &amp; Global Holidays**: Built-in Thailand public holidays (`date.nager.at/api/v3/PublicHolidays/{year}/TH`), Global public holidays (`US`), and custom exam periods.
- **Open-Meteo Weather**: Privacy-friendly global weather forecasts powered by Open-Meteo (all mainland China backends and telemetry endpoints removed).
- **Timetable Import &amp; AI OCR**:
  - **Multimodal Photo / PDF OCR Import** via Global BYOK (`Gemini`, `GPT`, `Claude`, `Grok`, `OpenRouter`, or custom OpenAI-compatible endpoints)
  - **Thai School &amp; University Presets** (SGS &amp; Reg portals) via built-in WebView
  - **File &amp; Share Import / Export**: JSON &amp; ICS (`.ics`) calendar export
- **Backup &amp; Sync**: Local device backups and standard WebDAV sync (Nextcloud, Synology, or any WebDAV server).
- **Reminders &amp; Live Capsules**: Configurable pre-class, next-day, and in-class notifications, optional Do Not Disturb automation, and Xiaomi Super Island support.
- **Wearable Sync (Protocol v4.2)**: Syncs full semester schedules, holidays, and daily overrides to [NexioSchedule-for-MiBand](https://github.com/BallTH24/NexioSchedule-for-MiBand) (Xiaomi Watch S4 / Band Pro) with automatic chunked transfer (`replace_chunk`), live `mm:ss` countdowns, break progress, and two-way quick actions (`snooze_reminder`, `cancel_class_today`).
- **Home Screen Widgets**: 2×2 Course Reminders, Standard/Tablet Today's Courses, Today &amp; Tomorrow, and Material You / Monet dynamic colors (Android 12+).

---

## Tech Stack

Kotlin Multiplatform + Compose Multiplatform across 4 Gradle modules (`androidApp`, `ui-shared`, `core`, `desktopApp`):

| Layer | Technology |
|---|---|
| Language / Build | Kotlin, AGP, Gradle |
| Cross-platform UI | Compose Multiplatform (Android / Desktop / iOS) |
| Components &amp; Glass | [NexioUI](https://github.com/HaoZai000/NexioUI), [SoftGlass](https://github.com/HaoZai000/SoftGlass) |
| Native Rust Ops | `native/nexio-native` (`libnexio_native.so` via `cargo-ndk`) |
| Local Database | SQLDelight (`nexio.db`) |
| Networking | OkHttp (Android) / `HttpURLConnection` (JVM) / `NSURLSession` (iOS) |

---

## Download &amp; Install

Download the latest signed APK from [Releases](https://github.com/BallTH24/NexioSchedule/releases/latest) (parallel-installable alongside upstream via `com.haooz.chedule.th`).

To sync with **Xiaomi Watch S4**, also install the matching `.rpk` signed with the same keystore from [NexioSchedule-for-MiBand](https://github.com/BallTH24/NexioSchedule-for-MiBand/tree/main/downloads).

---

## Build &amp; Test from Source

Requirements: **JDK 26**, **Android SDK 37**, and **Rust + `cargo-ndk` + Android NDK**.

```bash
# Strict i18n catalog verification (EN <-> TH parity)
python3 tools/check_i18n_sync.py --strict

# Run JVM & Android unit tests
./gradlew :core:jvmTest :ui-shared:jvmTest :androidApp:testDebugUnitTest

# Build Release APK (with R8 shrinking)
./gradlew :androidApp:assembleRelease

# Verification gates (KMP purity + drawable parity + tests + debug build)
./gradlew checkKmpPurity checkMirroredDrawables :core:jvmTest :ui-shared:check :androidApp:assembleDebug
```

---

## Credits &amp; Upstream Attribution

- **Thailand &amp; Global Fork Maintainer**: Chitsanuphong Thongyingmak ([@BallTH24](https://github.com/BallTH24) · Instagram [@ball_dev_](https://www.instagram.com/ball_dev_/))
- **Contributors**: [@Boat1245](https://github.com/Boat1245) (CI &amp; automation support)
- **Website &amp; Privacy Policy**: [https://ballth24.github.io/NexioSchedule/](https://ballth24.github.io/NexioSchedule/) · [Privacy Policy](https://ballth24.github.io/NexioSchedule/privacy.html)
- **Upstream Original App**: [HaoZai000/NexioSchedule](https://github.com/HaoZai000/NexioSchedule)
- **Libraries**:
  - [SoftGlass](https://github.com/HaoZai000/softglass) &amp; [NexioUI](https://github.com/HaoZai000/NexioUI) by HaoZai000
  - [Miuix](https://github.com/compose-miuix-ui/miuix) by Yukonga
  - [OkHttp](https://github.com/square/okhttp) by Square
  - [Shizuku](https://github.com/RikkaApps/Shizuku) by RikkaApps

---

## License

Licensed under the **[GNU Affero General Public License v3.0](LICENSE)** (`AGPL-3.0`). Any modified or network-hosted distribution must preserve attribution and provide complete corresponding source code under AGPL-3.0.
