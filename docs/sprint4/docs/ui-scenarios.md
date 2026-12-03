# UI-сценарії Sprint 4

Джерело: `docs/sprint3/test-cases.xlsx`, аркуші Test cases та Data sets. Для всіх: Chrome, нова гостьова сесія, WebDriverWait, teardown quit(), без облікових секретів та без зміни даних каталогу. 03.12.2026: два окремі live-прогони та об’єднаний прогін — 6/6 Passed у кожному. Докази: [Surefire](surefire-summary.md).

| TC / вимога | Метод | Дії та очікування | Локатори | Межі |
|---|---|---|---|---|
| TC-002 / F-40 / GUI-30 | `invalidLoginShowsErrorMessage` | LOGIN-UNKNOWN: login b3_unknown_261116x, password Wrong!1234; Login; чекати Invalid username/password; Profile/Logout відсутні | name=login, name=password, button Login, .label-warning | LOGIN-EMPTY лишається окремим ручним піднабором; не заявляти весь TC Passed |
| TC-004 / F-10 | `popularMakeOpensBrandModelsTable` | Прочитати картку Popular Make; перейти за посиланням; URL і назва відповідають картці; є опис | a[href^=/make/], ancestor .card, .card-header/h2/h3/h4, p | Дані марки динамічні; назву не хардкодити |
| TC-005 / F-70 | `overallRatingOpensModelsTable` | Overall Rating; чекати рядки; перевірити Make, Model, Rank, Votes, Engine, Comments | a[href=/overall], table.cars tbody tr, thead th | Порожній заголовок фото не входить до 6 названих колонок |
| TC-006 / F-60 | `makeDetailsHaveLogoAndColumns` | Popular Make; перевірити логотип завантажено, опис, Model, Rank, Votes, Comments | a[href^=/make/], .card img, p, table.cars thead th | Не фіксувати кількість голосів |
| TC-022 / F-30 / GUI-20 / GUI-40 | `registrationFormValidationAndPageLoad` | Register; порожнє First Name після blur — червона межа, кнопка disabled; REG-VALID-UI — enabled; REG-MISMATCH — disabled; без submit | a[href=/register], id=username/firstName/lastName/password/confirmPassword, button Register | Перевірка клієнтської валідації, не створює акаунт |
| TC-019 / F-10 / F-120 | `overallRatingPaginationHasNoDuplicates` | Overall Rating; прочитати моделі/ранги, послідовно перейти » на всі доступні сторінки, чекати зміни набору; перевірити відсутність повторів | table.cars tbody tr td, page X of Y, » | Не заявляти повноту прихованої БД |

Запуск: `mvn -DexcludedGroups=none -Dtest=AutorateUiTest test`. Для видимого браузера: додати `-Dui.headless=false`. Повторний UI-прогін підтверджено. Фактичні статуси — у [Surefire](surefire-summary.md).
