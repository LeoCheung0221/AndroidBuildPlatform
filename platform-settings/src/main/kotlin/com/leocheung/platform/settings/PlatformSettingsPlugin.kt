package com.leocheung.platform.settings

import javax.inject.Inject
import org.gradle.api.GradleException
import org.gradle.api.Plugin
import org.gradle.api.initialization.Settings
import org.gradle.api.initialization.resolve.RepositoriesMode
import org.gradle.api.logging.Logging
import org.gradle.api.model.ObjectFactory
import org.gradle.kotlin.dsl.repositories

/**
 * Consumer Settings plugin:
 * - Resolves Version Catalog from local platform repo or Maven (platform.catalog.mode)
 * - Requires platformVersion in gradle.properties (multi-app matrix pin)
 */
class PlatformSettingsPlugin @Inject constructor(
    private val objects: ObjectFactory,
) : Plugin<Settings> {
    override fun apply(settings: Settings) {
        val platformVersion = settings.providers.gradleProperty("platformVersion").orNull
        if (platformVersion.isNullOrBlank()) {
            throw GradleException(
                "Missing platformVersion in gradle.properties. " +
                    "All matrix apps must pin the same platform release.",
            )
        }

        val mode = settings.providers.gradleProperty("platform.catalog.mode").orElse("local").get()
        val groupId = settings.providers.gradleProperty("platform.groupId")
            .orElse("com.leocheung.platform")
        val catalogArtifact = settings.providers.gradleProperty("platform.catalog.artifactId")
            .orElse("version-catalog")

        settings.dependencyResolutionManagement {
            repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
            repositories {
                google()
                mavenCentral()
                mavenLocal()
            }
            versionCatalogs {
                create("libs") {
                    when (mode) {
                        "local" -> {
                            val catalogFile = settings.rootDir.resolve("../../gradle/libs.versions.toml")
                            if (!catalogFile.exists()) {
                                throw GradleException(
                                    "Local catalog not found: ${catalogFile.absolutePath}. " +
                                        "Clone android-build-platform or set platform.catalog.mode=maven",
                                )
                            }
                            from(objects.fileCollection().from(catalogFile))
                        }
                        "maven" -> {
                            val mavenVersion = settings.providers.gradleProperty("platform.maven.version")
                                .orElse(platformVersion)
                            from("${groupId.get()}:${catalogArtifact.get()}:${mavenVersion.get()}")
                        }
                        else -> throw GradleException(
                            "Unknown platform.catalog.mode=$mode (expected local|maven)",
                        )
                    }
                }
            }
        }

        settings.lifecycleLog("platform-settings: mode=$mode platformVersion=$platformVersion")
    }
}

private fun Settings.lifecycleLog(message: String) {
    Logging.getLogger(PlatformSettingsPlugin::class.java).lifecycle(message)
}
