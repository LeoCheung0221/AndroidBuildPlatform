package com.leocheung.platform.convention

import com.android.build.api.dsl.LibraryExtension
import com.leocheung.platform.extensions.configureKotlinAndroid
import com.leocheung.platform.extensions.configureLibraryDefaults
import com.leocheung.platform.extensions.platformLibs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class PlatformAndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "com.android.library")
            apply(plugin = "org.jetbrains.kotlin.android")
            extensions.configure<LibraryExtension> {
                configureLibraryDefaults(this@with)
            }
            configureKotlinAndroid()
            dependencies {
                add("implementation", platformLibs().findLibrary("androidx-core-ktx").get())
                add("testImplementation", platformLibs().findLibrary("junit").get())
            }
        }
    }
}
