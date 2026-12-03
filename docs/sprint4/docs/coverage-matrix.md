# Матриця покриття вимог — Спринт 4

**Test Analyst:** Арсен Тарасюк. Продукт: АвтоРейт, `autorate-module` v1.0.0.  
База: [SRS 1.1, §5](../../sprint2/SRS-1.1.md), [план покриття](coverage-plan.md), [task-board](task-board.md), тестові класи поточного репозиторію.  
Стан: після T-09/T-10; командний звіт від 01.12.2026 та окремий фактичний прогін VoteValidatorTest від 03.12.2026.

Позначення: **наявний** — реалізований тестовий метод; **Surefire** — результат наявного командного прогону; **Java** — окремий контрольний запуск без JUnit; **план** — перевірку ще не автоматизовано. Наявність тесту не означає, що вимога виконується продуктом.

## 1. Трасування бізнес-логіки

Шлях до всіх класів: `../src/test/java/ua/kpi/tzyapz/autorate/` (пакет `ua.kpi.tzyapz.autorate`).

| BL | Правило SRS 1.1 | Клас і методи | Тестові дані / очікування | Автор | Стан / зауваження |
|---|---|---|---|---|---|
| BL-10 | Зважене середнє, математичне округлення до 1 знака; порожній список → 0.0; недопустимі значення ігноруються | RatingAggregatorTest: `weightedAverageRoundsHalfUp`, `emptyAndNullCollectionContract`, `invalidVotesAreIgnored` | 3.75→3.8; 4.25→4.3; порожній список; rating 0/6, вага 0/4 | Томашук | Surefire: 2 failures округлення (MOD-RA-01), 4 errors обробки недопустимих значень (MOD-RA-03). `AutorateLytvynenkoTest.averageEmptyAndInvalidInputs` очікує виняток, суперечить SRS 1.1. |
| BL-20 | Поріг ≥5 голосів; рівні рейтинги A–Z; порожній результат для недодатного N за контрактом модуля | RatingAggregatorTest: `topNRequiresAtLeastFiveVotes`, `topNSortsAndLimits`, `topNWithNonPositiveLimitIsEmpty` | 3/4 виключено, 5/6 включено; спадання, tie-break, N=-1/0 | Томашук | Surefire: 1 failure при 4 голосах (MOD-RA-02). Тест Литвиненка використовує MIN_VOTES=3, потрібне узгодження. |
| BL-30 | Один голос на користувача на модель | VoteValidatorTest: `duplicateVoteForSameModelIsRejected`, `distinctUserModelPairIsAccepted` | Існує (u1,m1); (u1,m1) відхилити; (u1,m2), (u2,m1) прийняти | Тарасюк | Surefire: 2 passed, 1 failure при (u1,m2); MOD-VV-01. |
| BL-40 | Оцінка 1..5 включно | VoteValidatorTest: `ratingBoundaries` | 0/6 відхилити; 1/4/5 прийняти | Тарасюк | Surefire: 4 passed, 1 failure при rating=5; MOD-VV-02. |
| BL-50 | Коментар до 200 символів включно; порожній дозволено | VoteValidatorTest: `commentLengthBoundaries` | 0,199,200 прийняти; 201 → «коментар задовгий» | Тарасюк | Surefire: 4 passed. |
| BL-60 | Пошук латиницею та кирилицею без урахування регістру; порожній запит → порожній результат | ModelSearchTest: `searchByPrefixIgnoresCase`, `emptyOrBlankQueryReturnsEmptyList`, `searchNullModelsThrows` | lam, DIA, a, f40, bmw; порожній/пробільний/null; null-колекція | Соколов | Surefire: 4 failures порожнього/пробільного/null запиту. Null — окреме питання контракту (SRS §5 загалом вимагає IAE); необхідні кириличні дані та перевірка складу знайдених моделей. |
| BL-70 | Моделі за спаданням рейтингу | AutorateLytvynenkoTest: `sortByRatingDoesNotMutateInputList`; ModelSearchTest: `sortByRatingTieBreaksAlphabetically`, `sortByRatingNullModelsThrows` | 3.8/4.8; рівні 4.8; незмінність вхідної колекції | Литвиненко / Соколов | Surefire: 1 failure порядку спадання; тести tie-break і null пройшли. |
| BL-80 | Коментар зі стоп-словом spam/scam/casino/казино відхиляється | VoteValidatorTest: `stopWordsAreValidated`; AutorateLytvynenkoTest: `stopWordsDetectionAndNullCollectionException` | SPAM, ScAm, CASINO, КАЗИНО; spammy, звичайний, порожній коментар | Тарасюк / Литвиненко | Surefire: 7 passed. Попередній Surefire Литвиненка: 4 passed. |
| §5 / контракт API | Null у обов'язкових аргументах → IllegalArgumentException; власний стоп-список за API | VoteValidatorTest: `requiredArgumentsAndCustomStopWords` | null userId/modelId/колекція/stopWords; BAN→ban, banana не є окремим словом | Тарасюк | Surefire: 1 passed (група assertions). Null для optional comment за Javadoc дозволено; загальне формулювання SRS про null потребує узгодження. |

Додаткові тести: `AutorateLytvynenkoTest.duplicateVoteAndLongCommentValidation` перевіряє BL-30/50, але використовує rating=5, який v1 помилково відхиляє; новий клас ізолює кожну вимогу. `ExampleTest` — 3 методи викладача (5 запусків), не авторський внесок.

## 2. Норматив та стан покриття

| Учасник | Наявні / додані авторські методи | Параметризовані запуски |
|---|---:|---:|
| Томашук | 6 | 16 (Surefire) |
| Литвиненко | 5 | 8 (Surefire) |
| Соколов | 5 | 12 (Surefire) |
| Тарасюк | 6 (новий клас) | 20 (Surefire, 03.12.2026) |
| Разом після інтеграції | 22 | 56 авторських запусків за двома окремими прогонами |

З урахуванням `ExampleTest`: 25 unit-методів, 61 очікуваний unit-запуск, якщо склад інших тестів не зміниться. Це прогноз кількості, не результат нового загального прогону. Попередній фактичний звіт: [Surefire](surefire-summary.md), 41 запуск. За наявністю методів норматив ≥16 загалом і ≥3 на учасника виконується після додавання нового класу; авторство комітів та review перевіряються у GitHub.

Усі 8 BL-вимог мають принаймні один тест після інтеграції. Це не 100% функціональна повнота: BL-60 потребує кириличного набору та перевірки ідентичності результатів; null-правила потребують узгодження. UI: [специфікація](ui-scenarios.md), 4 методи наявні, 2 заплановані, фактичний прогін UI не підтверджено.

## 3. Дефекти модуля для зв'язування з Issues

Локальні ID нижче не є реальними номерами GitHub. Узгодити з Scrum Master та реєстром Issues у GitHub; не створювати дублікати. Вихідний код v1 не змінювати.

| Локальний ID | Вимога | Відтворення | Очікувано | Фактично (Surefire 03.12.2026) | Тест |
|---|---|---|---|---|---|
| MOD-VV-01 | BL-30 | Збережено Vote(u1,m1,4,2,""); validate(u1,m2,4,"",existing) | `[]` — голос за іншу модель дозволено | `[повторний голос]` | `distinctUserModelPairIsAccepted` |
| MOD-VV-02 | BL-40 | validate(u1,m1,5,"",List.of()) | `[]` — 5 допустима | `[оцінка поза межами 1..5]` | `ratingBoundaries` |

Причини: у `VoteValidator.validate` для дубліката перевіряється лише `userId`, а умова `rating >= 5` виключає верхню допустиму межу. Пропозиція severity Major / priority High для обох (остаточно визначає команда). Реальні Issue URL та незалежне review ще не підтверджені.

## 4. Фактичний прогін нового набору — 03.12.2026

Команда: `mvn -Dtest=VoteValidatorTest test`. Середовище: macOS ARM64, Temurin JDK 17.0.21.1, Maven 3.10.2. JUnit/Surefire: **20 запусків, 18 passed, 2 failures, 0 errors, 0 skipped**. Час тестового набору: 0.074 с.

- `distinctUserModelPairIsAccepted(String, String)[1]`: неочікувана помилка «повторний голос» (MOD-VV-01).
- `ratingBoundaries(int, boolean)[4]`: неочікувана помилка «оцінка поза межами 1..5» (MOD-VV-02).

Докази: [XML](evidence/surefire/TEST-ua.kpi.tzyapz.autorate.VoteValidatorTest.xml), [TXT](evidence/surefire/ua.kpi.tzyapz.autorate.VoteValidatorTest.txt). З XML вилучено блок локальних системних властивостей; результати та повідомлення збережено. Це окремий прогін одного класу, не новий командний звіт. Test Lead має виконати фінальний загальний прогін після інтеграції змін колег. Реальні номери Issues та незалежне review потребують підтвердження.
