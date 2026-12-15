// Shared UI module: commonMain for Android / Desktop, framework for iOS.
@file:OptIn(org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi::class)

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kmp.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.kotlin.compose)
}

compose.resources {
    // Explicitly set package name independently of Gradle rootProject.name.
    packageOfResClass = "com.haooz.chedule.uishared.resources"
    // :androidApp accesses Res directly, so publicResClass must be true.
    publicResClass = true
}

// iOS disabled by default (enable with -Pnexio.ios=true).
val enableIos = (project.findProperty("nexio.ios") as? String)?.toBoolean() ?: false

// ── Rust pixel ops (iOS) ────────────────────────────────────────────────────

val rustCrateDir = rootProject.layout.projectDirectory.dir("native/nexio-native")
val rustCargoBinary: String? = sequenceOf(
    System.getenv("CARGO_HOME")?.let { File(it, "bin/cargo") },
    File(System.getProperty("user.home"), ".cargo/bin/cargo"),
).filterNotNull().firstOrNull { it.canExecute() }?.absolutePath

val rustIosTargets = mapOf(
    "iosArm64" to "aarch64-apple-ios",
    "iosSimulatorArm64" to "aarch64-apple-ios-sim",
)
val rustIosTasks = rustIosTargets.mapValues { (_, rustTarget) ->
    tasks.register<Exec>(
        "buildRustIos" + rustTarget.split('-').joinToString("") { it.replaceFirstChar(Char::uppercaseChar) },
    ) {
        group = "rust"
        description = "Compile libnexio_native.a ($rustTarget) via cargo"
        workingDir = rustCrateDir.asFile
        inputs.dir(rustCrateDir.dir("src"))
        inputs.file(rustCrateDir.file("Cargo.toml"))
        outputs.file(rustCrateDir.file("target/$rustTarget/release/libnexio_native.a"))
        commandLine(
            rustCargoBinary ?: error("Missing cargo; cannot build iOS Rust native library"),
            "build", "--release", "--target", rustTarget,
        )
    }
}
if (enableIos) {
    tasks.matching { it.name.startsWith("link") && it.name.contains("Ios") }.configureEach {
        dependsOn(rustIosTasks.values)
    }
}

kotlin {
    // Desktop / iOS / Harmony share Skiko backend; Android uses androidMain.
    applyDefaultHierarchyTemplate {
        common {
            group("skiko") {
                withJvm()
                if (enableIos) withIos()
            }
        }
    }

    android {
        namespace = "com.haooz.chedule.uishared"
        // Compose 1.13 AAR metadata requires compileSdk >= 37.1
        compileSdk {
            version = release(37) {
                minorApiLevel = 1
            }
        }
        minSdk = 26
        // CMP 1.8+ androidLibrary requires explicit androidResources.enable = true.
        androidResources.enable = true
        // Enable host tests so commonTest runs on JVM.
        withHostTest {}
    }
    jvm()

    if (enableIos) {
        listOf(
            iosArm64() to "aarch64-apple-ios",
            iosSimulatorArm64() to "aarch64-apple-ios-sim",
        ).forEach { (target, rustTarget) ->
            target.binaries.framework {
                baseName = "NexioShared"
                isStatic = true
            }
            target.compilations.getByName("main").cinterops.create("nexio") {
                // def and headers live inside the crate dir so core / ui-shared / Harmony share them.
                definitionFile = rustCrateDir.file("nexio.def").asFile
                includeDirs(rustCrateDir.dir("include").asFile)
                extraOpts(
                    "-libraryPath",
                    rustCrateDir.dir("target/$rustTarget/release").asFile.absolutePath,
                )
            }
        }
    }

    sourceSets {
        // Portable sources shared with HarmonyOS builds while preserving internal visibility.
        commonMain {
            kotlin.srcDir("src/portable/kotlin")
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }

        // Shader smoke tests need Skia runtime compiler.
        jvmTest.dependencies {
            implementation(libs.compose.ui)
            implementation(libs.compose.foundation)
        }

        commonMain.dependencies {
            implementation(libs.compose.foundation)
            implementation(libs.compose.ui)
            implementation(libs.compose.material3)
            // Res / painterResource used directly by :androidApp; must be api.
            api(libs.compose.components.resources)
            implementation(libs.compottie)
            api(libs.softglass)
            api(libs.nexioui)
            api(project(":core"))
            implementation(libs.materialKolor.utilities)

            // Texture blur used on About page only; exclude miuix-ui.
            // Copy catalog provider before excluding.
            implementation(libs.miuix.blur.get().copy()) {
                exclude(group = "top.yukonga.miuix.kmp", module = "miuix-ui")
            }
            implementation(libs.jetbrains.lifecycle.viewmodel)
            implementation(libs.jetbrains.lifecycle.viewmodel.compose)
        }
    }
}

// Android share card reads from :androidApp assets; composeResources copy is for iOS / Harmony.
tasks.configureEach {
    if (name == "copyAndroidMainComposeResourcesToAndroidAssets") {
        doLast {
            outputs.files.files.forEach { dir ->
                dir.resolve(
                    "composeResources/com.haooz.chedule.uishared.resources/drawable/share_card_template.png",
                ).delete()
            }
        }
    }
}

// Skiko uses System.load; required on JDK 24+ to avoid restricted method warnings.
tasks.withType<org.gradle.api.tasks.testing.Test>().configureEach {
    jvmArgs("--enable-native-access=ALL-UNNAMED")
}
