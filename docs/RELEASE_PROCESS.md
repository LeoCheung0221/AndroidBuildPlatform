# Release Process

1. Update `gradle/libs.versions.toml` toolchain/library versions
2. Update `compatibility/matrix.toml` `[toolchain]` if AGP/Kotlin changed
3. Run `./scripts/bump-platform-version.sh X.Y.Z`
4. Edit `CHANGELOG.md`
5. Run `./scripts/verify-all.sh`
6. `./scripts/publish-local.sh` or CI publish to Nexus
7. Notify app teams to bump `platformVersion` + `platform.maven.version`

## Pilot rollout

1. Publish `-RC1` to Nexus
2. One app pins RC → full CI
3. Promote to release → matrix apps bump within SLA
