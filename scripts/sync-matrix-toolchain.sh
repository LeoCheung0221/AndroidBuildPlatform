#!/usr/bin/env bash
# Sync compatibility/matrix.toml [toolchain] from gradle/libs.versions.toml SSOT.
# Used after Renovate/Dependabot catalog bumps (see renovate.json postUpgradeTasks).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
CATALOG="$ROOT/gradle/libs.versions.toml"
MATRIX="$ROOT/compatibility/matrix.toml"
CHECK=false

if [[ "${1:-}" == "--check" ]]; then
  CHECK=true
fi

read_version() {
  local key="$1"
  grep -E "^${key}\s*=" "$CATALOG" | head -1 | sed -E 's/^[^"]*"([^"]+)".*/\1/'
}

AGP="$(read_version agp)"
KOTLIN="$(read_version kotlin)"
KSP="$(read_version ksp)"
COMPILE_SDK="$(read_version compileSdk)"
MIN_SDK="$(read_version minSdk)"

if [[ -z "$AGP" || -z "$KOTLIN" ]]; then
  echo "ERROR: failed to parse catalog at $CATALOG" >&2
  exit 1
fi

if $CHECK; then
  echo "matrix.toml toolchain (expected from catalog):"
  echo "  agp=$AGP kotlin=$KOTLIN ksp=$KSP compile_sdk=$COMPILE_SDK min_sdk=$MIN_SDK"
  for pair in "agp=$AGP" "kotlin=$KOTLIN" "ksp=$KSP" "compile_sdk=$COMPILE_SDK" "min_sdk=$MIN_SDK"; do
    key="${pair%%=*}"
    val="${pair#*=}"
    if ! grep -qE "^${key}\s*=\s*\"${val}\"" "$MATRIX"; then
      echo "DRIFT: matrix.toml $key != catalog ($val)" >&2
      exit 1
    fi
  done
  echo "matrix.toml toolchain in sync with catalog"
  exit 0
fi

tmp="$(mktemp)"
awk -v agp="$AGP" -v kotlin="$KOTLIN" -v ksp="$KSP" -v cs="$COMPILE_SDK" -v ms="$MIN_SDK" '
  /^agp = / { print "agp = \"" agp "\""; next }
  /^kotlin = / { print "kotlin = \"" kotlin "\""; next }
  /^ksp = / { print "ksp = \"" ksp "\""; next }
  /^compile_sdk = / { print "compile_sdk = \"" cs "\""; next }
  /^min_sdk = / { print "min_sdk = \"" ms "\""; next }
  { print }
' "$MATRIX" > "$tmp"
mv "$tmp" "$MATRIX"

echo "Updated $MATRIX toolchain from catalog"
