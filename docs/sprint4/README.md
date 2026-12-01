# АвтоРейт — Спринт 4. Автоматизація

Команда B (`autorate_QA`), продукт П5. Demo: https://buggy.justtestit.org/.
Модуль `autorate-module` v1.0.0, пакет `ua.kpi.tzyapz.autorate`.
Джерело очікуваних результатів — [SRS 1.1, розділ 5](../sprint2/SRS-1.1.md).

## Склад команди

| Учасник | Роль | Артефакт / зона відповідальності |
|---|---|---|
| Дмитро Томашук | Test Lead | RatingAggregatorTest, план покриття, README, протокол запуску, демо |
| Арсен Тарасюк | Test Analyst | VoteValidatorTest, матриця покриття, UI-сценарії (очікуються в наданому зрізі) |
| Артем Литвиненко | Test Engineer | AutorateLytvynenkoTest, AutorateUiTest, Selenium IDE, інфраструктура |
| Вадим Соколов | Scrum Master | ModelSearchTest, task-board, Issues, ретроспектива, review |

## Запуск

Потрібні JDK 17, Maven 3.9 (фактичний прогін на 3.10.2), Chrome, інтернет для першого завантаження залежностей і UI.
Клонуйте командний репозиторій через GitHub → Code → HTTPS, відкрийте його корінь та виконайте:

```bash
cd docs/sprint4
mvn -v
mvn clean test
```

Maven-проєкт розташовано тут, у `docs/sprint4`, щоб не змінювати попередні спринти.
`mvn clean test` запускає unit-тести, UI виключено тегом `ui`.
Викладацький модуль v1 не виправлявся: падіння тестів на дефектах очікувані.

```bash
# Особистий набір Test Lead
mvn -Dtest=RatingAggregatorTest test
# Лише UI, незалежно від відомих падінь unit-тестів
mvn -DexcludedGroups=none -Dtest=AutorateUiTest test
# Усі тести разом
mvn test -DexcludedGroups=none
```

Звіти Surefire: `target/surefire-reports/` (`TEST-*.xml`, `*.txt`).
Для запису реального підсумку unit-прогону (потрібен Python 3):

```bash
bash run-unit.sh
```

Скрипт запускає Maven та оновлює `docs/surefire-summary.md` лише за наявності XML-звітів. Повертає код завершення Maven. `BUILD FAILURE` від assert/винятку модуля не означає помилку компіляції.

## Selenium IDE

Відкрити `selenium-ide/autorate.side` у Selenium IDE, обрати сценарій і Run current test. Оригінальний Java-експорт у `selenium-ide/export/` (JUnit 4) збережено окремо від JUnit 5 Maven-набору.
Для демонстрації видимого браузера у `AutorateUiTest.openBrowser()` тимчасово прибрати аргумент `--headless=new`, запустити `mvn -DexcludedGroups=none '-Dtest=AutorateUiTest#overallRatingOpensModelsTable' test`, після демо повернути аргумент. UI-стабільність потребує реального запуску.

## Артефакти

- [План покриття](docs/coverage-plan.md)
- [Протокол запуску](docs/surefire-summary.md)
- [Картки розбіжностей RatingAggregator](docs/rating-defects.md)
- [Зауваження Test Lead](docs/test-lead-review.md)
- [Таблиця задач](docs/task-board.md), [ретроспектива](docs/retro-sprint4.md) — наявні файли команди.

## Стан на основі наданого ZIP

Після інтеграції наявних файлів: 16 авторських unit-методів (6 Томашук, 5 Литвиненко, 5 Соколов), плюс 3 методи ExampleTest; 4 UI-методи, 1 сценарій Selenium IDE. Норматив 4 осіб: ≥16 unit-методів, ≥3 на особу, ≥6 UI, ≥4 дефекти модуля, 1–2 IDE-сценарії. VoteValidatorTest, матриця аналітика та 2 UI-методи відсутні в ZIP; їх виконання, Issues, коміти і peer review не підтверджені. Наявні файли колег перенесено в Maven-структуру без зміни авторства або логіки. Оригінали в корені спринта можна видалити після узгодження з авторами.

## Фактичний запуск 01.12.2026

`mvn clean test`: 41 запуск, 28 passed, 9 failures, 4 errors, 0 skipped. Особистий клас Test Lead: 16 запусків, 9 passed, 3 failures, 4 errors. UI не запускалися в цьому прогоні. Деталі й аналіз — [протокол](docs/surefire-summary.md), [копії звітів](docs/evidence/surefire/).
