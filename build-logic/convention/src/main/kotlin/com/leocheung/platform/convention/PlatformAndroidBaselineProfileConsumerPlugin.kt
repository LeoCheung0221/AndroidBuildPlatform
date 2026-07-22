package com.leocheung.platform.convention

import com.leocheung.platform.extensions.platformLibs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.dependencies

/**
 * App-side Baseline Profile consumer: merges generated profiles into release APK.
 */
class PlatformAndroidBaselineProfileConsumerPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "androidx.baselineprofile")
            dependencies {
                add("implementation", platformLibs().findLibrary("profileinstaller").get())
            }
        }
    }
}
