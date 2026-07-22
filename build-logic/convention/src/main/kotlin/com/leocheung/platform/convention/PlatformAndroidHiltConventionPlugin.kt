package com.leocheung.platform.convention

import com.leocheung.platform.extensions.platformLibs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.dependencies

class PlatformAndroidHiltConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "com.google.dagger.hilt.android")
            apply(plugin = "com.google.devtools.ksp")
            dependencies {
                add("implementation", platformLibs().findLibrary("hilt-android").get())
                add("ksp", platformLibs().findLibrary("hilt-compiler").get())
            }
        }
    }
}
