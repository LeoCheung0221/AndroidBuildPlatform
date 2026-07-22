plugins {
    id("com.leocheung.platform.android.benchmark")
}

android {
    namespace = "com.leocheung.sample.shopping.benchmark"
    targetProjectPath = ":app"
}

baselineProfile {
    useConnectedDevices = false
}
