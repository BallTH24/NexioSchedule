// Desktop client (Compose Desktop / JVM), sharing :ui-shared and :core with :androidApp.

import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.kotlin.compose)
}

// ── Rust pixel ops (Desktop) ─────────────────────────────────────────────────

val rustCrateDir = rootProject.layout.projectDirectory.dir("native/nexio-native")
val rustCargoBinary: String? = sequenceOf(
    System.getenv("CARGO_HOME")?.let { File(it, "bin/cargo") },
    File(System.getProperty("user.home"), ".cargo/bin/cargo"),
).filterNotNull().firstOrNull { it.canExecute() }?.absolutePath

val rustHostTarget = run {
    val os = System.getProperty("os.name").lowercase()
    val arch = System.getProperty("os.arch").lowercase()
    when {
        os.contains("mac") && (arch == "aarch64" || arch == "arm64") -> "aarch64-apple-darwin"
        os.contains("mac") -> "x86_64-apple-darwin"
        os.contains("win") -> "x86_64-pc-windows-msvc"
        else -> "x86_64-unknown-linux-gnu"
    }
}
val rustHostLibName = when {
    rustHostTarget.endsWith("windows-msvc") -> "nexio_native.dll"
    rustHostTarget.endsWith("darwin") -> "libnexio_native.dylib"
    else -> "libnexio_native.so"
}

val buildRustDesktop = tasks.register<Exec>("buildRustDesktop") {
    group = "rust"
    description = "Compile desktop native library ($rustHostTarget) via cargo"
    workingDir = rustCrateDir.asFile
    inputs.dir(rustCrateDir.dir("src"))
    inputs.file(rustCrateDir.file("Cargo.toml"))
    outputs.file(rustCrateDir.file("target/$rustHostTarget/release/$rustHostLibName"))
    commandLine(
        rustCargoBinary ?: error("Missing cargo; cannot build desktop Rust native library"),
        "build", "--release", "--lib", "--target", rustHostTarget,
    )
}

val copyRustDesktop = tasks.register<Copy>("copyRustDesktop") {
    group = "rust"
    description = "Copy desktop native library into resources"
    dependsOn(buildRustDesktop)
    from(rustCrateDir.file("target/$rustHostTarget/release/$rustHostLibName"))
    into(layout.buildDirectory.dir("generated/rust/native"))
}

tasks.matching { it.name == "jvmProcessResources" }.configureEach {
    dependsOn(copyRustDesktop)
    (this as ProcessResources)
        .from(layout.buildDirectory.dir("generated/rust"))
}

kotlin {
    jvm {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }

    sourceSets {
        jvmMain.dependencies {
            implementation(project(":ui-shared"))
            implementation(project(":core"))
            implementation(libs.softglass)
            implementation(libs.compose.ui)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.jna)
            // Desktop has no ViewModelStoreOwner; provided by the host.
            implementation(libs.jetbrains.lifecycle.viewmodel)
            implementation(libs.jetbrains.lifecycle.viewmodel.compose)
            // :core api dependencies are excluded from desktop runtime classpath; declare explicitly.
            implementation(libs.kotlinx.datetime)
        }
    }
}

compose.desktop {
    application {
        mainClass = "com.haooz.chedule.desktop.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Msi, TargetFormat.Dmg, TargetFormat.Deb)
            packageName = "Nexio Schedule"
            packageVersion = "1.0.0"
            description = "Nexio Schedule Desktop"
        }
    }
}
