#!/usr/bin/env bash
# Bump platform version across root + matrix + all registered apps
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
NEW="${1:?Usage: bump-platform-version.sh 1.0.0 or 1.1.0-SNAPSHOT}"

cd "$ROOT"
OLD="$(grep '^platformVersion=' gradle.properties | cut -d= -f2)"
echo "Bumping platform $OLD -> $NEW"

# root
sed -i '' "s/^platformVersion=.*/platformVersion=$NEW/" gradle.properties
sed -i '' "s/^platform = \".*\"/platform = \"$NEW\"/" gradle/libs.versions.toml
sed -i '' "s/^current_platform = \".*\"/current_platform = \"$NEW\"/" compatibility/matrix.toml
sed -i '' "s/^canonical_version = \".*\"/canonical_version = \"$NEW\"/" compatibility/apps-registry.toml

for app in apps/shopping apps/social; do
  sed -i '' "s/^platformVersion=.*/platformVersion=$NEW/" "$app/gradle.properties"
  sed -i '' "s/^platform.maven.version=.*/platform.maven.version=$NEW/" "$app/gradle.properties"
done

echo "Done. Update CHANGELOG.md and run ./scripts/verify-all.sh"
