# АвтоРейт — Спринт 4: автоматизація JUnit 5 і Selenium WebDriver

Команда B: каталог і рейтинг автомобілів. [Репозиторій](https://github.com/vadymsok/autorate_QA), [трекер](https://github.com/vadymsok/autorate_QA/issues). База — SRS 1.1, модуль v1.0.0, оригінальні `src/main` і `pom.xml` без змін.

| Учасник | Роль | Тест-клас | Unit-методи |
|---|---|---|---:|
| Дмитро Томашук | Test Lead | RatingAggregatorTest | 6 |
| Арсен Тарасюк | Test Analyst | VoteValidatorTest | 6 |
| Артем Литвиненко | Test Engineer | AutorateLytvynenkoTest, AutorateUiTest | 5 |
| Вадим Соколов | Scrum Master | ModelSearchTest | 5 |

## Збірка та запуск

JDK 17, Maven 3.9+, Chrome, інтернет (залежності й demo), Python 3 для протоколу. З кореня репозиторію:

```bash
cd docs/sprint4
mvn -v
mvn clean test
# Окремий клас
mvn -Dtest=RatingAggregatorTest test
# Лише UI
mvn -DexcludedGroups=none -Dtest=AutorateUiTest test
# Повний набір (unit + UI)
mvn test -DexcludedGroups=none
# Фінальна автоматизована фіксація unit, UI, повторного UI та інтеграційного прогону
bash run-all.sh
```

JUnit 5.10.2, Selenium 4.21.0, Surefire 3.2.5. UI за замовчуванням виключено. `BUILD FAILURE` на підтверджених дефектах v1 очікуваний; помилки компіляції, інфраструктури або непов'язані невідповідності — окремі блокери. Не виправляти v1 та не підганяти assertions. Звіти Maven: `target/surefire-reports/`; історичні копії: `docs/evidence/surefire/`; новий доказ: `docs/evidence/final/` після скрипту.

Selenium IDE: відкрити `selenium-ide/autorate.side`, Run current test; експорт JUnit 4 у `selenium-ide/export/` поза src. Для видимого демо `mvn -DexcludedGroups=none -Dui.headless=false '-Dtest=AutorateUiTest#overallRatingOpensModelsTable' test`.

## Автоматизація — досьє якості v4

| Норматив (4 особи) | План | Факт коду / артефактів |
|---|---:|---|
| Авторські unit-методи | ≥16 | 22 (6+6+5+5) |
| Unit на особу | ≥3 | 4/4 за наявними класами; авторство комітів підтвердити |
| WebDriver | ≥6 | 6 методів у src/test; фактичний результат див. протокол |
| Дефекти модуля | ≥4 Issues | 6 закладених дефектів + 1 контрактна розбіжність; статус трекера див. реєстр |
| Selenium IDE | 1–2 | 1 сценарій та експорт |

[Матриця BL і рецензентів](docs/coverage-matrix.md), [план](docs/coverage-plan.md), [UI-сценарії](docs/ui-scenarios.md), [поточний підсумок Surefire](docs/surefire-summary.md), [реєстр Issues](docs/github-issues.md), [review](docs/code-review.md), [дошка](docs/task-board.md), [ретро](docs/retro-sprint4.md).

UI: TC-002 (LOGIN-UNKNOWN), TC-004 Popular Make, TC-005 колонки рейтингу, TC-006 логотип/опис/таблиця марки, TC-022 валідація форми, TC-019 пагінація без повторів. Обмеження піднаборів — у специфікації UI.

### Дефекти v1

| ID | BL | Severity | Тест | Issue |
|---|---|---|---|---|
| MOD-RA-01 | BL-10 | Major | `RatingAggregatorTest#weightedAverageRoundsHalfUp` | ISSUE[MOD-RA-01] (#3) |
| MOD-RA-02 | BL-20 / F-130 | Major | `RatingAggregatorTest#topNRequiresAtLeastFiveVotes; AutorateLytvynenkoTest#topNRespectsNonPositiveLimitAndMinVotes` | ISSUE[MOD-RA-02] (#1) |
| MOD-RA-03 | BL-10 | Major | `RatingAggregatorTest#invalidVotesAreIgnored; AutorateLytvynenkoTest#averageIgnoresInvalidInputs` | ISSUE[MOD-RA-03] (#4) |
| MOD-VV-01 | BL-30 | Major | `VoteValidatorTest#distinctUserModelPairIsAccepted` | ISSUE[MOD-VV-01] (#5) |
| MOD-VV-02 | BL-40 | Major | `VoteValidatorTest#ratingBoundaries` | ISSUE[MOD-VV-02] (#6) |
| MOD-MS-01 | BL-60 | Major | `ModelSearchTest#emptyOrBlankQueryReturnsEmptyList` | ISSUE[MOD-MS-01] (#7) |
| MOD-MS-02 | BL-70 | Major | `AutorateLytvynenkoTest#sortByRatingDoesNotMutateInputList` | ISSUE[MOD-MS-02] (#2) |

Повні описи з Priority, Environment, кроками, expected/actual — [issue-drafts](docs/issue-drafts.md). Реальні номери після публікації у `docs/issue-map.json`; `python3 scripts/link-issues.py` оновлює посилання в коді та документах.

### Висновок про стан v1

За фінальним фактичним прогоном 03.12.2026 v1 не відповідає SRS 1.1 за округленням, порогом рейтингу, обробкою недопустимих голосів, валідацією дубліката та оцінки, порожнім пошуком і напрямом сортування. Тести залишаються регресійним набором Sprint 5. Фінальний unit-прогін: 63 запуски, 47 Passed, 11 Failures, 5 Errors, 0 Skipped. Обидва окремі UI-прогони: 6/6 Passed кожен; об’єднаний прогін: 69 запусків, 53 Passed, 11 Failures, 5 Errors, 0 Skipped, зокрема UI 6/6. Усі 16 невдалих запусків співвіднесено із сімома відкритими дефектами v1 за реєстром. Підтвердження: [Surefire](docs/surefire-summary.md), [XML/TXT, логи та метадані](docs/evidence/final/). Fingerprint усіх чотирьох прогонів відповідає наданому коду; Git SHA не визначено, бо запуск виконано з розпакованого ZIP. Незалежний [Code Review](docs/code-review.md) підтверджено чотирма коментарями від 03.12.2026 (6 класів Approved); усі 7 [Issues](docs/github-issues.md) перевірено Scrum Master. Командне обговорення ретроспективи та живий захист ще потребують підтвердження.

## Структура

`src/main` — v1; `src/test` — єдина актуальна версія тестів; `selenium-ide` — сценарій та експорт; `docs` — досьє; `scripts` — формування звіту та прив'язка Issues. Не зберігати дублікати Java поза src/test, окрім експорту IDE.
