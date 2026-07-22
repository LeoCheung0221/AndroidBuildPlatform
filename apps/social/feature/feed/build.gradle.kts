plugins {
    id("com.leocheung.platform.android.feature")
}

android {
    namespace = "com.leocheung.sample.social.feature.feed"
}

dependencies {
    implementation(project(":core:common"))
}
