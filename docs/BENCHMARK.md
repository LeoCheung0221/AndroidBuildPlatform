# Baseline Profile + Macrobenchmark

参考 [Now in Android benchmark 模块](https://github.com/android/nowinandroid/tree/main/benchmark)。

## 插件

| ID | 模块 | 作用 |
|----|------|------|
| `com.leocheung.platform.android.benchmark` | `:benchmark` | 自插桩测试模块 + Baseline Profile 生成 + Macrobenchmark |
| `com.leocheung.platform.android.baselineprofile` | `:app` | 合并 profile 到 APK + ProfileInstaller |

## 样例（apps/shopping）

```
apps/shopping/
  app/          ← baselineProfile(project(":benchmark"))
  benchmark/    ← StartupBaselineProfile + StartupBenchmark
```

`benchmark/gradle.properties`：

```properties
android.experimental.self-instrumenting=true
```

## 常用命令

```bash
# 编译 benchmark 模块（CI / verify-all，无需设备；不触发 profile 生成）
./gradlew -p apps/shopping :benchmark:compileNonMinifiedReleaseSources

# 生成 Baseline Profile（需模拟器或 managed device）
./gradlew -p apps/shopping :benchmark:generateBaselineProfile

# Macrobenchmark（需 release 或可测 debug + 设备）
./gradlew -p apps/shopping :benchmark:connectedBenchmarkReleaseAndroidTest
```

## verify-all 策略

只跑 `:benchmark:assemble`（编译闭环），**不**跑需要设备的 generate/connected 测试。
