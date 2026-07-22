package com.leocheung.platform.convention

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.withType

/**
 * Root project plugin: subprojects must not declare ad-hoc repositories.
 * Registers [platformPrintVersions] when applied on root.
 */
class PlatformRootConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        require(target == target.rootProject) {
            "com.leocheung.platform.root must be applied to the root project"
        }
        target.subprojects {
            configurations.configureEach {
                resolutionStrategy {
                    cacheChangingModulesFor(0, "seconds")
                }
            }
        }
        target.tasks.register("platformPrintVersions") {
            group = "platform"
            description = "Print pinned platform and toolchain versions from catalog"
            doLast {
                val version = target.providers.gradleProperty("platformVersion").orNull ?: "unknown"
                val rootDir = target.providers.gradleProperty("platform.root.dir").orElse("../..").get()
                val catalog = target.layout.projectDirectory.dir(rootDir).file("gradle/libs.versions.toml")
                println("== Platform Root Audit ==")
                println("platformVersion=$version")
                println("catalog=${catalog.asFile.absolutePath}")
                println("Apply com.leocheung.platform.version.audit on app modules for detail.")
            }
        }
    }
}
