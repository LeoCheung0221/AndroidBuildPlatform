package com.leocheung.platform.convention

import com.android.build.api.dsl.ApplicationExtension
import com.leocheung.platform.extensions.configureApplicationDefaults
import com.leocheung.platform.extensions.configureKotlinAndroid
import com.leocheung.platform.extensions.platformLibs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class PlatformAndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "com.android.application")
            apply(plugin = "org.jetbrains.kotlin.android")
            extensions.configure<ApplicationExtension> {
                configureApplicationDefaults(this@with)
            }
            configureKotlinAndroid()
            dependencies {
                add("implementation", platformLibs().findLibrary("androidx-core-ktx").get())
                add("testImplementation", platformLibs().findLibrary("junit").get())
                add("androidTestImplementation", platformLibs().findLibrary("androidx-test-ext-junit").get())
                add("androidTestImplementation", platformLibs().findLibrary("espresso-core").get())
            }
        }
    }
}
