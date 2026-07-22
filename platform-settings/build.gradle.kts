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

gradlePlugin {
    plugins {
        register("platformSettings") {
            id = "com.leocheung.platform.settings"
            implementationClass = "com.leocheung.platform.settings.PlatformSettingsPlugin"
        }
        register("platformBuildCache") {
            id = "com.leocheung.platform.buildcache"
            implementationClass = "com.leocheung.platform.settings.PlatformBuildCacheSettingsPlugin"
        }
    }
}

publishing {
    publications {
        register<MavenPublication>("settings") {
            from(components["java"])
            artifactId = "platform-settings"
        }
    }
}
