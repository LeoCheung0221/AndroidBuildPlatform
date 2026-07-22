# Changelog

## 1.0.0-SNAPSHOT

- Initial android-build-platform reference implementation
- Version Catalog `gradle/libs.versions.toml` as SSOT
- Convention plugins (application/library/feature/compose/hilt/kotlin)
- Settings plugin for local/maven catalog resolution
- Matrix sample apps: shopping + social
- Scripts: publish-local, bump-platform-version, matrix-audit, verify-all
- Platform version audit task vs `compatibility/matrix.toml`

### Extensions (2026-07)

- **Remote Build Cache**: `com.leocheung.platform.buildcache` + Docker Build Cache Node
- **Baseline Profile + Macrobenchmark**: `apps/shopping/benchmark` + convention plugins
- **Quality gates**: `com.leocheung.platform.quality` (Detekt + Spotless)
- **Dependency automation**: `renovate.json` + `.github/dependabot.yml` + `sync-matrix-toolchain.sh`
