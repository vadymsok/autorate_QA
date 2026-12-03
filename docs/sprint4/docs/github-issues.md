# Реєстр дефектів модуля — Sprint 4

База: SRS 1.1, v1.0.0. Модуль не змінюємо. 6 закладених дефектів і одна додаткова контрактна розбіжність; зарахування до нормативу — після фактичної реєстрації. Severity/Priority — запропонована класифікація.

| ID | Вимога | Дефект | Severity | Priority | Тест | GitHub Issue |
|---|---|---|---|---|---|---|
| MOD-RA-01 | BL-10 | Округлення рейтингу вниз замість математичного | Major | High | `RatingAggregatorTest#weightedAverageRoundsHalfUp` | ISSUE[MOD-RA-01] |
| MOD-RA-02 | BL-20 / F-130 | Модель з 4 голосами включено у тижневий рейтинг | Major | High | `RatingAggregatorTest#topNRequiresAtLeastFiveVotes; AutorateLytvynenkoTest#topNRespectsNonPositiveLimitAndMinVotes` | ISSUE[MOD-RA-02] |
| MOD-RA-03 | BL-10 | Недопустимий голос перериває розрахунок рейтингу | Major | High | `RatingAggregatorTest#invalidVotesAreIgnored; AutorateLytvynenkoTest#averageIgnoresInvalidInputs` | ISSUE[MOD-RA-03] |
| MOD-VV-01 | BL-30 | Голос за іншу модель того самого користувача відхиляється | Major | High | `VoteValidatorTest#distinctUserModelPairIsAccepted` | ISSUE[MOD-VV-01] |
| MOD-VV-02 | BL-40 | Валідна оцінка 5 відхиляється | Major | High | `VoteValidatorTest#ratingBoundaries` | ISSUE[MOD-VV-02] |
| MOD-MS-01 | BL-60 | Порожній або пробільний запит повертає каталог | Major | High | `ModelSearchTest#emptyOrBlankQueryReturnsEmptyList` | ISSUE[MOD-MS-01] |
| MOD-MS-02 | BL-70 | Сортування виконується за зростанням рейтингу | Major | High | `AutorateLytvynenkoTest#sortByRatingDoesNotMutateInputList` | ISSUE[MOD-MS-02] |

## Дії в GitHub

- #1: за рев’ю існує звіт BL-20 з неправильним oracle. Замінити його описом MOD-RA-02; межа 5 зі SRS 1.1.
- #2: за наявним кодом відповідає BL-70; звірити назву та замінити описом MOD-MS-02.
- Для інших п’яти ключів створити Issues (або доповнити наявні відповідні, якщо вже створено). Усі сім — label `module`, не закривати до виправлення v2.
- Після публікації вписати реальні номери у `issue-map.json` і запустити `python3 scripts/link-issues.py`.
- [Готові описи](issue-drafts.md). Незалежна перевірка Scrum Master обов’язкова; не ставити фіктивні дати/підписи.
