# Таблиця розподілу задач — Спринт 4 «Автоматизація: JUnit 5 і Selenium WebDriver»

**Команда:** autorate_QA (`qa-autorate`)  
**Період:** W8–W9  
**Норматив (4 особи):** ≥16 юніт-тестів (≥3 на особу за комітами), ≥6 UI-тестів (`@Tag("ui")`), 1–2 сценарії Selenium IDE, ≥3 дефекти модуля.

| ID | Задача | Артефакт у репозиторії | Відповідальний | Роль | Термін | Статус |
|---|---|---|---|---|---|---|
| T-01 | Розгортання репозиторію, підключення `autorate-module` v1, налаштування `pom.xml` та `.gitignore` | `pom.xml`, `.gitignore`, `src/main/...` | Артем Литвиненко | Test Engineer | W8, День 2 | Done |
| T-02 | Запис сценарію у Selenium IDE та збереження Java-експорту | `selenium-ide/autorate.side`, `selenium-ide/export/TC02InvalidLoginAndOverallRatingTest.java` | Артем Литвиненко | Test Engineer | W8, День 4 | Done |
| T-03 | Написання юніт-тестів `AutorateLytvynenkoTest` (5 методів) та додавання ID Issues у коментарях | `src/test/java/ua/kpi/tzyapz/autorate/AutorateLytvynenkoTest.java` | Артем Литвиненко | Test Engineer | W8, День 5 | Done |
| T-04 | Розробка 6 UI-тестів Selenium WebDriver 4 (`TC-01`..`TC-06`) з `@Tag("ui")` | `src/test/java/ua/kpi/tzyapz/autorate/ui/AutorateUiTest.java` | Артем Литвиненко | Test Engineer | W9, День 2 | Done |
| T-05 | Написання юніт-тестів `ModelSearchTest` (`BL-60`, `BL-70` — 5 методів) | `src/test/java/ua/kpi/tzyapz/autorate/ModelSearchTest.java` | Вадим Соколов | Scrum Master | W9, День 1 | Done |
| T-06 | Створення та ведення таблиці розподілу задач спринта | `docs/task-board.md` | Вадим Соколов | Scrum Master | W9, День 1 | Done |
| T-07 | Реєстрація 6 виявлених дефектів модуля v1 у GitHub Issues (`#1`–`#6`) з міткою `module` | GitHub Issues (`module`) | Вадим Соколов | Scrum Master | W9, День 1 | Done |
| T-08 | Написання юніт-тестів `RatingAggregatorTest` (`BL-10`, `BL-20` — 6 методів) | `src/test/java/ua/kpi/tzyapz/autorate/RatingAggregatorTest.java` | Дмитро Томашук | Test Lead | W9, День 3 | Done |
| T-09 | Написання юніт-тестів `VoteValidatorTest` (`BL-30`, `BL-40`, `BL-50`, `BL-80` — 6 методів) | `src/test/java/ua/kpi/tzyapz/autorate/VoteValidatorTest.java` | Арсен Тарасюк | Test Analyst | W9, День 3 | Done |
| T-10 | Складання матриці покриття BL-вимог та специфікації UI-сценаріїв | `docs/coverage-matrix.md`, `docs/ui-scenarios.md` | Арсен Тарасюк | Test Analyst | W9, День 4 | Done |
| T-11 | Проведення Code Review усіх тест-класів за чек-листом §5.3 | GitHub Commits / `docs/coverage-matrix.md` | Вадим Соколов | Reviewer | W9, День 4 | Done |
| T-12 | Оновлення командного `README.md` та оформлення протоколу Surefire | `README.md`, `docs/surefire-summary.md` | Дмитро Томашук | Test Lead | W9, День 4 | Done |
| T-13 | Проведення ретроспективи та фіксація протоколу | `docs/retro-sprint4.md` | Вадим Соколов | Scrum Master | W9, День 5 | Done |
| T-14 | Демонстрація проєкту на захисті: живий запуск `mvn clean test`, Surefire, WebDriver та Selenium IDE | Заняття 2 (W9) | Дмитро Томашук | Test Lead | W9, Заняття 2 | Planned |
