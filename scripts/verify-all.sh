#!/usr/bin/env bash
# Full closed-loop verification: audit + quality + build sample matrix apps
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

chmod +x scripts/*.sh

echo "== 1/6 matrix-audit =="
./scripts/matrix-audit.sh

echo "== 2/6 sync-matrix-toolchain --check =="
./scripts/sync-matrix-toolchain.sh --check

echo "== 3/6 compile build-logic =="
./gradlew -p build-logic :convention:jar --quiet

echo "== 4/6 shopping quality + benchmark compile =="
./gradlew -p apps/shopping platformQualityCheck :benchmark:compileNonMinifiedReleaseSources --quiet

echo "== 5/6 shopping assembleDebug =="
./gradlew -p apps/shopping :app:platformVersionAudit :app:assembleDebug --quiet

echo "== 6/6 social quality + assembleDebug =="
./gradlew -p apps/social platformQualityCheck :app:platformVersionAudit :app:assembleDebug --quiet

echo "== ALL PASSED =="
