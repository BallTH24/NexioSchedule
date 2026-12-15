plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

// ── Cross-platform KMP source purity ─────────────────────────────────────────

/** Forbidden pattern rule; [appliesTo] filters known safe usages. */
class ForbiddenPattern(
    val name: String,
    val regex: Regex,
    val fix: String,
    val appliesTo: (hasKotlinConcurrentVolatile: Boolean) -> Boolean = { true },
)

abstract class CheckKmpPurityTask : DefaultTask() {
    @get:InputFiles
    abstract val sources: ConfigurableFileCollection

    @get:Input
    abstract val rootPath: Property<String>

    @TaskAction
    fun check() {
        val root = rootPath.get()
        val violations = mutableListOf<String>()
        var scanned = 0

        // asFileTree expands directory contents; .files alone returns directory entries.
        val ktFiles = sources.asFileTree.matching { include("**/*.kt") }.files
            .sortedBy { it.absolutePath }

        for (src in ktFiles) {
            val text = src.readText()
            scanned++
            val hasKotlinConcurrentVolatile = text.contains("import kotlin.concurrent.Volatile")
            val rel = src.absolutePath.removePrefix(root).trimStart('\\', '/')

            text.lines().forEachIndexed { index, line ->
                val trimmed = line.trimStart()
                if (trimmed.startsWith("*") || trimmed.startsWith("//") || trimmed.startsWith("/*")) {
                    return@forEachIndexed
                }
                for (f in FORBIDDEN) {
                    if (f.appliesTo(hasKotlinConcurrentVolatile) && f.regex.containsMatchIn(line)) {
                        violations += "$rel:${index + 1}  [${f.name}]  ${line.trim()}\n        Fix: ${f.fix}"
                    }
                }
            }
        }

        if (violations.isEmpty()) {
            logger.lifecycle("checkKmpPurity: scanned $scanned cross-platform source files, no JVM-only APIs found")
        } else {
            throw GradleException(
                "commonMain/skikoMain contains ${violations.size} JVM-only API usages " +
                    "that compile on Android/JVM but fail on iOS (Kotlin/Native):\n" +
                    violations.joinToString("\n"),
            )
        }
    }

    companion object {
        // Companion object avoids capturing the build script instance in @TaskAction (config cache).
        val FORBIDDEN = listOf(
            ForbiddenPattern(
                "@Volatile (unqualified)",
                Regex("""(?<![\w.])@Volatile\b"""),
                "Use import kotlin.concurrent.Volatile (typealias to kotlin.jvm.Volatile on JVM)",
                appliesTo = { hasKotlinConcurrentVolatile -> !hasKotlinConcurrentVolatile },
            ),
            ForbiddenPattern(
                "synchronized",
                Regex("""(?<![\w.])synchronized\s*[({]"""),
                "Kotlin/Native has no synchronized; use copy-on-write or expect/actual",
            ),
            ForbiddenPattern(
                "Dispatchers.IO",
                Regex("""Dispatchers\s*\.\s*IO\b"""),
                "Internal on Kotlin/Native; use expect val ioDispatcher (Dispatchers.Default on Native)",
            ),
            ForbiddenPattern(
                "java.* import",
                Regex("""(?m)^\s*import\s+java\.""", RegexOption.MULTILINE),
                "java.* is JVM-only; use kotlin.* or expect/actual",
            ),
            ForbiddenPattern(
                "kotlin.jvm.* import (except JvmInline)",
                Regex("""(?m)^\s*import\s+kotlin\.jvm\.(?!JvmInline\b)\w+""", RegexOption.MULTILINE),
                "kotlin.jvm.* is JVM-only except @JvmInline",
            ),
            ForbiddenPattern(
                "System.currentTimeMillis / nanoTime / getProperty",
                Regex("""(?<![\w.])System\s*\.\s*(currentTimeMillis|nanoTime|getProperty|getenv|arraycopy)\b"""),
                "Use kotlinx-datetime Clock.System.now() or expect/actual",
            ),
            ForbiddenPattern(
                "String.format",
                Regex("""(?<![\w.])String\s*\.\s*format\b"""),
                "JVM-only and locale-digit sensitive; use padStart",
            ),
            ForbiddenPattern(
                "String literal .format(...)",
                // Literal only; variable usages rely on iOS compilation checks.
                Regex("\"[^\"]*\"\\s*\\.\\s*format\\("),
                "String.format extension is JVM-only; use padStart or :core formatOneDecimal",
            ),
            ForbiddenPattern(
                "java.util.UUID",
                Regex("""java\s*\.\s*util\s*\.\s*UUID"""),
                "Generate UUID v4 with kotlin.random.Random (see randomUuidV4 in PlatformInfo.kt)",
            ),
            ForbiddenPattern(
                "String.toByteArray()",
                // Literal only; Collection<Byte>.toByteArray() is common API.
                Regex("\"[^\"]*\"\\s*\\.\\s*toByteArray\\(\\)"),
                "String.toByteArray() is JVM-only; use encodeToByteArray()",
            ),
            ForbiddenPattern(
                "::class.java",
                Regex("""::\s*class\s*\.\s*java\b"""),
                "JVM reflection is unavailable on Native; use platform-neutral alternatives",
            ),
            ForbiddenPattern(
                "java.io.*",
                Regex("""(?<![\w.])java\s*\.\s*io\s*\.\s*\w+"""),
                "java.io is unavailable on Native; use ByteArray or expect/actual file APIs",
            ),
            ForbiddenPattern(
                "Thread / ThreadLocal",
                Regex("""(?<![\w.])(Thread|ThreadLocal)\s*[(<]"""),
                "Native lacks JVM Thread/ThreadLocal; use coroutine dispatchers",
            ),
        )
    }
}

val purityCheck = tasks.register<CheckKmpPurityTask>("checkKmpPurity") {
    group = "verification"
    description = "Verify commonMain/skikoMain does not use JVM-only APIs"
    rootPath.set(projectDir.absolutePath)
    val sourceSets = listOf("commonMain", "skikoMain")
    sources.from(
        listOf("core", "ui-shared").flatMap { module ->
            sourceSets.map { set -> file("$module/src/$set") }
        },
    )
}

// ── Mirrored vector drawable consistency ─────────────────────────────────────

abstract class CheckMirroredDrawablesTask : DefaultTask() {
    @get:InputFiles
    abstract val sharedFiles: ConfigurableFileCollection

    @get:InputFiles
    abstract val androidFiles: ConfigurableFileCollection

    @TaskAction
    fun check() {
        val shared = sharedFiles.files.toList()
        val android = androidFiles.files.toList()
        val mismatches = mutableListOf<String>()
        for (i in shared.indices) {
            val a = shared[i]
            val b = android[i]
            // Compare bodies only: first-line header comments point to the counterpart file.
            fun body(f: File) = f.readLines().filterNot { it.trimStart().startsWith("<!--") }
            when {
                !a.exists() || !b.exists() ->
                    mismatches += "${a.name}: missing file (shared=${a.exists()}, android=${b.exists()})"
                body(a) != body(b) ->
                    mismatches += "${a.name}: content drifted; sync both shared and android copies"
            }
        }
        if (mismatches.isNotEmpty()) {
            throw GradleException("Mirrored vector drawables out of sync:\n" + mismatches.joinToString("\n"))
        }
        logger.lifecycle("checkMirroredDrawables: ${shared.size} vector drawable pairs match")
    }
}

val drawableNames = listOf("ic_widget_clock", "ic_widget_location")
val mirroredDrawables = tasks.register<CheckMirroredDrawablesTask>("checkMirroredDrawables") {
    group = "verification"
    description = "Verify composeResources and androidApp/res mirrored vector drawables stay in sync"
    sharedFiles.from(drawableNames.map { file("ui-shared/src/commonMain/composeResources/drawable/$it.xml") })
    androidFiles.from(drawableNames.map { file("androidApp/src/main/res/drawable/$it.xml") })
}

// ── Dependency version pinning ───────────────────────────────────────────────

// Keep one kotlinx-datetime version across all subprojects to prevent LocalDate mismatch.
val pinnedDatetime = "org.jetbrains.kotlinx:kotlinx-datetime:${libs.versions.kotlinxDatetime.get()}"
subprojects {
    configurations.configureEach {
        resolutionStrategy.force(pinnedDatetime)
    }
}

// ── Subproject check hooks ───────────────────────────────────────────────────

subprojects {
    tasks.matching { it.name == "check" }.configureEach {
        dependsOn(purityCheck, mirroredDrawables)
    }
}
