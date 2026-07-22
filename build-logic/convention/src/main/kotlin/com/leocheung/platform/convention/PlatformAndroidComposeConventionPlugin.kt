package com.leocheung.platform.convention

import com.android.build.api.dsl.CommonExtension
import com.leocheung.platform.extensions.platformLibs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class PlatformAndroidComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "org.jetbrains.kotlin.plugin.compose")
            pluginManager.withPlugin("com.android.base") {
                extensions.configure<CommonExtension<*, *, *, *, *, *>>("android") {
                    buildFeatures { compose = true }
                }
            }
            dependencies {
                val bom = platformLibs().findLibrary("compose-bom").get()
                add("implementation", platform(bom))
                add("implementation", platformLibs().findLibrary("compose-ui").get())
                add("implementation", platformLibs().findLibrary("compose-material3").get())
                add("implementation", platformLibs().findLibrary("androidx-lifecycle-runtime-compose").get())
                add("implementation", platformLibs().findLibrary("androidx-activity-compose").get())
                add("debugImplementation", platformLibs().findLibrary("compose-ui-tooling-preview").get())
            }
        }
    }
}
