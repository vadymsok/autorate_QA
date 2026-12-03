# Готові описи GitHub Issues

Копіювати назву та блок опису окремо для кожної картки. Обрати/створити label `module`. Базове середовище факту: macOS ARM64, Java 17.0.21.1, Maven 3.10.2, JUnit 5.10.2, v1.0.0, звіти 01.12 та 03.12.2026 до правок. Фінальний прогін 03.12.2026 підтверджено у [Surefire](surefire-summary.md), зокрема [combined](evidence/final/combined/). Git SHA не визначено; fingerprint зафіксовано.

## [MOD-RA-01] Округлення рейтингу вниз замість математичного

**ID:** MOD-RA-01  
**Severity:** Major  
**Priority:** High  
**Label:** module  
**Environment:** autorate-module v1.0.0; SRS 1.1; macOS ARM64, JDK 17.0.21.1, Maven 3.10.2; фінальні Surefire-звіти 03.12.2026.  
**Requirement:** BL-10  
**Test:** `RatingAggregatorTest#weightedAverageRoundsHalfUp`  
**Класифікація:** Закладений дефект

**Steps to reproduce:**
1. З кореня репозиторію перейти `cd docs/sprint4`.
2. Виконати `mvn '-Dtest=RatingAggregatorTest#weightedAverageRoundsHalfUp' test`.
3. Перевірити вхідний набір: (3×1 + 4×3)/4 = 3.75.

**Expected:** 3.8.

**Actual (фінальний Surefire):** 3.7 (RoundingMode.DOWN).

**Evidence:** `docs/sprint4/docs/evidence/final/combined/ua.kpi.tzyapz.autorate.RatingAggregatorTest.txt` (фінальний прогін 03.12.2026). Контрольне підтвердження після рев’ю: `docs/sprint4/docs/evidence/post-review-direct-java.txt`. Код: `docs/sprint4/src/test/java/ua/kpi/tzyapz/autorate/RatingAggregatorTest.java`.

**Acceptance:** після виправлення модуля тест проходить без послаблення очікувань. До Sprint 5 залишити тест червоним, звіт відкритим.

**Review:** Reviewed / Confirmed — Вадим Соколов (`vadymsok`), 03.12.2026. Коментарі — в опублікованих [Issues](github-issues.md).


## [MOD-RA-02] Модель з 4 голосами включено у тижневий рейтинг

**ID:** MOD-RA-02  
**Severity:** Major  
**Priority:** High  
**Label:** module  
**Environment:** autorate-module v1.0.0; SRS 1.1; macOS ARM64, JDK 17.0.21.1, Maven 3.10.2; фінальні Surefire-звіти 03.12.2026.  
**Requirement:** BL-20 / F-130  
**Test:** `RatingAggregatorTest#topNRequiresAtLeastFiveVotes; AutorateLytvynenkoTest#topNRespectsNonPositiveLimitAndMinVotes`  
**Класифікація:** Закладений дефект порогу; oracle SRS 1.1

**Steps to reproduce:**
1. З кореня репозиторію перейти `cd docs/sprint4`.
2. Виконати `mvn '-Dtest=RatingAggregatorTest#topNRequiresAtLeastFiveVotes' test`.
3. Перевірити вхідний набір: Audi A6, rating=4.8, votes=4; N=1.

**Expected:** [] (мінімум 5 голосів за SRS 1.1).

**Actual (фінальний Surefire):** [Audi A6] (фільтр votes > 3).

**Evidence:** `docs/sprint4/docs/evidence/final/combined/ua.kpi.tzyapz.autorate.RatingAggregatorTest.txt` (фінальний прогін 03.12.2026). Контрольне підтвердження після рев’ю: `docs/sprint4/docs/evidence/post-review-direct-java.txt`. Код: `docs/sprint4/src/test/java/ua/kpi/tzyapz/autorate/RatingAggregatorTest.java`.

**Acceptance:** після виправлення модуля тест проходить без послаблення очікувань. До Sprint 5 залишити тест червоним, звіт відкритим.

**Review:** Reviewed / Confirmed — Вадим Соколов (`vadymsok`), 03.12.2026. Коментарі — в опублікованих [Issues](github-issues.md).


## [MOD-RA-03] Недопустимий голос перериває розрахунок рейтингу

**ID:** MOD-RA-03  
**Severity:** Major  
**Priority:** High  
**Label:** module  
**Environment:** autorate-module v1.0.0; SRS 1.1; macOS ARM64, JDK 17.0.21.1, Maven 3.10.2; фінальні Surefire-звіти 03.12.2026.  
**Requirement:** BL-10  
**Test:** `RatingAggregatorTest#invalidVotesAreIgnored; AutorateLytvynenkoTest#averageIgnoresInvalidInputs`  
**Класифікація:** Додаткова розбіжність між v1 та SRS 1.1, не рахувати як окремий закладений дефект

**Steps to reproduce:**
1. З кореня репозиторію перейти `cd docs/sprint4`.
2. Виконати `mvn '-Dtest=RatingAggregatorTest#invalidVotesAreIgnored' test`.
3. Перевірити вхідний набір: Голоси (4,2) і (0,1).

**Expected:** 4.0, недопустимий голос ігнорується.

**Actual (фінальний Surefire):** IllegalArgumentException.

**Evidence:** `docs/sprint4/docs/evidence/final/combined/ua.kpi.tzyapz.autorate.RatingAggregatorTest.txt` (фінальний прогін 03.12.2026). Контрольне підтвердження після рев’ю: `docs/sprint4/docs/evidence/post-review-direct-java.txt`. Код: `docs/sprint4/src/test/java/ua/kpi/tzyapz/autorate/RatingAggregatorTest.java`.

**Acceptance:** після виправлення модуля тест проходить без послаблення очікувань. До Sprint 5 залишити тест червоним, звіт відкритим.

**Review:** Reviewed / Confirmed — Вадим Соколов (`vadymsok`), 03.12.2026. Коментарі — в опублікованих [Issues](github-issues.md).


## [MOD-VV-01] Голос за іншу модель того самого користувача відхиляється

**ID:** MOD-VV-01  
**Severity:** Major  
**Priority:** High  
**Label:** module  
**Environment:** autorate-module v1.0.0; SRS 1.1; macOS ARM64, JDK 17.0.21.1, Maven 3.10.2; фінальні Surefire-звіти 03.12.2026.  
**Requirement:** BL-30  
**Test:** `VoteValidatorTest#distinctUserModelPairIsAccepted`  
**Класифікація:** Закладений дефект

**Steps to reproduce:**
1. З кореня репозиторію перейти `cd docs/sprint4`.
2. Виконати `mvn '-Dtest=VoteValidatorTest#distinctUserModelPairIsAccepted' test`.
3. Перевірити вхідний набір: existing=[Vote(u1,m1,4,2,"")]; validate(u1,m2,4,"",existing).

**Expected:** [].

**Actual (фінальний Surefire):** [повторний голос].

**Evidence:** `docs/sprint4/docs/evidence/final/combined/ua.kpi.tzyapz.autorate.VoteValidatorTest.txt` (фінальний прогін 03.12.2026). Контрольне підтвердження після рев’ю: `docs/sprint4/docs/evidence/post-review-direct-java.txt`. Код: `docs/sprint4/src/test/java/ua/kpi/tzyapz/autorate/VoteValidatorTest.java`.

**Acceptance:** після виправлення модуля тест проходить без послаблення очікувань. До Sprint 5 залишити тест червоним, звіт відкритим.

**Review:** Reviewed / Confirmed — Вадим Соколов (`vadymsok`), 03.12.2026. Коментарі — в опублікованих [Issues](github-issues.md).


## [MOD-VV-02] Валідна оцінка 5 відхиляється

**ID:** MOD-VV-02  
**Severity:** Major  
**Priority:** High  
**Label:** module  
**Environment:** autorate-module v1.0.0; SRS 1.1; macOS ARM64, JDK 17.0.21.1, Maven 3.10.2; фінальні Surefire-звіти 03.12.2026.  
**Requirement:** BL-40  
**Test:** `VoteValidatorTest#ratingBoundaries`  
**Класифікація:** Закладений дефект

**Steps to reproduce:**
1. З кореня репозиторію перейти `cd docs/sprint4`.
2. Виконати `mvn '-Dtest=VoteValidatorTest#ratingBoundaries' test`.
3. Перевірити вхідний набір: validate(u1,m1,5,"",[]).

**Expected:** [].

**Actual (фінальний Surefire):** [оцінка поза межами 1..5].

**Evidence:** `docs/sprint4/docs/evidence/final/combined/ua.kpi.tzyapz.autorate.VoteValidatorTest.txt` (фінальний прогін 03.12.2026). Контрольне підтвердження після рев’ю: `docs/sprint4/docs/evidence/post-review-direct-java.txt`. Код: `docs/sprint4/src/test/java/ua/kpi/tzyapz/autorate/VoteValidatorTest.java`.

**Acceptance:** після виправлення модуля тест проходить без послаблення очікувань. До Sprint 5 залишити тест червоним, звіт відкритим.

**Review:** Reviewed / Confirmed — Вадим Соколов (`vadymsok`), 03.12.2026. Коментарі — в опублікованих [Issues](github-issues.md).


## [MOD-MS-01] Порожній, пробільний або null-запит повертає каталог

**ID:** MOD-MS-01  
**Severity:** Major  
**Priority:** High  
**Label:** module  
**Environment:** autorate-module v1.0.0; SRS 1.1; macOS ARM64, JDK 17.0.21.1, Maven 3.10.2; фінальні Surefire-звіти 03.12.2026.  
**Requirement:** BL-60  
**Test:** `ModelSearchTest#emptyOrBlankQueryReturnsEmptyList`  
**Класифікація:** Закладений дефект; null → IllegalArgumentException за §5; та сама гілка v1, не окремий дефект

**Steps to reproduce:**
1. З кореня репозиторію перейти `cd docs/sprint4`.
2. Виконати `mvn '-Dtest=ModelSearchTest#emptyOrBlankQueryReturnsEmptyList' test`.
3. Перевірити вхідний набір: query=""; непорожній каталог. Додатково query=null (загальний контракт §5).

**Expected:** [] для порожнього/пробільного; IllegalArgumentException для null за загальним контрактом §5.

**Actual (фінальний Surefire):** Усі 5 моделей каталогу для порожнього, пробільного та null-запиту; для null виняток не виникає.

**Evidence:** `docs/sprint4/docs/evidence/final/combined/ua.kpi.tzyapz.autorate.ModelSearchTest.txt` (фінальний прогін 03.12.2026). Контрольне підтвердження після рев’ю: `docs/sprint4/docs/evidence/post-review-direct-java.txt`. Код: `docs/sprint4/src/test/java/ua/kpi/tzyapz/autorate/ModelSearchTest.java`.

**Acceptance:** після виправлення модуля тест проходить без послаблення очікувань. До Sprint 5 залишити тест червоним, звіт відкритим.

**Review:** Reviewed / Confirmed — Вадим Соколов (`vadymsok`), 03.12.2026. Коментарі — в опублікованих [Issues](github-issues.md).


## [MOD-MS-02] Сортування виконується за зростанням рейтингу

**ID:** MOD-MS-02  
**Severity:** Major  
**Priority:** High  
**Label:** module  
**Environment:** autorate-module v1.0.0; SRS 1.1; macOS ARM64, JDK 17.0.21.1, Maven 3.10.2; фінальні Surefire-звіти 03.12.2026.  
**Requirement:** BL-70  
**Test:** `AutorateLytvynenkoTest#sortByRatingDoesNotMutateInputList`  
**Класифікація:** Закладений дефект

**Steps to reproduce:**
1. З кореня репозиторію перейти `cd docs/sprint4`.
2. Виконати `mvn '-Dtest=AutorateLytvynenkoTest#sortByRatingDoesNotMutateInputList' test`.
3. Перевірити вхідний набір: [Skoda Octavia 3.8, BMW M3 4.8].

**Expected:** [BMW M3, Skoda Octavia], вхід без змін.

**Actual (фінальний Surefire):** [Skoda Octavia, BMW M3].

**Evidence:** `docs/sprint4/docs/evidence/final/combined/ua.kpi.tzyapz.autorate.AutorateLytvynenkoTest.txt` (фінальний прогін 03.12.2026). Контрольне підтвердження після рев’ю: `docs/sprint4/docs/evidence/post-review-direct-java.txt`. Код: `docs/sprint4/src/test/java/ua/kpi/tzyapz/autorate/AutorateLytvynenkoTest.java`.

**Acceptance:** після виправлення модуля тест проходить без послаблення очікувань. До Sprint 5 залишити тест червоним, звіт відкритим.

**Review:** Reviewed / Confirmed — Вадим Соколов (`vadymsok`), 03.12.2026. Коментарі — в опублікованих [Issues](github-issues.md).
