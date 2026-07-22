package com.leocheung.platform.convention

import com.android.build.api.dsl.TestExtension
import com.leocheung.platform.extensions.configureAndroidKotlin
import com.leocheung.platform.extensions.configureKotlinAndroid
import com.leocheung.platform.extensions.platformLibs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

/**
 * Self-instrumenting :benchmark module — Baseline Profile generation + Macrobenchmark.
 * Pattern from Now in Android `benchmark` module.
 */
class PlatformAndroidBenchmarkConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "com.android.test")
            apply(plugin = "org.jetbrains.kotlin.android")
            apply(plugin = "androidx.baselineprofile")

            extensions.configure<TestExtension> {
                configureAndroidKotlin(this@with)
                defaultConfig {
                    minSdk = 28
                    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                }
            }
            configureKotlinAndroid()

            dependencies {
                add("implementation", platformLibs().findLibrary("benchmark-macro-junit4").get())
                add("implementation", platformLibs().findLibrary("androidx-test-runner").get())
                add("implementation", platformLibs().findLibrary("androidx-uiautomator").get())
                add("implementation", platformLibs().findLibrary("androidx-test-ext-junit").get())
            }
        }
    }
}
