#!/usr/bin/env bash
# Publish version-catalog + convention + settings plugins to ~/.m2/repository
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

echo "== publishPlatformLocal =="
./gradlew :version-catalog:publishToMavenLocal
./gradlew -p build-logic/convention publishToMavenLocal
./gradlew :platform-settings:publishToMavenLocal
echo "Published com.leocheung.platform:version-catalog:$(grep platformVersion gradle.properties | cut -d= -f2)"
