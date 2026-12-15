pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io") {
            content { includeGroupByRegex("com\\.github\\.HaoZai000.*") }
        }
    }
}

rootProject.name = "NexioSchedule"

/**
 * Use composite build when local source is available so library edits apply immediately;
 * otherwise fall back to JitPack coordinates.
 * JitPack coordinates differ from the library group, so explicit substitution is required.
 */
fun includeLocalBuild(dir: String, module: String, projectPath: String) {
    val source = file(dir)
    if (!source.resolve("build.gradle.kts").exists()) return
    includeBuild(source) {
        dependencySubstitution {
            substitute(module(module)).using(project(projectPath))
        }
    }
}

includeLocalBuild("../softglass", "com.github.HaoZai000.SoftGlass:softglass", ":")
includeLocalBuild("../nexioui", "com.github.HaoZai000.NexioUI:nexioui", ":nexioui")

include(":androidApp")
include(":core")
include(":ui-shared")
include(":desktopApp")
