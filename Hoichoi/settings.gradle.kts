pluginManagement {
    repositories {
        // Ketoy SDK (+ its Gradle plugin `dev.ketoy.compiler`) is consumed from
        // mavenLocal at 0.4.18-alpha while iterating locally.
//        mavenLocal()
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
//        mavenLocal()
        google()
        mavenCentral()
    }
}

rootProject.name = "Hoichoi"
include(":app")
