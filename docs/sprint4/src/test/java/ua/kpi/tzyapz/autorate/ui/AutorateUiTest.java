package ua.kpi.tzyapz.autorate.ui;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.*;
import java.util.regex.*;
import static org.junit.jupiter.api.Assertions.*;

/** Артем Литвиненко — UI; редакція за рев'ю 03.12.2026. Кейси зі Sprint 3. */
@Tag("ui")
@DisplayName("АвтоРейт — WebDriver 4 / Sprint 3")
class AutorateUiTest {
    private static final String BASE_URL = "https://buggy.justtestit.org/";
    private static final By ROWS = By.cssSelector("table.cars tbody tr");
    private static final By HEADERS = By.cssSelector("table.cars thead th");
    private static final By MAKE = By.cssSelector("a[href^='/make/']");
    private static final By LOGIN = By.name("login");
    private static final By PASSWORD = By.name("password");
    private static final By LOGIN_BUTTON = By.xpath("//button[normalize-space(.)='Login']");
    private static final By REGISTER = By.xpath("//button[normalize-space(.)='Register']");
    private static final By NEXT = By.xpath("//*[self::a or self::button][normalize-space(.)='»' or normalize-space(.)='›' or normalize-space(.)='>>']");
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("ui.headless", "true"))) options.addArguments("--headless=new");
        options.addArguments("--window-size=1280,900");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        driver.get(BASE_URL);
        visible(LOGIN);
    }
    @AfterEach void closeBrowser() { if (driver != null) driver.quit(); }
    private WebElement visible(By by) { return wait.until(ExpectedConditions.visibilityOfElementLocated(by)); }
    private WebElement clickable(By by) { return wait.until(ExpectedConditions.elementToBeClickable(by)); }
    private boolean shown(By by) { return driver.findElements(by).stream().anyMatch(WebElement::isDisplayed); }
    private List<WebElement> rows() {
        return wait.until(d -> {
            List<WebElement> rs = d.findElements(ROWS);
            return rs.isEmpty() || rs.stream().anyMatch(r -> r.findElements(By.tagName("td")).isEmpty()) ? null : rs;
        });
    }
    private List<String> headings() {
        return wait.until(d -> {
            List<String> hs = d.findElements(HEADERS).stream().map(WebElement::getText)
                    .map(String::strip).filter(s -> !s.isEmpty()).toList();
            return hs.isEmpty() ? null : hs;
        });
    }
    private void overall() {
        clickable(By.cssSelector("a[href='/overall']")).click();
        wait.until(ExpectedConditions.urlContains("/overall"));
        rows();
    }
    private String popularMake() {
        WebElement link = clickable(MAKE);
        String href = link.getAttribute("href");
        WebElement card = link.findElement(By.xpath("ancestor::*[contains(concat(' ',normalize-space(@class),' '),' card ')][1]"));
        String cardText = card.getText();
        assertTrue(cardText.contains("Popular Make"));
        link.click();
        wait.until(ExpectedConditions.urlToBe(href));
        rows();
        // Match the destination brand heading to the actual card text, not a hard-coded brand.
        String brand = wait.until(d -> d.findElements(By.cssSelector(".card-header, h2, h3, h4"))
                .stream().filter(WebElement::isDisplayed).map(WebElement::getText).map(String::strip)
                .filter(t -> !t.isBlank() && !t.equals("Popular Make") && cardText.contains(t))
                .findFirst().orElse(null));
        assertFalse(brand.isBlank());
        return brand;
    }
    private void fill(By by, String value) { WebElement el = visible(by); el.clear(); el.sendKeys(value); }

    @Test
    @DisplayName("TC-002: LOGIN-UNKNOWN — неіснуючий логін відхилено, сеанс не створено")
    void invalidLoginShowsErrorMessage() {
        fill(LOGIN, "b3_unknown_261116x");
        fill(PASSWORD, "Wrong!1234");
        clickable(LOGIN_BUTTON).click();
        By error = By.cssSelector(".label-warning");
        wait.until(ExpectedConditions.textToBePresentInElementLocated(error, "Invalid username/password"));
        assertAll(() -> assertTrue(visible(error).getText().contains("Invalid username/password")),
                () -> assertFalse(shown(By.linkText("Profile"))),
                () -> assertFalse(shown(By.xpath("//*[self::a or self::button][normalize-space(.)='Logout']"))),
                () -> assertTrue(visible(LOGIN).isDisplayed()));
    }
    @Test
    @DisplayName("TC-004: Popular Make відкриває саме показану марку та її опис")
    void popularMakeOpensBrandModelsTable() {
        String brand = popularMake();
        assertTrue(driver.getCurrentUrl().contains("/make/"));
        assertTrue(shown(By.xpath("//p[string-length(normalize-space(.)) > 30]")), "Опис марки відсутній: " + brand);
    }
    @Test
    @DisplayName("TC-005: Overall Rating містить Make, Model, Rank, Votes, Engine, Comments")
    void overallRatingOpensModelsTable() {
        overall();
        assertEquals(List.of("Make", "Model", "Rank", "Votes", "Engine", "Comments"), headings());
    }
    @Test
    @DisplayName("TC-006: логотип, опис марки та колонки таблиці моделей")
    void makeDetailsHaveLogoAndColumns() {
        popularMake();
        WebElement logo = wait.until(d -> d.findElements(By.cssSelector(".card img, .card-block img, .card-body img"))
                .stream().filter(WebElement::isDisplayed).filter(e -> e.findElements(By.xpath("ancestor::table")).isEmpty())
                .filter(e -> Boolean.TRUE.equals(((JavascriptExecutor)d).executeScript("return arguments[0].complete && arguments[0].naturalWidth > 0", e)))
                .findFirst().orElse(null));
        assertAll(() -> assertTrue(logo.isDisplayed()),
                () -> assertTrue(shown(By.xpath("//p[string-length(normalize-space(.)) > 30]"))),
                () -> assertEquals(List.of("Model", "Rank", "Votes", "Comments"), headings()));
    }
    @Test
    @DisplayName("TC-022: REG-EMPTY, REG-VALID-UI, REG-MISMATCH — валідація форми без submit")
    void registrationFormValidationAndPageLoad() {
        clickable(By.cssSelector("a[href='/register']")).click();
        wait.until(ExpectedConditions.urlContains("/register"));
        WebElement first = visible(By.id("firstName"));
        first.click(); visible(By.id("lastName")).click();
        assertFalse(visible(REGISTER).isEnabled());
        String border = first.getCssValue("border-left-color");
        Matcher rgb = Pattern.compile("rgba?\\(\\s*(\\d+),\\s*(\\d+),\\s*(\\d+)").matcher(border);
        assertTrue(rgb.find(), "Не розпізнано колір: " + border);
        int r = Integer.parseInt(rgb.group(1)), g = Integer.parseInt(rgb.group(2)), b = Integer.parseInt(rgb.group(3));
        assertTrue(r > g + 25 && r > b + 25, "Ліва межа порожнього поля має бути червоною: " + border);
        fill(By.id("username"), "b3reg22_261116");
        fill(By.id("firstName"), "Test"); fill(By.id("lastName"), "QA");
        fill(By.id("password"), "B3Safe!2026"); fill(By.id("confirmPassword"), "B3Safe!2026");
        wait.until(ExpectedConditions.elementToBeClickable(REGISTER));
        assertTrue(visible(REGISTER).isEnabled());
        fill(By.id("confirmPassword"), "B3Other!2026");
        wait.until(d -> d.findElements(REGISTER).stream().anyMatch(e -> e.isDisplayed() && !e.isEnabled()));
        assertFalse(visible(REGISTER).isEnabled());
        // No submit: this tests client-side validation only.
    }
    private List<String> modelKeys() {
        return rows().stream().map(row -> {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            // Overall table contains an initial photo cell, then Make, Model and Rank.
            assertTrue(cells.size() >= 4);
            String make = cells.get(1).getText().strip(), model = cells.get(2).getText().strip();
            String rank = cells.get(3).getText().strip();
            assertFalse(make.isBlank()); assertFalse(model.isBlank()); assertTrue(rank.matches("\\d+"));
            return make + " / " + model;
        }).toList();
    }
    @Test
    @DisplayName("TC-019: усі доступні сторінки Overall Rating без повторів моделей")
    void overallRatingPaginationHasNoDuplicates() {
        overall();
        String body = visible(By.tagName("body")).getText();
        Matcher total = Pattern.compile("(?i)page\\s*(?:\\d+)?\\s*of\\s*(\\d+)").matcher(body);
        assertTrue(total.find(), "Не знайдено кількість сторінок рейтингу");
        int pages = Integer.parseInt(total.group(1));
        assertTrue(pages >= 1 && pages <= 1000, "Некоректна кількість сторінок: " + pages);
        Set<String> seen = new HashSet<>();
        List<String> current = modelKeys();
        for (int page = 1; page <= pages; page++) {
            for (String key : current) assertTrue(seen.add(key), "Повтор моделі: " + key);
            if (page < pages) {
                List<String> before = current;
                clickable(NEXT).click();
                wait.ignoring(StaleElementReferenceException.class).until(d -> {
                    List<WebElement> nextRows = d.findElements(ROWS);
                    if (nextRows.isEmpty()) return false;
                    List<String> after = new ArrayList<>();
                    for (WebElement row : nextRows) {
                        List<WebElement> cells = row.findElements(By.tagName("td"));
                        if (cells.size() < 4) return false;
                        String make = cells.get(1).getText().strip(), model = cells.get(2).getText().strip();
                        if (make.isBlank() || model.isBlank()) return false;
                        after.add(make + " / " + model);
                    }
                    return !after.equals(before);
                });
                current = modelKeys();
            }
        }
        assertFalse(seen.isEmpty());
        // Completeness against a hidden DB is outside TC-019.
    }
}
