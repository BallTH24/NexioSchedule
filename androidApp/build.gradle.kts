import java.net.HttpURLConnection
import java.net.URI
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

// ── Signing: Gradle property -> environment variable -> keystore.properties ──

val keystoreProperties = providers.fileContents(
    rootProject.layout.projectDirectory.file("keystore.properties"),
).asText.map { text -> Properties().apply { text.reader().use { load(it) } } }

fun keyMaterial(name: String): String? =
    (project.findProperty(name) as String?)?.takeIf { it.isNotBlank() }
        ?: System.getenv(name)?.takeIf { it.isNotBlank() }
        ?: keystoreProperties.orNull?.getProperty(name)?.takeIf { it.isNotBlank() }

val signingStoreFile = keyMaterial("RELEASE_STORE_FILE")
    ?.let { rootProject.file(it) }
    ?.takeIf { it.isFile }
val hasSigningKey = signingStoreFile != null

android {
    namespace = "com.haooz.chedule"
    // Compose 1.13 / Material3 1.5 AAR metadata requires compileSdk >= 37.1
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.haooz.chedule.th"
        minSdk = 26
        targetSdk = 37
        versionCode = 217
        versionName = "2.1.2-th"

        ndk {
            abiFilters += "arm64-v8a"
        }
    }

    flavorDimensions += "dist"
    productFlavors {
        create("github") {
            dimension = "dist"
            buildConfigField("boolean", "IS_STORE_BUILD", "false")
        }
        create("getapps") {
            dimension = "dist"
            buildConfigField("boolean", "IS_STORE_BUILD", "true")
        }
    }

    signingConfigs {
        // Created only when keystore file exists so assembleRelease can build unsigned in CI.
        if (hasSigningKey) {
            create("haooz") {
                storeFile = signingStoreFile
                storePassword = keyMaterial("RELEASE_STORE_PASSWORD")
                keyAlias = keyMaterial("RELEASE_KEY_ALIAS")
                keyPassword = keyMaterial("RELEASE_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            if (hasSigningKey) signingConfig = signingConfigs.getByName("haooz")
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
        // Sign debug and release with the same key so installs preserve app data.
        debug {
            if (hasSigningKey) signingConfig = signingConfigs.getByName("haooz")
        }
    }

    packaging {
        dex.useLegacyPackaging = true
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "/META-INF/DEPENDENCIES"
            excludes += "/META-INF/LICENSE"
            excludes += "/META-INF/LICENSE.txt"
            excludes += "/META-INF/NOTICE"
            excludes += "/META-INF/NOTICE.txt"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        aidl = true
        buildConfig = true
    }
}

composeCompiler {
    stabilityConfigurationFiles.set(listOf(project.layout.projectDirectory.file("compose-stability.conf")))
}

// miuix replaced by NexioUI; exclude transitive deps to avoid R8 duplicates.
configurations.all {
    exclude(group = "top.yukonga.miuix.kmp", module = "miuix-ui-android")
    exclude(group = "top.yukonga.miuix.kmp", module = "miuix-squircle")
}

dependencies {
    implementation(project(":core"))
    implementation(project(":ui-shared"))
    implementation(libs.softglass)

    // Xiaomi Wearable (watch interconnect)
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar", "*.aar"))))

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // Desktop viewport injection before page scripts
    implementation(libs.androidx.webkit)
    // Back event handling (required by NexioUI NavigationBack)
    implementation(libs.navigationevent.compose)

    // AGSL annotations / Monet color utilities
    implementation(libs.annotations)
    implementation(libs.materialKolor.utilities)

    implementation(libs.gson)

    // Built-in baseline profile to reduce cold-start JIT jank
    implementation(libs.androidx.profileinstaller)

    implementation(libs.shizuku.api)
    implementation(libs.shizuku.provider)
    implementation(libs.okhttp)
    // Cloud MCP client unit tests (OkHttp interceptor mock, no real network calls)
    testImplementation("junit:junit:4.13.2")

    debugImplementation(libs.androidx.compose.ui.tooling)
}

// ── Edu index sync task (disabled for Thailand & Global build) ───────────────

tasks.register<DefaultTask>("downloadEduIndex") {
    group = "eduimport"
    description = "Sync school_index_ai.json into assets/eduloader"
    val assetsDir = layout.projectDirectory.dir("src/main/assets/eduloader").asFile
    val okhttpUserAgent = "okhttp/${libs.versions.okhttp.get()}"
    outputs.upToDateWhen { false }
    doLast {
        assetsDir.mkdirs()

        fun fetch(fileName: String, urls: List<String>) {
            val target = assetsDir.resolve(fileName)
            for (url in urls) {
                try {
                    val connection = (URI(url).toURL().openConnection() as HttpURLConnection).apply {
                        instanceFollowRedirects = true
                        setRequestProperty("User-Agent", okhttpUserAgent)
                        setRequestProperty("Accept", "*/*")
                        connectTimeout = 15_000
                        readTimeout = 30_000
                    }
                    if (connection.contentType?.lowercase()?.contains("text/html") == true) {
                        throw RuntimeException("Received HTML page instead of binary/JSON asset")
                    }
                    connection.inputStream.use { input ->
                        target.outputStream().use { output -> input.copyTo(output) }
                    }
                    println("[EduIndex] Fetched $fileName -> ${target.absolutePath}")
                    return
                } catch (e: Exception) {
                    println("[EduIndex] $fileName fetch failed ($url): ${e.message}")
                }
            }
            println("[EduIndex] All sources failed for $fileName (keeping bundled index)")
        }

        fetch(
            "school_index_ai.json",
            listOf("https://raw.githubusercontent.com/HaoZai000/edu-ai-dock/main/index/school_index.json"),
        )
    }
}

// ── Rust JNI native library ──────────────────────────────────────────────────

val rustCargoDir = rootProject.layout.projectDirectory.dir("native/nexio-native")

val rustCargoBinary: String? = sequenceOf(
    System.getenv("CARGO_HOME")?.let { File(it, "bin/cargo") },
    File(System.getProperty("user.home"), ".cargo/bin/cargo"),
).filterNotNull().firstOrNull { it.canExecute() }?.absolutePath

val rustNdkDir: File? = sequenceOf(
    System.getenv("ANDROID_NDK_HOME"),
    System.getenv("ANDROID_NDK_ROOT"),
).filterNotNull().map(::File).firstOrNull { it.isDirectory }
    ?: File(
        System.getenv("ANDROID_HOME")
            ?: File(System.getProperty("user.home"), "Library/Android/sdk").absolutePath,
        "ndk",
    ).listFiles()?.filter { it.isDirectory }?.maxByOrNull { it.name }

val rustJniLibsDir = layout.buildDirectory.dir("rustJniLibs")

val buildRustJniLibs = tasks.register<Exec>("buildRustJniLibs") {
    group = "rust"
    description = "Compile libnexio_native.so (arm64-v8a) via cargo-ndk"
    workingDir = rustCargoDir.asFile
    inputs.dir(rustCargoDir.dir("src"))
    inputs.file(rustCargoDir.file("Cargo.toml"))
    outputs.dir(rustJniLibsDir)
    environment("ANDROID_NDK_HOME", rustNdkDir?.absolutePath ?: "")
    commandLine(
        rustCargoBinary ?: "cargo",
        "ndk", "-t", "arm64-v8a", "--platform", "26",
        "-o", rustJniLibsDir.get().asFile.absolutePath,
        "build", "--release",
    )
}

// Rust native library is required at runtime; fail preBuild when toolchain is missing.
// Disable only at configuration time so `gradlew tasks` / IDE sync stay usable.
if (rustCargoBinary == null || rustNdkDir == null) {
    buildRustJniLibs.configure { enabled = false }
    tasks.configureEach {
        if (name == "preBuild") {
            doFirst {
                throw GradleException(
                    "Missing cargo or Android NDK to build libnexio_native.so. " +
                        "Install Rust + cargo-ndk + Android NDK and retry.",
                )
            }
        }
    }
}

android {
    // Include built native library from build directory without writing .so to source tree.
    sourceSets["main"].jniLibs.directories.add(rustJniLibsDir.get().asFile.absolutePath)
}

tasks.configureEach {
    when (name) {
        "preBuild" -> dependsOn(buildRustJniLibs)
    }
}
