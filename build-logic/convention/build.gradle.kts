import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
    `maven-publish`
}

group = providers.gradleProperty("platform.convention.groupId").get()
version = providers.gradleProperty("platformVersion").get()

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
    compileOnly(libs.hilt.gradlePlugin)
    compileOnly(libs.baselineprofile.gradlePlugin)
    compileOnly(libs.detekt.gradlePlugin)
    compileOnly(libs.spotless.gradlePlugin)
    implementation(gradleApi())
}

gradlePlugin {
    plugins {
        register("platformRoot") {
            id = "com.leocheung.platform.root"
            implementationClass = "com.leocheung.platform.convention.PlatformRootConventionPlugin"
        }
        register("platformAndroidApplication") {
            id = "com.leocheung.platform.android.application"
            implementationClass = "com.leocheung.platform.convention.PlatformAndroidApplicationConventionPlugin"
        }
        register("platformAndroidLibrary") {
            id = "com.leocheung.platform.android.library"
            implementationClass = "com.leocheung.platform.convention.PlatformAndroidLibraryConventionPlugin"
        }
        register("platformAndroidFeature") {
            id = "com.leocheung.platform.android.feature"
            implementationClass = "com.leocheung.platform.convention.PlatformAndroidFeatureConventionPlugin"
        }
        register("platformAndroidCompose") {
            id = "com.leocheung.platform.android.compose"
            implementationClass = "com.leocheung.platform.convention.PlatformAndroidComposeConventionPlugin"
        }
        register("platformAndroidHilt") {
            id = "com.leocheung.platform.android.hilt"
            implementationClass = "com.leocheung.platform.convention.PlatformAndroidHiltConventionPlugin"
        }
        register("platformKotlinLibrary") {
            id = "com.leocheung.platform.kotlin.library"
            implementationClass = "com.leocheung.platform.convention.PlatformKotlinLibraryConventionPlugin"
        }
        register("platformVersionAudit") {
            id = "com.leocheung.platform.version.audit"
            implementationClass = "com.leocheung.platform.convention.PlatformVersionAuditPlugin"
        }
        register("platformAndroidBenchmark") {
            id = "com.leocheung.platform.android.benchmark"
            implementationClass = "com.leocheung.platform.convention.PlatformAndroidBenchmarkConventionPlugin"
        }
        register("platformAndroidBaselineProfile") {
            id = "com.leocheung.platform.android.baselineprofile"
            implementationClass = "com.leocheung.platform.convention.PlatformAndroidBaselineProfileConsumerPlugin"
        }
        register("platformQuality") {
            id = "com.leocheung.platform.quality"
            implementationClass = "com.leocheung.platform.convention.PlatformQualityConventionPlugin"
        }
    }
}

publishing {
    publications {
        register<MavenPublication>("convention") {
            from(components["java"])
            artifactId = providers.gradleProperty("platform.convention.artifactId").get()
        }
    }
}

tasks.withType<ValidatePlugins>().configureEach {
    enableStricterValidation = true
    failOnWarning.set(true)
}
