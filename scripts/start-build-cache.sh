#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT/docker/build-cache-node"

echo "Starting Gradle Build Cache Node on http://127.0.0.1:5071/cache/"
echo "Enable in gradle.properties: platform.buildcache.enabled=true"
docker compose up -d
docker compose ps
