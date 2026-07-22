plugins {
    id("com.leocheung.platform.android.application")
    id("com.leocheung.platform.android.compose")
    id("com.leocheung.platform.android.hilt")
    id("com.leocheung.platform.android.baselineprofile")
    id("com.leocheung.platform.version.audit")
}

android {
    namespace = "com.leocheung.sample.shopping"
    defaultConfig {
        applicationId = "com.leocheung.sample.shopping"
        versionCode = 1
        versionName = "1.0.0"
    }
}

baselineProfile {
    mergeIntoMain = true
}

dependencies {
    implementation(project(":feature:home"))
    baselineProfile(project(":benchmark"))
}
