#!/usr/bin/env bash
# Fail if any matrix app platformVersion != canonical_version in apps-registry.toml
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

CANONICAL="$(grep '^canonical_version' compatibility/apps-registry.toml | cut -d'"' -f2)"
ROOT_VER="$(grep '^platformVersion=' gradle.properties | cut -d= -f2)"
FAIL=0

echo "Canonical platformVersion: $CANONICAL"
echo "Root platformVersion:      $ROOT_VER"

if [[ "$ROOT_VER" != "$CANONICAL" ]]; then
  echo "ERROR: root gradle.properties platformVersion != apps-registry canonical_version"
  FAIL=1
fi

while IFS= read -r line; do
  path="$(echo "$line" | sed -n 's/.*path = "\([^"]*\)".*/\1/p')"
  [[ -z "$path" ]] && continue
  app_ver="$(grep '^platformVersion=' "$path/gradle.properties" | cut -d= -f2)"
  echo "App $path platformVersion=$app_ver"
  if [[ "$app_ver" != "$CANONICAL" ]]; then
    echo "ERROR: $path drift from canonical $CANONICAL"
    FAIL=1
  fi
done < <(grep 'path = ' compatibility/apps-registry.toml)

exit "$FAIL"
