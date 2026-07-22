package com.leocheung.platform.convention

import io.gitlab.arturbosch.detekt.Detekt
import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.withType

/**
 * Root quality gate: Detekt (Kotlin) + Spotless (format) for the whole consumer tree.
 */
class PlatformQualityConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        require(target == target.rootProject) {
            "com.leocheung.platform.quality must be applied to the root project"
        }

        val platformRoot = target.providers.gradleProperty("platform.root.dir").orElse("../..")
        val detektConfig = platformRoot.map { root ->
            target.layout.projectDirectory.dir(root).file("config/detekt/detekt.yml")
        }

        target.apply(plugin = "com.diffplug.spotless")
        target.apply(plugin = "io.gitlab.arturbosch.detekt")

        target.extensions.configure<DetektExtension> {
            buildUponDefaultConfig = true
            allRules = false
            config.setFrom(detektConfig)
            parallel = true
        }

        target.subprojects {
            plugins.withId("org.jetbrains.kotlin.android") {
                apply(plugin = "io.gitlab.arturbosch.detekt")
                extensions.configure<DetektExtension> {
                    buildUponDefaultConfig = true
                    config.setFrom(detektConfig)
                }
            }
            plugins.withId("org.jetbrains.kotlin.jvm") {
                apply(plugin = "io.gitlab.arturbosch.detekt")
                extensions.configure<DetektExtension> {
                    buildUponDefaultConfig = true
                    config.setFrom(detektConfig)
                }
            }
        }

        target.extensions.configure<com.diffplug.gradle.spotless.SpotlessExtension> {
            kotlin {
                target("**/*.kt")
                targetExclude("**/build/**")
                ktlint(
                    target.providers.gradleProperty("platform.ktlint.version").orElse("1.5.0").get(),
                ).editorConfigOverride(
                    mapOf(
                        // @Composable functions use PascalCase (Now in Android / Google convention)
                        "ktlint_standard_function-naming" to "disabled",
                    ),
                )
            }
            kotlinGradle {
                target("**/*.gradle.kts")
                targetExclude("**/build/**")
                ktlint(
                    target.providers.gradleProperty("platform.ktlint.version").orElse("1.5.0").get(),
                )
            }
            format("misc") {
                target("**/*.md", "**/.gitignore", "**/*.toml", "**/*.yml", "**/*.yaml")
                targetExclude("**/build/**")
                trimTrailingWhitespace()
                endWithNewline()
            }
        }

        val qualityCheck = target.tasks.register("platformQualityCheck") {
            group = "platform"
            description = "Run Detekt + Spotless on the consumer project tree"
            dependsOn("detekt", "spotlessCheck")
        }

        target.subprojects.forEach { sub ->
            sub.tasks.matching { it.name == "detekt" }.configureEach {
                qualityCheck.configure { dependsOn(this@configureEach) }
            }
        }

        target.tasks.withType<Detekt>().configureEach {
            reports {
                html.required.set(true)
                xml.required.set(true)
            }
        }
    }
}
