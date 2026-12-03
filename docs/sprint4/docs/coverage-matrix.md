# Матриця покриття — Sprint 4

База: [SRS 1.1 §5](../../sprint2/SRS-1.1.md), [тест-кейси Sprint 3](../../sprint3/test-cases.xlsx). 22 авторські unit-методи; 6 UI-методів; ExampleTest (3) — зразок, не норматив. Результати після редакції: [Surefire](surefire-summary.md). Незалежний reviewer наведений як запропонований, не як факт схвалення.

| BL | Клас#метод | Оракул / дані | Автор | Issue | Рецензент / статус |
|---|---|---|---|---|---|
| BL-10 | `RatingAggregatorTest#weightedAverageRoundsHalfUp` | 3.75→3.8; 4.25→4.3 | Томашук | ISSUE[MOD-RA-01] (#3) | Тарасюк — очікує |
| BL-10 | `RatingAggregatorTest#emptyAndNullCollectionContract` | []→0; null-колекція→IAE | Томашук | — | Тарасюк — очікує |
| BL-10 | `RatingAggregatorTest#invalidVotesAreIgnored` | 0/6, 0/4 ігноруються | Томашук | ISSUE[MOD-RA-03] (#4) | Тарасюк — очікує |
| BL-20 | `RatingAggregatorTest#topNRequiresAtLeastFiveVotes` | 3/4 виключено, 5/6 включено | Томашук | ISSUE[MOD-RA-02] (#1) | Тарасюк — очікує |
| BL-20 | `RatingAggregatorTest#topNSortsAndLimits` | рейтинги ↓, рівні A–Z, ліміт N | Томашук | — | Тарасюк — очікує |
| BL-20 | `RatingAggregatorTest#topNWithNonPositiveLimitIsEmpty` | N=-1/0→[] | Томашук | — | Тарасюк — очікує |
| BL-30 | `VoteValidatorTest#duplicateVoteForSameModelIsRejected` | повтор (u1,m1) відхилити | Тарасюк | — | Соколов — очікує |
| BL-30 | `VoteValidatorTest#distinctUserModelPairIsAccepted` | (u1,m2), (u2,m1) дозволено | Тарасюк | ISSUE[MOD-VV-01] (#5) | Соколов — очікує |
| BL-40 | `VoteValidatorTest#ratingBoundaries` | 0/6 відхилити, 1/4/5 дозволено | Тарасюк | ISSUE[MOD-VV-02] (#6) | Соколов — очікує |
| BL-50 | `VoteValidatorTest#commentLengthBoundaries` | 0,199,200 дозволено; 201 відхилити | Тарасюк | — | Соколов — очікує |
| BL-80 | `VoteValidatorTest#stopWordsAreValidated` | spam/scam/casino/казино без регістру; spammy дозволено | Тарасюк | — | Соколов — очікує |
| BL-30/80 | `VoteValidatorTest#requiredArgumentsAndCustomStopWords` | null обов’язкових аргументів→IAE; BAN, banana | Тарасюк | — | Соколов — очікує |
| BL-60 | `ModelSearchTest#searchByPrefixIgnoresCase` | точний список у вхідному порядку; латиниця/кирилиця | Соколов | — | Литвиненко — очікує |
| BL-60 | `ModelSearchTest#emptyOrBlankQueryReturnsEmptyList` | порожній/пробільний→[]; null→IAE за §5 | Соколов | ISSUE[MOD-MS-01] (#7) | Литвиненко — очікує |
| BL-60 | `ModelSearchTest#searchNullModelsThrows` | null-колекція→IAE | Соколов | — | Литвиненко — очікує |
| BL-70 | `ModelSearchTest#sortByRatingTieBreaksAlphabetically` | рівні рейтинги A–Z (контракт API) | Соколов | — | Литвиненко — очікує |
| BL-70 | `ModelSearchTest#sortByRatingNullModelsThrows` | null-колекція→IAE | Соколов | — | Литвиненко — очікує |
| BL-10 | `AutorateLytvynenkoTest#averageIgnoresInvalidInputs` | валідний 4/2 + недопустимі→4.0 | Литвиненко | ISSUE[MOD-RA-03] (#4) | Томашук — очікує |
| BL-20 | `AutorateLytvynenkoTest#topNRespectsNonPositiveLimitAndMinVotes` | 4/5 голосів; N=0/-2 | Литвиненко | ISSUE[MOD-RA-02] (#1) | Томашук — очікує |
| BL-30/50 | `AutorateLytvynenkoTest#duplicateVoteAndLongCommentValidation` | повтор, 201 символ; rating=4, рівно дві помилки | Литвиненко | — | Томашук — очікує |
| BL-70 | `AutorateLytvynenkoTest#sortByRatingDoesNotMutateInputList` | 3.8/4.8→4.8/3.8; новий список | Литвиненко | ISSUE[MOD-MS-02] (#2) | Томашук — очікує |
| BL-80 | `AutorateLytvynenkoTest#stopWordsDetectionAndNullCollectionException` | SPAM/Scam/КАЗИНО/CaSiNo; null стоп-список | Литвиненко | — | Томашук — очікує |

## UI

| TC | Метод | Вимога | Автор | Рецензент / статус |
|---|---|---|---|---|
| TC-002 | `AutorateUiTest#invalidLoginShowsErrorMessage` | F-40 / GUI-30 | Литвиненко | Тарасюк — очікує |
| TC-004 | `AutorateUiTest#popularMakeOpensBrandModelsTable` | F-10 | Литвиненко | Тарасюк — очікує |
| TC-005 | `AutorateUiTest#overallRatingOpensModelsTable` | F-70 | Литвиненко | Тарасюк — очікує |
| TC-006 | `AutorateUiTest#makeDetailsHaveLogoAndColumns` | F-60 | Литвиненко | Тарасюк — очікує |
| TC-022 | `AutorateUiTest#registrationFormValidationAndPageLoad` | F-30 / GUI-20 / GUI-40 | Литвиненко | Тарасюк — очікує |
| TC-019 | `AutorateUiTest#overallRatingPaginationHasNoDuplicates` | F-10 / F-120 | Литвиненко | Тарасюк — очікує |

[Деталі UI-сценаріїв](ui-scenarios.md). [Журнал review](code-review.md). Приклад `ExampleTest` переглядається окремо, не зараховується до авторського нормативу.
