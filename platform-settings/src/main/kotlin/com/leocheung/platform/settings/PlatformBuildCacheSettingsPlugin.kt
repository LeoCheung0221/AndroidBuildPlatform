package com.leocheung.platform.settings

import org.gradle.api.Plugin
import org.gradle.api.initialization.Settings
import org.gradle.api.logging.Logging
import org.gradle.caching.http.HttpBuildCache

/**
 * Configures local + optional HTTP remote build cache (Gradle Build Cache Node / Develocity).
 *
 * Toggle via gradle.properties:
 * - platform.buildcache.enabled
 * - platform.buildcache.url
 * - platform.buildcache.push
 * - platform.buildcache.allowUntrusted (local docker TLS)
 * - platform.buildcache.username / platform.buildcache.password
 */
class PlatformBuildCacheSettingsPlugin : Plugin<Settings> {
    override fun apply(settings: Settings) {
        val enabled = settings.providers.gradleProperty("platform.buildcache.enabled")
            .map { it.toBoolean() }
            .orElse(false)
        val url = settings.providers.gradleProperty("platform.buildcache.url").orNull
        val push = settings.providers.gradleProperty("platform.buildcache.push")
            .map { it.toBoolean() }
            .orElse(false)
        val allowUntrusted = settings.providers.gradleProperty("platform.buildcache.allowUntrusted")
            .map { it.toBoolean() }
            .orElse(true)

        settings.buildCache {
            local {
                isEnabled = true
            }
            if (enabled.get() && !url.isNullOrBlank()) {
                remote(HttpBuildCache::class.java) {
                    isEnabled = true
                    setUrl(url)
                    isPush = push.get()
                    isAllowUntrustedServer = allowUntrusted.get()
                    val username = settings.providers.gradleProperty("platform.buildcache.username").orNull
                    val password = settings.providers.gradleProperty("platform.buildcache.password").orNull
                    if (!username.isNullOrBlank() && password != null) {
                        credentials {
                            this.username = username
                            this.password = password
                        }
                    }
                }
                Logging.getLogger(PlatformBuildCacheSettingsPlugin::class.java).lifecycle(
                    "platform-buildcache: remote={} push={}",
                    url,
                    push.get(),
                )
            }
        }
    }
}
