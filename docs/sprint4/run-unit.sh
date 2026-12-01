#!/usr/bin/env bash
# Реальний протокол Surefire; код завершення Maven зберігається.
set -u
cd "$(dirname "$0")" || exit 1
if ! command -v mvn >/dev/null 2>&1; then
    echo 'Maven не знайдено. Встановіть Maven 3.9 та JDK 17.' >&2
    exit 127
fi
if ! command -v python3 >/dev/null 2>&1; then
    echo 'Python 3 потрібен для формування Markdown із XML Surefire.' >&2
    exit 127
fi
# Не використати випадково XML із попереднього (наприклад UI) прогону.
rm -rf target/surefire-reports
mvn clean test
maven_status=$?
python3 scripts/surefire-summary.py "$maven_status" || exit 1
exit "$maven_status"
