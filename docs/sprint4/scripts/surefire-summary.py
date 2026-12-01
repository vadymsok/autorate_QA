"""Convert actual Maven Surefire XML to the team Markdown report (stdlib only)."""
from pathlib import Path
import datetime
import sys
import xml.etree.ElementTree as ET

status = int(sys.argv[1])
files = sorted(Path('target/surefire-reports').glob('TEST-*.xml'))
if not files:
    print('Surefire XML відсутні. Протокол не замінено; перевірте вивід Maven.', file=sys.stderr)
    sys.exit(1)

def clean(value):
    return str(value).replace('|', r'\|').replace('\n', ' ').replace('\r', ' ').replace('<', '&lt;').replace('>', '&gt;')

keys = ('tests', 'failures', 'errors', 'skipped')
total = dict.fromkeys(keys, 0)
rows, problems = [], []
for file in files:
    suite = ET.parse(file).getroot()
    counts = {k: int(suite.get(k, '0')) for k in keys}
    for k in keys:
        total[k] += counts[k]
    passed = counts['tests'] - counts['failures'] - counts['errors'] - counts['skipped']
    rows.append(f"| {clean(suite.get('name', file.stem))} | {counts['tests']} | {passed} | {counts['failures']} | {counts['errors']} | {counts['skipped']} |")
    for tc in suite.findall('testcase'):
        for kind in ('failure', 'error', 'skipped'):
            node = tc.find(kind)
            if node is not None:
                detail = node.get('message') or node.get('type') or ''
                problems.append(f"| {clean(tc.get('classname',''))} | {clean(tc.get('name',''))} | {kind} | {clean(detail)} |")
passed = total['tests'] - total['failures'] - total['errors'] - total['skipped']
lines = [
    '# Протокол запуску Surefire — Спринт 4', '',
    '**Test Lead:** Томашук Дмитро. **Модуль:** autorate-module v1.0.0.',
    f"**Час формування:** {datetime.datetime.now().astimezone().isoformat(timespec='seconds')}",
    '**Команда:** `mvn clean test` (UI виключено).',
    f'**Код завершення Maven:** {status}.', '',
    '## Фактичні результати з XML', '',
    '| Клас | Tests run | Passed | Failures | Errors | Skipped |',
    '|---|---:|---:|---:|---:|---:|', *rows,
    f"| **Разом** | {total['tests']} | {passed} | {total['failures']} | {total['errors']} | {total['skipped']} |", '',
    '## Невідповідності та пропуски', '',
    '| Клас | Тест | Тип | Повідомлення |', '|---|---|---|---|',
    *(problems or ['| — | — | — | Не зафіксовано |']), '',
    'Підсумок відображає наявні XML, а не гарантує повний склад командного набору. Параметризовані запуски у Surefire рахуються окремо; норматив методички — за тестовими методами.',
    'Падіння RatingAggregator зіставити з [картками дефектів](rating-defects.md); реальні номери Issues уточнити у трекері. Інші падіння проаналізувати разом з авторами тестів.',
    'UI не входять у цей протокол. Первинна незалежна перевірка Java: [вивід](evidence/rating-direct-run.txt).',
]
path = Path('docs/surefire-summary.md')
path.parent.mkdir(exist_ok=True)
path.write_text('\n'.join(lines) + '\n', encoding='utf-8')
print('Сформовано:', path)
