# Дефекти регресії — Sprint 5

**Продукт:** АвтоРейт v2 / demo  
**Виконавець:** Арсен Тарасюк, Test Engineer  
**Дата автоматизованих прогонів:** 09.12.2026  
**Стан:** проміжний; ручна регресія та тріаж не завершені.

## 1. Ретест дефектів v1

| ID | Вимога | Опис | Результат v2 | Issue / джерело |
|---|---|---|---|---|
| BUG-101 | F-110 | Картка Diablo не містить повного набору окремих полів із F-110 | Not Run | ../sprint3/bug-reports.md#bug-101 |
| BUG-103 | GUI-10 | Сторінка Diablo розтягується до 5428 px на desktop viewport 1348 px | Not Run | ../sprint3/bug-reports.md#bug-103 |
| BUG-105 | GUI-60 | Пагінація Overall Rating вирівняна праворуч замість центру під таблицею | Not Run | ../sprint3/bug-reports.md#bug-105 |
| BUG-106 | GUI-60 | Каталог приймає номер 6 за наявності 5 сторінок і показує порожній список | Not Run | ../sprint3/bug-reports.md#bug-106 |
| BUG-107 | GUI-45 | Save активна на щойно відкритому Profile без змін | Not Run | ../sprint3/bug-reports.md#bug-107 |
| BUG-108 | GUI-70 | First Name у Profile не має пояснювальної підказки | Not Run | ../sprint3/bug-reports.md#bug-108 |
| BUG-109 | GUI-40 | Помилка порожнього Last Name неправильно називає First Name | Not Run | ../sprint3/bug-reports.md#bug-109 |
| BUG-111 | F-80 | Коментар прийнятого голосу за Diablo не з’являється у таблиці після повторного відкриття | Not Run | ../sprint3/bug-reports.md#bug-111 |
| BUG-112 | F-130 | З головної та каталогу немає доступного тижневого лідерборду за F-130 | Not Run | ../sprint3/bug-reports.md#bug-112 |
| BUG-113 | F-90 | Порожній Comment дозволяє успішно зарахувати голос за Veneno | Not Run | ../sprint3/bug-reports.md#bug-113 |
| MOD-RA-01 | BL-10 | Округлення рейтингу вниз замість математичного | Verified — кандидат Closed | https://github.com/vadymsok/autorate_QA/issues/3 |
| MOD-RA-02 | BL-20 | Модель з 4 голосами включено у тижневий рейтинг | Open — відтворено | https://github.com/vadymsok/autorate_QA/issues/1 |
| MOD-RA-03 | BL-10 | Недопустимий голос перериває розрахунок рейтингу | Open — відтворено | https://github.com/vadymsok/autorate_QA/issues/4 |
| MOD-VV-01 | BL-30 | Голос за іншу модель того самого користувача відхиляється | Verified — кандидат Closed | https://github.com/vadymsok/autorate_QA/issues/5 |
| MOD-VV-02 | BL-40 | Валідна оцінка 5 відхиляється | Verified — кандидат Closed | https://github.com/vadymsok/autorate_QA/issues/6 |
| MOD-MS-01 | BL-60 | Порожній, пробільний або null-запит повертає каталог | Open — відтворено | https://github.com/vadymsok/autorate_QA/issues/7 |
| MOD-MS-02 | BL-70 | Сортування виконується за зростанням рейтингу | Verified — кандидат Closed | https://github.com/vadymsok/autorate_QA/issues/2 |

Чотири модульні дефекти — кандидати на Closed після погодження Test Lead; три залишаються Open. Фактичні статуси GitHub цим документом не змінено. Для 10 demo-дефектів ретест Not Run.

## 2. REG-001 — регресія v2, BL-80

- [Issue #8](https://github.com/vadymsok/autorate_QA/issues/8) — Open за рев’ю викладача 13.12.2026.
- Severity: Major; Priority: P2 (пропозиція, до тріажу).
- Середовище: macOS 26.3.1 ARM64, Java 17.0.21.1, Maven 3.10.2, JUnit 5.10.2.
- Кроки: у робочій копії модуля v2 із тестами Sprint 4 виконати `mvn -B -ntp clean test`; перевірити тести BL-80.
- Очікувано: коментар зі стоп-словом відхилено, повернено помилку «недопустиме слово».
- Фактично: у VoteValidatorTest очікуваний список помилок замінено порожнім `[]`; у AutorateLytvynenkoTest перевірка наявності помилки повернула false.
- Порівняння: 8 Passed у v1 → 8 Failure у v2. Один дефект, не вісім.

| Тест | v1 | v2 |
|---|---|---|
| `AutorateLytvynenkoTest#stopWordsDetectionAndNullCollectionException(String)[1]` | Passed | Failed |
| `AutorateLytvynenkoTest#stopWordsDetectionAndNullCollectionException(String)[2]` | Passed | Failed |
| `AutorateLytvynenkoTest#stopWordsDetectionAndNullCollectionException(String)[3]` | Passed | Failed |
| `AutorateLytvynenkoTest#stopWordsDetectionAndNullCollectionException(String)[4]` | Passed | Failed |
| `VoteValidatorTest#stopWordsAreValidated(String, boolean)[1]` | Passed | Failed |
| `VoteValidatorTest#stopWordsAreValidated(String, boolean)[2]` | Passed | Failed |
| `VoteValidatorTest#stopWordsAreValidated(String, boolean)[3]` | Passed | Failed |
| `VoteValidatorTest#stopWordsAreValidated(String, boolean)[4]` | Passed | Failed |

Докази: [VoteValidator XML](surefire-v2/TEST-ua.kpi.tzyapz.autorate.VoteValidatorTest.xml), [Lytvynenko XML](surefire-v2/TEST-ua.kpi.tzyapz.autorate.AutorateLytvynenkoTest.xml), [лог](surefire-v2/regression-v2-unit.log); відповідні файли в `surefire-v1/`.

## 3. Deferred

BUG-102, BUG-104, BUG-110 — без погодженого oracle не перекласифіковано.

## 4. Обмеження та наступні дії

Автоматизовані тести виконані 09.12.2026 до запланованого затвердження 10.12.2026; потрібне документоване рішення Test Lead щодо прийнятності прогонів. 30 ручних TC і SEC-S10-001 не виконано. Дозвіл на security scan та staging не підтверджено. GO не обґрунтовано. Потрібні фактичні ручні перевірки, тріаж P1–P3 та оновлення Issues.

Джерела: `regression-log.xlsx`, `surefire-v1/`, `surefire-v2/`, `regression-plan.md`, `../sprint4/docs/github-issues.md`, `../sprint3/bug-reports.md`.

## 5. Уточнені фактичні результати ретестів 09.12.2026
Виконавець за журналом: Арсен Тарасюк.

- #1 / BL-20: `topNRespectsNonPositiveLimitAndMinVotes` повертає [Audi R8 (4 голоси), Porsche 911 (5)] замість [Porsche 911 (5)]. `topNRequiresAtLeastFiveVotes[2]` повертає Audi A6 з 4 голосами замість порожнього списку. 2 Failed. Рекомендація Reopened.
- #4 / BL-10: `invalidVotesAreIgnored[1..4]` — винятки «оцінка поза межами 1..5: 0/6» та «репутація поза межами 1..3: 0/4»; `averageIgnoresInvalidInputs` — виняток щодо оцінки 6. Очікувалося ігнорування невалідних голосів. 5 Errors. Рекомендація Reopened.
- #7 / BL-60: `emptyOrBlankQueryReturnsEmptyList[1]` — IllegalArgumentException не виникає; [2..4] — отримано 5 моделей замість 0. 4 Failed. Рекомендація Reopened.

Докази: [RatingAggregator](surefire-v2/TEST-ua.kpi.tzyapz.autorate.RatingAggregatorTest.xml), [Lytvynenko](surefire-v2/TEST-ua.kpi.tzyapz.autorate.AutorateLytvynenkoTest.xml), [ModelSearch](surefire-v2/TEST-ua.kpi.tzyapz.autorate.ModelSearchTest.xml). #2/#3/#5/#6 — Passed, кандидати Closed. За рев’ю 13.12 всі #1–#8 ще Open.

## 6. Рецензія REG-001
Документальна перевірка: заголовок «регресія v2», BL-80, expected/actual, 8 переходів, XML v1/v2 — наявні. Формальна позначка незалежного рецензента: ще не отримана. Артем має перевірити #8, опублікувати власний коментар з датою і додати його посилання сюди. Не підміняти людську рецензію цією звіркою.
