pluginManagement {
    includeBuild("../../build-logic")
    includeBuild("../../platform-settings") {
        name = "platform-settings-plugins"
    }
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
        mavenLocal()
    }
}

plugins {
    id("com.leocheung.platform.settings")
    id("com.leocheung.platform.buildcache")
}

rootProject.name = "social-app"

include(":app")
include(":feature:feed")
include(":core:common")
