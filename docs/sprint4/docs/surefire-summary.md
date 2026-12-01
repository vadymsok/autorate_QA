# Протокол запуску Surefire — Спринт 4

**Test Lead:** Томашук Дмитро. **Модуль:** autorate-module v1.0.0.
**Час формування:** 2026-12-01T19:37:35+02:00
**Команда:** `mvn clean test` (UI виключено).
**Код завершення Maven:** 1.

## Фактичні результати з XML

| Клас | Tests run | Passed | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| ua.kpi.tzyapz.autorate.AutorateLytvynenkoTest | 8 | 6 | 2 | 0 | 0 |
| ua.kpi.tzyapz.autorate.ExampleTest | 5 | 5 | 0 | 0 | 0 |
| ua.kpi.tzyapz.autorate.ModelSearchTest | 12 | 8 | 4 | 0 | 0 |
| ua.kpi.tzyapz.autorate.RatingAggregatorTest | 16 | 9 | 3 | 4 | 0 |
| **Разом** | 41 | 28 | 9 | 4 | 0 |

## Невідповідності та пропуски

| Клас | Тест | Тип | Повідомлення |
|---|---|---|---|
| ua.kpi.tzyapz.autorate.AutorateLytvynenkoTest | topNRespectsNonPositiveLimitAndMinVotes | failure | Multiple Failures (2 failures)  org.opentest4j.AssertionFailedError: expected: &lt;1&gt; but was: &lt;0&gt;  java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0 |
| ua.kpi.tzyapz.autorate.AutorateLytvynenkoTest | sortByRatingDoesNotMutateInputList | failure | Multiple Failures (1 failure)  org.opentest4j.AssertionFailedError: expected: &lt;M3&gt; but was: &lt;Octavia&gt; |
| ua.kpi.tzyapz.autorate.ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[1] | failure | Очікувався порожній список для порожнього запиту, отримано: 4 ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; |
| ua.kpi.tzyapz.autorate.ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[2] | failure | Очікувався порожній список для порожнього запиту, отримано: 4 ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; |
| ua.kpi.tzyapz.autorate.ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[3] | failure | Очікувався порожній список для порожнього запиту, отримано: 4 ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; |
| ua.kpi.tzyapz.autorate.ModelSearchTest | emptyOrBlankQueryReturnsEmptyList(String)[4] | failure | Очікувався порожній список для порожнього запиту, отримано: 4 ==&gt; expected: &lt;true&gt; but was: &lt;false&gt; |
| ua.kpi.tzyapz.autorate.RatingAggregatorTest | weightedAverageRoundsHalfUp(int, int, int, int, double)[2] | failure | expected: &lt;3.8&gt; but was: &lt;3.7&gt; |
| ua.kpi.tzyapz.autorate.RatingAggregatorTest | weightedAverageRoundsHalfUp(int, int, int, int, double)[3] | failure | expected: &lt;4.3&gt; but was: &lt;4.2&gt; |
| ua.kpi.tzyapz.autorate.RatingAggregatorTest | invalidVotesAreIgnored(int, int)[1] | error | оцінка поза межами 1..5: 0 |
| ua.kpi.tzyapz.autorate.RatingAggregatorTest | invalidVotesAreIgnored(int, int)[2] | error | оцінка поза межами 1..5: 6 |
| ua.kpi.tzyapz.autorate.RatingAggregatorTest | invalidVotesAreIgnored(int, int)[3] | error | репутація поза межами 1..3: 0 |
| ua.kpi.tzyapz.autorate.RatingAggregatorTest | invalidVotesAreIgnored(int, int)[4] | error | репутація поза межами 1..3: 4 |
| ua.kpi.tzyapz.autorate.RatingAggregatorTest | topNRequiresAtLeastFiveVotes(int, boolean)[2] | failure | expected: &lt;[]&gt; but was: &lt;[CarModel[make=Audi, name=A6, rating=4.8, votes=4]]&gt; |

Підсумок відображає наявні XML, а не гарантує повний склад командного набору. Параметризовані запуски у Surefire рахуються окремо; норматив методички — за тестовими методами.
Падіння RatingAggregator зіставити з [картками дефектів](rating-defects.md); реальні номери Issues уточнити у трекері. Інші падіння проаналізувати разом з авторами тестів.
UI не входять у цей протокол. Первинна незалежна перевірка Java: [вивід](evidence/rating-direct-run.txt).

## Аналіз Test Lead

- Середовище: macOS arm64, JDK 17.0.21.1, Maven 3.10.2. Компіляція й запуск JUnit відбулися.
- Особистий набір: 6 тестових методів, 16 запусків; 9 passed, 3 failures, 4 errors.
- BL-10: 2 failures підтверджують MOD-RA-01 (3.75 → 3.7; 4.25 → 4.2). 4 errors підтверджують MOD-RA-03 (контракт SRS 1.1).
- BL-20: 1 failure підтверджує MOD-RA-02 (4 голоси).
- BL-60: 4 failures одного параметризованого методу; порожній/пробільний запит повертає 4 моделі замість 0. Null у запиті — додатковий випадок, не окремо визначений у SRS 1.1.
- BL-70: 1 failure — сортування за зростанням замість спадання.
- Другий failure класу Литвиненка: тест використовує константу MIN_VOTES=3, тоді як SRS 1.1 встановлює 5. Не рахувати як окремий підтверджений дефект за SRS 1.1; необхідне узгодження тесту автором.
- 5 успішних запусків ExampleTest — приклад викладача, не авторський внесок.

[Копії XML і TXT звітів](evidence/surefire/) (локальні властивості вилучено). [Аналіз інших падінь](test-lead-review.md).
