# Consumer App Integration

## Prerequisites

- JDK 17+
- Android SDK API 35
- Clone platform repo: `git clone https://github.com/LeoCheung0221/AndroidBuildPlatform.git`

Place your app under `apps/<your-app>/` or clone the platform beside your existing repo and set `platform.root.dir`.

## Mode A — Local composite (platform team dev)

`apps/shopping` is the reference layout.

```kotlin
// settings.gradle.kts
pluginManagement {
    includeBuild("../../build-logic")
    includeBuild("../../platform-settings") {
        name = "platform-settings-plugins"
    }
}
plugins {
    id("com.leocheung.platform.settings")
    id("com.leocheung.platform.buildcache")  // optional
}
```

```properties
# gradle.properties
platformVersion=1.0.0-SNAPSHOT
platform.catalog.mode=local
platform.root.dir=../..
```

```kotlin
// root build.gradle.kts
plugins {
    id("com.leocheung.platform.root")
    id("com.leocheung.platform.quality")
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.spotless) apply false
    // ... other apply false for AGP/Kotlin/Hilt/KSP
}

// app/build.gradle.kts
plugins {
    id("com.leocheung.platform.android.application")
    id("com.leocheung.platform.android.compose")
    id("com.leocheung.platform.android.hilt")
    id("com.leocheung.platform.version.audit")
}
```

## Mode B — Maven consumer (business app repos)

```bash
./scripts/publish-local.sh   # or CI publish to company Nexus
```

```properties
platform.catalog.mode=maven
platform.maven.version=1.0.0-SNAPSHOT
```

Settings plugin resolves `com.leocheung.platform:version-catalog:…` from mavenLocal/Nexus.

## Register new app in matrix

1. Add entry to `compatibility/apps-registry.toml`
2. Set same `platformVersion` in app `gradle.properties`
3. Run `./scripts/matrix-audit.sh`

## Verify integration

```bash
./scripts/verify-all.sh
```
