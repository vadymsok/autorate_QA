# Реєстр дефектів модуля — Sprint 4

База: SRS 1.1, v1.0.0. Модуль не змінюємо. 6 закладених дефектів і одна додаткова контрактна розбіжність; усі сім зареєстровані й перевірені Scrum Master 03.12.2026. Severity/Priority — класифікація карток.

| ID | Вимога | Дефект | Severity | Priority | Тест | GitHub Issue |
|---|---|---|---|---|---|---|
| MOD-RA-01 | BL-10 | Округлення рейтингу вниз замість математичного | Major | High | `RatingAggregatorTest#weightedAverageRoundsHalfUp` | ISSUE[MOD-RA-01] (#3) |
| MOD-RA-02 | BL-20 / F-130 | Модель з 4 голосами включено у тижневий рейтинг | Major | High | `RatingAggregatorTest#topNRequiresAtLeastFiveVotes; AutorateLytvynenkoTest#topNRespectsNonPositiveLimitAndMinVotes` | ISSUE[MOD-RA-02] (#1) |
| MOD-RA-03 | BL-10 | Недопустимий голос перериває розрахунок рейтингу | Major | High | `RatingAggregatorTest#invalidVotesAreIgnored; AutorateLytvynenkoTest#averageIgnoresInvalidInputs` | ISSUE[MOD-RA-03] (#4) |
| MOD-VV-01 | BL-30 | Голос за іншу модель того самого користувача відхиляється | Major | High | `VoteValidatorTest#distinctUserModelPairIsAccepted` | ISSUE[MOD-VV-01] (#5) |
| MOD-VV-02 | BL-40 | Валідна оцінка 5 відхиляється | Major | High | `VoteValidatorTest#ratingBoundaries` | ISSUE[MOD-VV-02] (#6) |
| MOD-MS-01 | BL-60 | Порожній, пробільний або null-запит повертає каталог | Major | High | `ModelSearchTest#emptyOrBlankQueryReturnsEmptyList` | ISSUE[MOD-MS-01] (#7) |
| MOD-MS-02 | BL-70 | Сортування виконується за зростанням рейтингу | Major | High | `AutorateLytvynenkoTest#sortByRatingDoesNotMutateInputList` | ISSUE[MOD-MS-02] (#2) |

## Стан трекера після перевірки 03.12.2026

- #1: опис і oracle порогу 5 виправлено; #2: опис сортування виправлено; #7: додано відсутність IllegalArgumentException для null.
- Усі сім карток мають мітку `module` і залишаються Open. Вадим Соколов (`vadymsok`, Scrum Master) опублікував коментарі Reviewed / Confirmed під усіма сімома Issues.
- Номери внесено в `issue-map.json`, скрипт прив’язки виконано. Фінальне відтворення: [Surefire](surefire-summary.md).
- [Описи й посилання на фінальні докази](issue-drafts.md). Дефекти не закриваємо до виправлення модуля.

## Підтверджені номери трекера

- MOD-RA-01: [#3](https://github.com/vadymsok/autorate_QA/issues/3)
- MOD-RA-02: [#1](https://github.com/vadymsok/autorate_QA/issues/1)
- MOD-RA-03: [#4](https://github.com/vadymsok/autorate_QA/issues/4)
- MOD-VV-01: [#5](https://github.com/vadymsok/autorate_QA/issues/5)
- MOD-VV-02: [#6](https://github.com/vadymsok/autorate_QA/issues/6)
- MOD-MS-01: [#7](https://github.com/vadymsok/autorate_QA/issues/7)
- MOD-MS-02: [#2](https://github.com/vadymsok/autorate_QA/issues/2)
