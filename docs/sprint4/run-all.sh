#!/usr/bin/env bash
# Run all required checks, preserving actual evidence even when known defects fail.
set -u
cd "$(dirname "$0")" || exit 1
command -v mvn >/dev/null && command -v python3 >/dev/null || { echo 'Install JDK 17, Maven and Python 3 first.' >&2; exit 127; }
mkdir -p docs/evidence/final
mvn -v || exit 1
run_suite() {
  local name="$1"; shift
  rm -rf target/surefire-reports
  echo "=== $name ==="
  local start; start=$(date -u '+%Y-%m-%dT%H:%M:%SZ')
  mvn -B -ntp "$@" 2>&1 | tee "docs/evidence/final/$name.log"
  local status=${PIPESTATUS[0]}
  python3 scripts/surefire-summary.py capture "$name" "$status" "$start" "mvn -B -ntp $*" || return 1
  return 0
}
run_suite unit clean test || exit 1
run_suite ui -DexcludedGroups=none -Dtest=AutorateUiTest test || exit 1
run_suite ui-repeat -DexcludedGroups=none -Dtest=AutorateUiTest test || exit 1
run_suite combined clean test -DexcludedGroups=none || exit 1
python3 scripts/surefire-summary.py summary
