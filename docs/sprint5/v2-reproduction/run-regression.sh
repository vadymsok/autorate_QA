#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
command -v mvn >/dev/null
command -v python3 >/dev/null
mvn -v
OUT="runs/$(date -u +%Y%m%dT%H%M%SZ)"
mkdir -p "$OUT"
(mvn -v; uname -a; git rev-parse HEAD 2>/dev/null || true) > "$OUT/environment.txt"
python3 - "$OUT" <<'EOF'
import hashlib,json,sys,pathlib
p=pathlib.Path('.')
files=[p/'pom.xml',*sorted((p/'src').rglob('*.java'))]
pathlib.Path(sys.argv[1],'source-sha256.json').write_text(json.dumps({str(f):hashlib.sha256(f.read_bytes()).hexdigest() for f in files},indent=2))
EOF
run(){
  local suite="$1"; shift
  mkdir -p "$OUT/$suite"
  local start status
  start=$(date -u +%FT%TZ)
  set +e
  mvn -B -ntp "$@" 2>&1 | tee "$OUT/$suite/run.log"
  status=${PIPESTATUS[0]}
  set -e
  printf 'start=%s\nend=%s\nexit=%s\ncommand=mvn -B -ntp %s\n' "$start" "$(date -u +%FT%TZ)" "$status" "$*" > "$OUT/$suite/run.txt"
  if [[ ! -d target/surefire-reports ]]; then echo 'No Surefire reports; build or environment failed.' >&2; return 1; fi
  cp -R target/surefire-reports/. "$OUT/$suite/"
}
run unit clean test
run ui clean test -DexcludedGroups=none -Dtest=AutorateUiTest
printf 'Evidence saved at %s; inspect results before updating tracker.\n' "$OUT"
