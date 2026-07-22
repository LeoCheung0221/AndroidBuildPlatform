package com.leocheung.platform.extensions

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension

internal fun Project.platformLibs(): VersionCatalog =
    extensions.getByType<VersionCatalogsExtension>().named("libs")

internal fun Project.compileSdkVersion(): Int =
    platformLibs().findVersion("compileSdk").get().requiredVersion.toInt()

internal fun Project.minSdkVersion(): Int =
    platformLibs().findVersion("minSdk").get().requiredVersion.toInt()

internal fun Project.targetSdkVersion(): Int =
    platformLibs().findVersion("targetSdk").get().requiredVersion.toInt()

internal fun CommonExtension<*, *, *, *, *, *>.configureAndroidKotlin(project: Project) {
    compileSdk = project.compileSdkVersion()
    defaultConfig {
        minSdk = project.minSdkVersion()
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    lint {
        abortOnError = true
        warningsAsErrors = false
    }
}

internal fun Project.configureKotlinAndroid() {
    extensions.configure<KotlinAndroidProjectExtension> {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
}

internal fun ApplicationExtension.configureApplicationDefaults(project: Project) {
    configureAndroidKotlin(project)
    defaultConfig {
        targetSdk = project.targetSdkVersion()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
}

internal fun LibraryExtension.configureLibraryDefaults(project: Project) {
    configureAndroidKotlin(project)
    defaultConfig {
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    testOptions {
        unitTests.isIncludeAndroidResources = true
    }
}
