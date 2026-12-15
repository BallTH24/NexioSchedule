// Cross-platform shared data layer (KMP).

import org.gradle.api.tasks.testing.Test

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kmp.library)
    alias(libs.plugins.sqldelight)
}

sqldelight {
    databases {
        create("NexioDatabase") {
            packageName.set("com.haooz.chedule.data.db")
            // Migration baseline: run generateCommonMainNexioDatabaseSchema before schema bumps.
            schemaOutputDirectory.set(file("src/commonMain/sqldelight/databases"))
            // Fail compilation on missing migrations to avoid runtime data loss.
            verifyMigrations.set(true)
        }
    }
}

kotlin {
    compilerOptions {
        // AiClient / AiTransport use expect/actual classes (still Beta in Kotlin).
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }
    android {
        namespace = "com.haooz.chedule.core"
        // Compose 1.13 AAR metadata requires compileSdk >= 37.1
        compileSdk {
            version = release(37) {
                minorApiLevel = 1
            }
        }
        minSdk = 26
        withHostTest {}
    }
    jvm()

    // iOS disabled by default (enable with -Pnexio.ios=true).
    val enableIos = (project.findProperty("nexio.ios") as? String)?.toBoolean() ?: false
    if (enableIos) {
        listOf(
            iosArm64() to "aarch64-apple-ios",
            iosSimulatorArm64() to "aarch64-apple-ios-sim",
        ).forEach { (target, rustTarget) ->
            target.compilations.getByName("main") {
                cinterops.create("applesysctl") {
                    definitionFile.set(project.file("src/nativeInterop/cinterop/apple-sysctl.def"))
                    packageName = "applesysctl"
                }
                // AI envelope crypto via Rust (see native/nexio-native/src/ai_crypto.rs).
                // Static library built by :ui-shared buildRustIos*; core declares binding only;
                // final linking happens in the upper NexioShared framework.
                cinterops.create("nexio") {
                    definitionFile.set(rootProject.file("native/nexio-native/nexio.def"))
                    includeDirs(rootProject.file("native/nexio-native/include"))
                    extraOpts(
                        "-libraryPath",
                        rootProject.file("native/nexio-native/target/$rustTarget/release").absolutePath,
                    )
                }
            }
        }
    }

    sourceSets {
        // Use real secret file when present; otherwise fall back to empty stub.
        // Uses fileContents instead of exists() so key changes invalidate config cache.
        val secretKey = layout.projectDirectory.file(
            "src/accessKeySecret/kotlin/com/haooz/chedule/data/platform/AccessKey.kt",
        )
        commonMain {
            kotlin.srcDir(
                providers.fileContents(secretKey).asText.map { true }.orElse(false).map { exists ->
                    if (exists) "src/accessKeySecret/kotlin" else "src/accessKeyFallback/kotlin"
                },
            )
        }

        // Android and Desktop share java.io.File implementations.
        androidMain {
            kotlin.srcDir("src/jvmShared/kotlin")
        }
        jvmMain {
            kotlin.srcDir("src/jvmShared/kotlin")
        }

        commonMain.dependencies {
            // Exposed in public signatures; must be api.
            api(libs.kotlinx.datetime)
            api(libs.kotlinx.coroutines.core)
            api(libs.kotlinx.serialization.json)
            implementation(libs.sqldelight.runtime)
        }

        androidMain.dependencies {
            // Networking via OkHttp; Ktor pulls conflicting coroutines/datetime versions.
            implementation(libs.okhttp)
            implementation(libs.sqldelight.android.driver)
        }

        jvmMain.dependencies {
            implementation(libs.sqldelight.sqlite.driver)
        }

        if (enableIos) {
            iosMain.dependencies {
                implementation(libs.sqldelight.native.driver)
            }
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation(libs.kotlinx.coroutines.test)
        }

        // JVM-only: Gson parity for ScheduleCodec and SQL verification for course rows.
        jvmTest.dependencies {
            implementation(libs.gson)
            implementation(libs.sqldelight.sqlite.driver)
        }
    }
}

tasks.withType<Test>().configureEach {
    // sqlite-jdbc uses System.load; required on JDK 24+ to avoid restricted method warnings.
    jvmArgs("--enable-native-access=ALL-UNNAMED")
    testLogging {
        events("passed", "failed", "skipped")
        showStandardStreams = false
    }
}

// These 3 tests depend on device fields or Application lifecycle unavailable on Android host tests.
tasks.withType<Test>().matching { it.name == "testAndroidHostTest" }.configureEach {
    filter {
        excludeTestsMatching("com.haooz.chedule.data.PlatformInfoTest")
        excludeTestsMatching("com.haooz.chedule.data.StatsReporterPayloadTest")
        excludeTestsMatching("com.haooz.chedule.data.DataFetcherLogicTest")
    }
}
