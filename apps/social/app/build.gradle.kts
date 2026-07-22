plugins {
    id("com.leocheung.platform.android.application")
    id("com.leocheung.platform.android.compose")
    id("com.leocheung.platform.android.hilt")
    id("com.leocheung.platform.version.audit")
}

android {
    namespace = "com.leocheung.sample.social"
    defaultConfig {
        applicationId = "com.leocheung.sample.social"
        versionCode = 1
        versionName = "1.0.0"
    }
}

dependencies {
    implementation(project(":feature:feed"))
}
