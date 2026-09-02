# Android Build Platform

[![Verify](https://github.com/LeoCheung0221/AndroidBuildPlatform/actions/workflows/verify.yml/badge.svg)](https://github.com/LeoCheung0221/AndroidBuildPlatform/actions/workflows/verify.yml)

Multi-App matrix **Gradle infrastructure** reference: Version Catalog + Convention Plugins + Semver governance + quality gates.

> Patterns from [Now in Android](https://github.com/android/nowinandroid) build-logic + Gradle official Version Catalog + industry multi-App matrix practice. **Not** a leak of any single company's internal repo.

## Clone

```bash
git clone https://github.com/LeoCheung0221/AndroidBuildPlatform.git
cd AndroidBuildPlatform
```

## Maven coordinates (local)

| Artifact | Coordinate |
|----------|------------|
| Version Catalog | `com.leocheung.platform:version-catalog:1.0.0-SNAPSHOT` |
| Convention plugins | `com.leocheung.platform.gradle:android-convention:1.0.0-SNAPSHOT` |
| Settings plugin | `com.leocheung.platform.gradle:platform-settings:1.0.0-SNAPSHOT` |

## Plugin IDs

| ID | Purpose |
|----|---------|
| `com.leocheung.platform.settings` | Consumer Settings: catalog local/maven + pin check |
| `com.leocheung.platform.buildcache` | HTTP remote build cache (Build Cache Node) |
| `com.leocheung.platform.root` | Root project governance |
| `com.leocheung.platform.android.application` | App shell |
| `com.leocheung.platform.android.library` | Android library |
| `com.leocheung.platform.android.feature` | library + compose + hilt |
| `com.leocheung.platform.android.compose` | Compose BOM + bundle |
| `com.leocheung.platform.android.hilt` | Hilt + KSP |
| `com.leocheung.platform.android.benchmark` | Baseline Profile + Macrobenchmark test module |
| `com.leocheung.platform.android.baselineprofile` | App-side profile merge |
| `com.leocheung.platform.kotlin.library` | Pure Kotlin JVM |
| `com.leocheung.platform.version.audit` | Matrix semver + toolchain log |
| `com.leocheung.platform.quality` | Detekt + Spotless gate |

## Quick start

```bash
chmod +x scripts/*.sh gradlew
./scripts/verify-all.sh          # 6-step full loop (audit + quality + build)
./scripts/publish-local.sh       # publish to ~/.m2/repository
./scripts/matrix-audit.sh        # fail on version drift
./scripts/sync-matrix-toolchain.sh --check
./scripts/start-build-cache.sh   # optional local HTTP cache node
```

Open in Android Studio: **File → Open →** repo root, or `apps/shopping` for consumer-only view.

## Layout

```
gradle/libs.versions.toml       # SSOT
build-logic/convention/         # Convention plugins
platform-settings/              # Settings + Build Cache plugins
version-catalog/                # Maven publish module
compatibility/                  # matrix.toml + apps-registry.toml
config/detekt/                  # Detekt SSOT
docker/build-cache-node/        # Self-hosted HTTP cache
apps/shopping|social/           # Matrix sample consumers
scripts/                        # bump / audit / verify / publish / sync
.github/dependabot.yml          # GitHub dependency automation
renovate.json                   # Renovate (GitLab / advanced)
docs/                           # Naming + integration + release + extensions
```

## Docs

- [docs/NAMING_CONVENTIONS.md](docs/NAMING_CONVENTIONS.md)
- [docs/CONSUMER_INTEGRATION.md](docs/CONSUMER_INTEGRATION.md)
- [docs/RELEASE_PROCESS.md](docs/RELEASE_PROCESS.md)
- [docs/BUILD_CACHE.md](docs/BUILD_CACHE.md)
- [docs/QUALITY_GATES.md](docs/QUALITY_GATES.md)
- [docs/BENCHMARK.md](docs/BENCHMARK.md)
- [docs/DEPENDENCY_AUTOMATION.md](docs/DEPENDENCY_AUTOMATION.md)

## License

Apache License 2.0 — see [LICENSE](LICENSE).

## Ritmora monorepo

在 APM 工作区中作为 **构建平台参考实现** 时，跨仓产品规划见 [../../docs/ritmora-build-infra-strategy.md](../../docs/ritmora-build-infra-strategy.md)（规划稿，暂不实施）。
