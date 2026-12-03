# Дефекти RatingAggregator v1

Три картки, відтворення та факти: [реєстр](github-issues.md), [готові звіти](issue-drafts.md).

- **MOD-RA-01 (BL-10)** — Округлення рейтингу вниз замість математичного; Major/High. 3.8 → 3.7 (RoundingMode.DOWN). `RatingAggregatorTest#weightedAverageRoundsHalfUp`. ISSUE[MOD-RA-01] (#3).
- **MOD-RA-02 (BL-20 / F-130)** — Модель з 4 голосами включено у тижневий рейтинг; Major/High. [] (мінімум 5 голосів за SRS 1.1) → [Audi A6] (фільтр votes > 3). `RatingAggregatorTest#topNRequiresAtLeastFiveVotes; AutorateLytvynenkoTest#topNRespectsNonPositiveLimitAndMinVotes`. ISSUE[MOD-RA-02] (#1).
- **MOD-RA-03 (BL-10)** — Недопустимий голос перериває розрахунок рейтингу; Major/High. 4.0, недопустимий голос ігнорується → IllegalArgumentException. `RatingAggregatorTest#invalidVotesAreIgnored; AutorateLytvynenkoTest#averageIgnoresInvalidInputs`. ISSUE[MOD-RA-03] (#4).

MOD-RA-03 — окрема контрактна розбіжність SRS 1.1, не додатковий закладений дефект. Результати RatingAggregator у фінальному прогоні 03.12.2026: 16 запусків, 9 passed, 3 failures, 4 errors. [Доказ](evidence/final/combined/ua.kpi.tzyapz.autorate.RatingAggregatorTest.txt).
