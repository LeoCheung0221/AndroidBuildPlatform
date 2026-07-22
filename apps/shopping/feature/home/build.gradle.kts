plugins {
    id("com.leocheung.platform.android.feature")
}

android {
    namespace = "com.leocheung.sample.shopping.feature.home"
}

dependencies {
    implementation(project(":core:common"))
}
