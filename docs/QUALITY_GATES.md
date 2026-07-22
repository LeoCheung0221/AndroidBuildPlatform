# Quality Gates — Detekt + Spotless

## 插件

| ID | 作用 |
|----|------|
| `com.leocheung.platform.quality` | 根工程：Detekt 静态分析 + Spotless 格式化 |

## 用法

Consumer 根 `build.gradle.kts`：

```kotlin
plugins {
    id("com.leocheung.platform.root")
    id("com.leocheung.platform.quality")
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.spotless) apply false
}
```

## 任务

```bash
./gradlew platformQualityCheck   # detekt + spotlessCheck（全树）
./gradlew spotlessApply          # 自动格式化
./gradlew detekt                 # 仅静态分析
```

## 配置

- Detekt：`config/detekt/detekt.yml`（平台仓 SSOT，Consumer 通过 `platform.root.dir` 引用）
- Spotless：Convention Plugin 内统一 ktlint 规则，`platform.ktlint.version` 可覆盖

## CI

`scripts/verify-all.sh` 第 4–5 步强制执行；PR 必须通过 `platformQualityCheck`。

## 与 Detekt 官方 / Spotless 官方的关系

直接使用上游 Gradle 插件（`io.gitlab.arturbosch.detekt`、`com.diffplug.spotless`），平台只做 **统一配置 + 一键任务**，不 fork 工具本身。
