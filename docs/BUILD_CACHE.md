# Remote Build Cache

Gradle 内置 **HTTP Build Cache**，可对接：

- 自建 [Gradle Build Cache Node](https://docs.gradle.org/current/userguide/build_cache.html#sec:build_cache_http)（本仓库 `docker/build-cache-node/`）
- Gradle Develocity（原 Gradle Enterprise）

## 本地启动 Cache Node

```bash
./scripts/start-build-cache.sh
```

默认监听 `http://127.0.0.1:5071/cache/`。

## 启用（gradle.properties）

```properties
platform.buildcache.enabled=true
platform.buildcache.url=http://127.0.0.1:5071/cache/
platform.buildcache.push=true          # CI 写缓存；本地开发 false
platform.buildcache.allowUntrusted=true # 本地 Docker 无 TLS
```

## Settings 插件

Consumer / 平台根 `settings.gradle.kts` 应用：

```kotlin
plugins {
    id("com.leocheung.platform.buildcache")
}
```

与 `com.leocheung.platform.settings` 正交，可独立开关。

## CI 建议

| 场景 | push | enabled |
|------|------|---------|
| PR 验证 | false | true（只读拉缓存） |
| main 合并 | true | true（写入缓存） |
| 本地开发 | false | 可选 |

## 与 Configuration Cache 的关系

本仓库已开启 `org.gradle.configuration-cache=true`。Remote Build Cache 缓存 **Task 输出**；Configuration Cache 缓存 **配置阶段**，两者互补（Gradle 官方文档推荐同时启用）。
