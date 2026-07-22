package com.leocheung.platform.convention

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply

/**
 * Feature module = library + compose + hilt (Now in Android feature.impl 组合模式).
 */
class PlatformAndroidFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "com.leocheung.platform.android.library")
            apply(plugin = "com.leocheung.platform.android.compose")
            apply(plugin = "com.leocheung.platform.android.hilt")
        }
    }
}
