# AGENTS.md — Android Build Platform Rules for AI Coding Agents

This repository is a multi-App Android Gradle infrastructure platform built around a Single Source of Truth (SSOT) Version Catalog, Convention Plugins, Compatibility Matrix governance, and automated quality gates.

Follow these invariants strictly when modifying this repository or any consumer app built on it:

## 1. Single Source of Truth (SSOT) for Dependencies
- **Never hardcode dependency or plugin versions** in `build.gradle.kts` files under `apps/` or `build-logic/`.
- Add or update all coordinates and versions strictly in [`gradle/libs.versions.toml`](gradle/libs.versions.toml).
- Keep toolchain versions (`agp`, `kotlin`, `ksp`, `compile_sdk`, `min_sdk`) synchronized with [`compatibility/matrix.toml`](compatibility/matrix.toml). Validate with:
  ```bash
  ./scripts/sync-matrix-toolchain.sh --check
  ```

## 2. Prefer Convention Plugins over Boilerplate
- Consumer modules must apply platform convention plugins (`com.leocheung.platform.android.application`, `.library`, `.feature`, `.compose`, `.hilt`, `.benchmark`, `.baselineprofile`, `.kotlin.library`) instead of duplicating `android {}` / Kotlin / Compose / Hilt configuration.
- Keep `build-logic/convention` clean and free of app-specific business logic.

## 3. Quality Gates & Version Governance
- All code must pass Detekt (`config/detekt/detekt.yml`) and Spotless formatting via `platformQualityCheck`.
- Platform version bumps must go through `./scripts/bump-platform-version.sh` so `compatibility/matrix.toml` and `gradle/libs.versions.toml` stay aligned.

## 4. Verification Before Finishing
Always run the full verification loop before committing or opening a PR:
```bash
./scripts/verify-all.sh
```
This runs matrix audit, toolchain sync check, `build-logic` compilation, quality checks, benchmark compilation, and debug builds for both sample consumer apps (`apps/shopping` and `apps/social`).
