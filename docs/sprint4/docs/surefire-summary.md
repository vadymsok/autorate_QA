# Протокол Surefire — Sprint 4

Модуль v1.0.0; Test Lead: Дмитро Томашук. Результати виключно з XML окремих фактичних запусків. Історичні дані до правок: [архів](evidence/surefire/).

| Прогін | Tests run | Passed | Failures | Errors | Skipped | Статус |
|---|---:|---:|---:|---:|---:|---|
| unit | 63 | 47 | 11 | 5 | 0 | Є падіння |
| ui | 6 | 6 | 0 | 0 | 0 | Без failures/errors |
| ui-repeat | 6 | 6 | 0 | 0 | 0 | Без failures/errors |
| combined | 69 | 53 | 11 | 5 | 0 | Є падіння |

**Повнота чотирьох прогонів:** так. **UI 6/6 Passed у двох окремих та об’єднаному прогонах:** так. **Issue ID для виявлених unit-падінь:** прив’язано за реєстром. **Некласифіковані падіння/пропуски:** не зафіксовано в наявних XML.

Зіставлення фактичних повідомлень XML: #1 — 2 failures; #2 — 1 failure; #3 — 2 failures; #4 — 5 errors; #5 — 1 failure; #6 — 1 failure; #7 — 4 failures (null без IllegalArgumentException та три порожні/пробільні запити). У #7 відображено обидві поведінки; усі сім Issues перевірені Scrum Master 03.12.2026. Незалежне рецензування підтверджено [чотирма коментарями учасників](code-review.md); стан трекера — у [реєстрі](github-issues.md). Fingerprint усіх чотирьох прогонів звірено з наданими файлами; Git SHA не визначено. `ExampleTest` не зараховуємо до 22 авторських методів.


## unit

Дата UTC: 2026-12-03T16:39:26Z; команда: `mvn -B -ntp clean test`; Maven exit: 1; SHA: `не визначено`; fingerprint: `00c2c76ac4f4090ad47d40bbc4c44384781b0e550935562aa9fc4eb6091b2fba`.
Середовище: Apache Maven 3.10.2 (61b8bc355f4c4325463c22aa9afe4e7811a290f8) Maven home: /opt/homebrew/Cellar/maven/3.10.2/libexec Java version: 17.0.21.1, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk@17/17.0.21.1/libexec/openjdk.jdk/Contents/Home Default locale: uk_UA, platform encoding: UTF-8, time zone: Europe/Kyiv OS name: "mac os x", version: "27.2.1", arch: "aarch64", family: "mac"
Стан tracked-файлів на момент фіксації: не визначено

[XML/TXT і run.json](evidence/final/unit/), [лог](evidence/final/unit.log).

| Клас | Tests | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| AutorateLytvynenkoTest | 8 | 2 | 1 | 0 |
| ExampleTest | 5 | 0 | 0 | 0 |
| ModelSearchTest | 14 | 4 | 0 | 0 |
| RatingAggregatorTest | 16 | 3 | 4 | 0 |
| VoteValidatorTest | 20 | 2 | 0 | 0 |

| Клас | Метод | Тип | Факт | Issue |
|---|---|---|---|---|
| AutorateLytvynenkoTest | averageIgnoresInvalidInputs | error | оцінка поза межами 1..5: 6 | [MOD-RA-03 / #4](https://github.com/vadymsok/autorate_QA/issues/4) |
| AutorateLytvynenkoTest | topNRespectsNonPositiveLimitAndMinVotes | failure | Multiple Failures (1 failure)  org.opentest4j.AssertionFailedError: expected: &lt;[CarModel[make=Porsche, name=911, rating=4.9, votes=5]]&gt; but was: &lt;[CarModel[make=Audi, name=R8, rating=5.0, votes=4], CarModel[make=Porsche, name=911, rating=4.9, votes=5]]&gt; | [MOD-RA-02 / #1](https://github.com/vadymsok/autorate_QA/issues/1) |
| AutorateLytvynenkoTest | sortByRatingDoesNotMutateInputList | failure | Multiple Failures (1 failure)  org.opentest4j.AssertionFailedError: expected: &lt;[CarModel[make=BMW, name=M3, rating=4.8, votes=25], CarModel[make=Skoda, name=Octavia, rating=3.8, votes=10]]&gt; but was: &lt;[CarModel[make=Skoda, name=Octavia, rating=3.8, votes=10], CarModel[make=BMW, name=M3, rating=4.8, votes=25]]&gt; | [MOD-MS-02 / #2](https://github.com/vadymsok/autorate_QA/issues/2) |
| ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[1] | failure | Expected java.lang.IllegalArgumentException to be thrown, but nothing was thrown. | [MOD-MS-01 / #7](https://github.com/vadymsok/autorate_QA/issues/7) |
| ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[2] | failure | Очікувався порожній список для порожнього запиту, отримано: 5 ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; | [MOD-MS-01 / #7](https://github.com/vadymsok/autorate_QA/issues/7) |
| ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[3] | failure | Очікувався порожній список для порожнього запиту, отримано: 5 ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; | [MOD-MS-01 / #7](https://github.com/vadymsok/autorate_QA/issues/7) |
| ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[4] | failure | Очікувався порожній список для порожнього запиту, отримано: 5 ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; | [MOD-MS-01 / #7](https://github.com/vadymsok/autorate_QA/issues/7) |
| RatingAggregatorTest | weightedAverageRoundsHalfUp(int, int, int, int, double)[2] | failure | expected: &lt;3.8&gt; but was: &lt;3.7&gt; | [MOD-RA-01 / #3](https://github.com/vadymsok/autorate_QA/issues/3) |
| RatingAggregatorTest | weightedAverageRoundsHalfUp(int, int, int, int, double)[3] | failure | expected: &lt;4.3&gt; but was: &lt;4.2&gt; | [MOD-RA-01 / #3](https://github.com/vadymsok/autorate_QA/issues/3) |
| RatingAggregatorTest | invalidVotesAreIgnored(int, int)[1] | error | оцінка поза межами 1..5: 0 | [MOD-RA-03 / #4](https://github.com/vadymsok/autorate_QA/issues/4) |
| RatingAggregatorTest | invalidVotesAreIgnored(int, int)[2] | error | оцінка поза межами 1..5: 6 | [MOD-RA-03 / #4](https://github.com/vadymsok/autorate_QA/issues/4) |
| RatingAggregatorTest | invalidVotesAreIgnored(int, int)[3] | error | репутація поза межами 1..3: 0 | [MOD-RA-03 / #4](https://github.com/vadymsok/autorate_QA/issues/4) |
| RatingAggregatorTest | invalidVotesAreIgnored(int, int)[4] | error | репутація поза межами 1..3: 4 | [MOD-RA-03 / #4](https://github.com/vadymsok/autorate_QA/issues/4) |
| RatingAggregatorTest | topNRequiresAtLeastFiveVotes(int, boolean)[2] | failure | expected: &lt;[]&gt; but was: &lt;[CarModel[make=Audi, name=A6, rating=4.8, votes=4]]&gt; | [MOD-RA-02 / #1](https://github.com/vadymsok/autorate_QA/issues/1) |
| VoteValidatorTest | distinctUserModelPairIsAccepted(String, String)[1] | failure | Неочікувані помилки: [повторний голос] ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; | [MOD-VV-01 / #5](https://github.com/vadymsok/autorate_QA/issues/5) |
| VoteValidatorTest | ratingBoundaries(int, boolean)[4] | failure | expected: &lt;[]&gt; but was: &lt;[оцінка поза межами 1..5]&gt; | [MOD-VV-02 / #6](https://github.com/vadymsok/autorate_QA/issues/6) |

## ui

Дата UTC: 2026-12-03T16:40:04Z; команда: `mvn -B -ntp -DexcludedGroups=none -Dtest=AutorateUiTest test`; Maven exit: 0; SHA: `не визначено`; fingerprint: `00c2c76ac4f4090ad47d40bbc4c44384781b0e550935562aa9fc4eb6091b2fba`.
Середовище: Apache Maven 3.10.2 (61b8bc355f4c4325463c22aa9afe4e7811a290f8) Maven home: /opt/homebrew/Cellar/maven/3.10.2/libexec Java version: 17.0.21.1, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk@17/17.0.21.1/libexec/openjdk.jdk/Contents/Home Default locale: uk_UA, platform encoding: UTF-8, time zone: Europe/Kyiv OS name: "mac os x", version: "27.2.1", arch: "aarch64", family: "mac"
Стан tracked-файлів на момент фіксації: не визначено

[XML/TXT і run.json](evidence/final/ui/), [лог](evidence/final/ui.log).

| Клас | Tests | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| AutorateUiTest | 6 | 0 | 0 | 0 |

| Клас | Метод | Тип | Факт | Issue |
|---|---|---|---|---|
| — | — | — | Немає | — |

## ui-repeat

Дата UTC: 2026-12-03T16:41:09Z; команда: `mvn -B -ntp -DexcludedGroups=none -Dtest=AutorateUiTest test`; Maven exit: 0; SHA: `не визначено`; fingerprint: `00c2c76ac4f4090ad47d40bbc4c44384781b0e550935562aa9fc4eb6091b2fba`.
Середовище: Apache Maven 3.10.2 (61b8bc355f4c4325463c22aa9afe4e7811a290f8) Maven home: /opt/homebrew/Cellar/maven/3.10.2/libexec Java version: 17.0.21.1, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk@17/17.0.21.1/libexec/openjdk.jdk/Contents/Home Default locale: uk_UA, platform encoding: UTF-8, time zone: Europe/Kyiv OS name: "mac os x", version: "27.2.1", arch: "aarch64", family: "mac"
Стан tracked-файлів на момент фіксації: не визначено

[XML/TXT і run.json](evidence/final/ui-repeat/), [лог](evidence/final/ui-repeat.log).

| Клас | Tests | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| AutorateUiTest | 6 | 0 | 0 | 0 |

| Клас | Метод | Тип | Факт | Issue |
|---|---|---|---|---|
| — | — | — | Немає | — |

## combined

Дата UTC: 2026-12-03T16:42:01Z; команда: `mvn -B -ntp clean test -DexcludedGroups=none`; Maven exit: 1; SHA: `не визначено`; fingerprint: `00c2c76ac4f4090ad47d40bbc4c44384781b0e550935562aa9fc4eb6091b2fba`.
Середовище: Apache Maven 3.10.2 (61b8bc355f4c4325463c22aa9afe4e7811a290f8) Maven home: /opt/homebrew/Cellar/maven/3.10.2/libexec Java version: 17.0.21.1, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk@17/17.0.21.1/libexec/openjdk.jdk/Contents/Home Default locale: uk_UA, platform encoding: UTF-8, time zone: Europe/Kyiv OS name: "mac os x", version: "27.2.1", arch: "aarch64", family: "mac"
Стан tracked-файлів на момент фіксації: не визначено

[XML/TXT і run.json](evidence/final/combined/), [лог](evidence/final/combined.log).

| Клас | Tests | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| AutorateLytvynenkoTest | 8 | 2 | 1 | 0 |
| ExampleTest | 5 | 0 | 0 | 0 |
| ModelSearchTest | 14 | 4 | 0 | 0 |
| RatingAggregatorTest | 16 | 3 | 4 | 0 |
| VoteValidatorTest | 20 | 2 | 0 | 0 |
| AutorateUiTest | 6 | 0 | 0 | 0 |

| Клас | Метод | Тип | Факт | Issue |
|---|---|---|---|---|
| AutorateLytvynenkoTest | averageIgnoresInvalidInputs | error | оцінка поза межами 1..5: 6 | [MOD-RA-03 / #4](https://github.com/vadymsok/autorate_QA/issues/4) |
| AutorateLytvynenkoTest | topNRespectsNonPositiveLimitAndMinVotes | failure | Multiple Failures (1 failure)  org.opentest4j.AssertionFailedError: expected: &lt;[CarModel[make=Porsche, name=911, rating=4.9, votes=5]]&gt; but was: &lt;[CarModel[make=Audi, name=R8, rating=5.0, votes=4], CarModel[make=Porsche, name=911, rating=4.9, votes=5]]&gt; | [MOD-RA-02 / #1](https://github.com/vadymsok/autorate_QA/issues/1) |
| AutorateLytvynenkoTest | sortByRatingDoesNotMutateInputList | failure | Multiple Failures (1 failure)  org.opentest4j.AssertionFailedError: expected: &lt;[CarModel[make=BMW, name=M3, rating=4.8, votes=25], CarModel[make=Skoda, name=Octavia, rating=3.8, votes=10]]&gt; but was: &lt;[CarModel[make=Skoda, name=Octavia, rating=3.8, votes=10], CarModel[make=BMW, name=M3, rating=4.8, votes=25]]&gt; | [MOD-MS-02 / #2](https://github.com/vadymsok/autorate_QA/issues/2) |
| ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[1] | failure | Expected java.lang.IllegalArgumentException to be thrown, but nothing was thrown. | [MOD-MS-01 / #7](https://github.com/vadymsok/autorate_QA/issues/7) |
| ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[2] | failure | Очікувався порожній список для порожнього запиту, отримано: 5 ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; | [MOD-MS-01 / #7](https://github.com/vadymsok/autorate_QA/issues/7) |
| ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[3] | failure | Очікувався порожній список для порожнього запиту, отримано: 5 ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; | [MOD-MS-01 / #7](https://github.com/vadymsok/autorate_QA/issues/7) |
| ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[4] | failure | Очікувався порожній список для порожнього запиту, отримано: 5 ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; | [MOD-MS-01 / #7](https://github.com/vadymsok/autorate_QA/issues/7) |
| RatingAggregatorTest | weightedAverageRoundsHalfUp(int, int, int, int, double)[2] | failure | expected: &lt;3.8&gt; but was: &lt;3.7&gt; | [MOD-RA-01 / #3](https://github.com/vadymsok/autorate_QA/issues/3) |
| RatingAggregatorTest | weightedAverageRoundsHalfUp(int, int, int, int, double)[3] | failure | expected: &lt;4.3&gt; but was: &lt;4.2&gt; | [MOD-RA-01 / #3](https://github.com/vadymsok/autorate_QA/issues/3) |
| RatingAggregatorTest | invalidVotesAreIgnored(int, int)[1] | error | оцінка поза межами 1..5: 0 | [MOD-RA-03 / #4](https://github.com/vadymsok/autorate_QA/issues/4) |
| RatingAggregatorTest | invalidVotesAreIgnored(int, int)[2] | error | оцінка поза межами 1..5: 6 | [MOD-RA-03 / #4](https://github.com/vadymsok/autorate_QA/issues/4) |
| RatingAggregatorTest | invalidVotesAreIgnored(int, int)[3] | error | репутація поза межами 1..3: 0 | [MOD-RA-03 / #4](https://github.com/vadymsok/autorate_QA/issues/4) |
| RatingAggregatorTest | invalidVotesAreIgnored(int, int)[4] | error | репутація поза межами 1..3: 4 | [MOD-RA-03 / #4](https://github.com/vadymsok/autorate_QA/issues/4) |
| RatingAggregatorTest | topNRequiresAtLeastFiveVotes(int, boolean)[2] | failure | expected: &lt;[]&gt; but was: &lt;[CarModel[make=Audi, name=A6, rating=4.8, votes=4]]&gt; | [MOD-RA-02 / #1](https://github.com/vadymsok/autorate_QA/issues/1) |
| VoteValidatorTest | distinctUserModelPairIsAccepted(String, String)[1] | failure | Неочікувані помилки: [повторний голос] ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; | [MOD-VV-01 / #5](https://github.com/vadymsok/autorate_QA/issues/5) |
| VoteValidatorTest | ratingBoundaries(int, boolean)[4] | failure | expected: &lt;[]&gt; but was: &lt;[оцінка поза межами 1..5]&gt; | [MOD-VV-02 / #6](https://github.com/vadymsok/autorate_QA/issues/6) |
