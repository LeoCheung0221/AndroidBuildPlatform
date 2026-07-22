# Dependency Automation — Renovate + Dependabot

## 双轨策略

| 工具 | 配置 | 适用 |
|------|------|------|
| **Renovate** | `renovate.json` | 自建 GitLab / 需 postUpgradeTasks |
| **Dependabot** | `.github/dependabot.yml` | GitHub 原生 |

两者均扫描 `gradle/libs.versions.toml`（Gradle Version Catalog 官方支持）。

## Catalog 升级后同步 matrix

Renovate 在 catalog PR 合并前执行：

```bash
bash scripts/sync-matrix-toolchain.sh
```

将 `compatibility/matrix.toml` 的 `[toolchain]` 与 catalog SSOT 对齐。

本地校验（CI 第 2 步）：

```bash
./scripts/sync-matrix-toolchain.sh --check
```

## platformVersion 发版

**不**交给 Renovate 自动 bump — 走人工/脚本：

```bash
./scripts/bump-platform-version.sh 1.1.0
./scripts/matrix-audit.sh
```

`renovate.json` 中 `platform-matrix` 规则 `enabled: false`，避免 drift。

## 启用 Renovate

1. 安装 [Renovate GitHub App](https://github.com/apps/renovate) 或 GitLab equivalent
2. 合并本仓库 `renovate.json`
3. 打开 Dependency Dashboard 批准首批 PR

## 启用 Dependabot

推送 `.github/dependabot.yml` 后 GitHub 自动 weekly 扫描。

## 面试一句话

> Catalog 交给 Renovate/Dependabot 提 PR；`platformVersion` 和兼容矩阵走平台组 Semver 脚本；catalog bump 后 `sync-matrix-toolchain.sh` 保证 matrix.toml 与 toml SSOT 一致，CI `matrix-audit` 保证多 App pin 不漂移。
