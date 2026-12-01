# Картки дефектів / розбіжностей — RatingAggregator v1

Автор підготовки: Томашук Дмитро. Середовище: оригінальний модуль викладача v1, SRS 1.1 §5. Локальні ID не є номерами GitHub Issues. Зіставити з наявними Issues #1–#6, не дублювати записи. Severity запропоновано, погоджує команда.

## MOD-RA-01 — математичне округлення виконується неправильно
- Вимога: BL-10; Severity: Major; Priority: High.
- Тест: `RatingAggregatorTest.weightedAverageRoundsHalfUp`.
- Кроки: передати голоси (оцінка=3, вага=1) і (оцінка=4, вага=3) у `average`.
- Очікувано: (3+12)/4 = 3.75 → 3.8.
- Фактично (прямий виклик Java): 3.7. Причина: `RoundingMode.DOWN`.
- Відтворення: `mvn '-Dtest=RatingAggregatorTest#weightedAverageRoundsHalfUp' test`.

## MOD-RA-02 — модель з 4 голосами потрапляє в рейтинг тижня
- Вимога: BL-20 / F-130 SRS 1.1; Severity: Major; Priority: High.
- Тест: `RatingAggregatorTest.topNRequiresAtLeastFiveVotes`.
- Кроки: `topN(List.of(new CarModel("Audi", "A6", 4.8, 4)), 1)`.
- Очікувано: порожній список (поріг 5 за SRS 1.1).
- Фактично (прямий виклик Java): список містить Audi A6.
- Причина: `MIN_VOTES = 3`, фільтр `votes() > MIN_VOTES`.
- Важливо: SRS 1.0 задавала ≥3. Тоді закладений дефект проявляється при 3 голосах (модель виключено). Не змішувати очікування двох версій.
- Відтворення: `mvn '-Dtest=RatingAggregatorTest#topNRequiresAtLeastFiveVotes' test`.

## MOD-RA-03 — невалідний голос перериває розрахунок
- Вимога: BL-10 SRS 1.1; Severity: Major (попередньо); Priority: High.
- Тест: `RatingAggregatorTest.invalidVotesAreIgnored`.
- Кроки: передати коректний голос (4,2) і невалідний (0,1).
- Очікувано: невалідний ігнорується, рейтинг 4.0.
- Фактично (прямий виклик Java): IllegalArgumentException.
- Відтворення: `mvn '-Dtest=RatingAggregatorTest#invalidVotesAreIgnored' test`.
- Це розбіжність SRS 1.1 з контрактом SRS 1.0, а не додатковий закладений дефект викладача. Потрібне узгодження версії вимог. Якщо затвердять SRS 1.0, очікуваним буде виняток.

## Підтвердження JUnit / Surefire 01.12.2026

| ID | Фактичні результати |
|---|---|
| MOD-RA-01 | 2 failures: очікувано 3.8 та 4.3, фактично 3.7 та 4.2 |
| MOD-RA-02 | 1 failure: модель з 4 голосами включена |
| MOD-RA-03 | 4 errors: IllegalArgumentException при оцінках 0/6 та репутації 0/4 |

Доказ: [RatingAggregatorTest.txt](evidence/surefire/ua.kpi.tzyapz.autorate.RatingAggregatorTest.txt), [зведений протокол](surefire-summary.md). Номери Issues не встановлено.
