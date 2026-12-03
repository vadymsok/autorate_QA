package ua.kpi.tzyapz.autorate.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@Tag("ui")
@DisplayName("АвтоРейт (Buggy Cars Rating) — UI-тести Selenium WebDriver 4 (Sprint 3 / Sprint 4)")
class AutorateUiTest {

    private static final String BASE_URL = "https://buggy.justtestit.org/";
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--window-size=1280,900");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(BASE_URL);
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("TC-UI-01: головна сторінка відкривається та відображає ключові блоки")
    void homePageDisplaysMainSections() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a.navbar-brand")));
        String title = driver.getTitle();
        List<WebElement> cards = wait.until(d -> {
            List<WebElement> found = d.findElements(By.cssSelector(".card"));
            return found.size() >= 3 ? found : null;
        });

        assertAll("Головна сторінка АвтоРейт",
                () -> assertTrue(title.contains("Buggy")),
                () -> assertTrue(cards.size() >= 3)
        );
    }

    @Test
    @DisplayName("TC-UI-02: вхід із невалідними обліковими даними показує помилку")
    void invalidLoginShowsErrorMessage() {
        WebElement loginInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("login")));
        WebElement passwordInput = driver.findElement(By.name("password"));
        WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));

        loginInput.sendKeys("invalid_user_autorate");
        passwordInput.sendKeys("WrongPass123!");
        loginBtn.click();

        WebElement errorLabel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".label-warning"))
        );
        assertAll("Невалідний логін",
                () -> assertTrue(errorLabel.isDisplayed()),
                () -> assertFalse(errorLabel.getText().isBlank())
        );
    }

    @Test
    @DisplayName("TC-UI-03: перехід у загальний рейтинг (/overall) завантажує таблицю моделей")
    void overallRatingOpensModelsTable() {
        WebElement overallLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/overall']"))
        );
        overallLink.click();
        wait.until(ExpectedConditions.urlContains("/overall"));

        List<WebElement> rows = wait.until(d -> {
            List<WebElement> trs = d.findElements(By.cssSelector("table.cars tbody tr"));
            return trs.isEmpty() ? null : trs;
        });

        assertAll("Загальний рейтинг",
                () -> assertTrue(driver.getCurrentUrl().contains("/overall")),
                () -> assertFalse(rows.isEmpty())
        );
    }

    @Test
    @DisplayName("TC-UI-04: форма реєстрації (/register) блокує відправку при розбіжності паролів")
    void registrationPasswordMismatchValidation() {
        WebElement registerLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/register']"))
        );
        registerLink.click();
        wait.until(ExpectedConditions.urlContains("/register"));

        String suffix = UUID.randomUUID().toString().substring(0, 6);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")))
                .sendKeys("qa_lytvynenko_" + suffix);
        driver.findElement(By.id("firstName")).sendKeys("Artem");
        driver.findElement(By.id("lastName")).sendKeys("Lytvynenko");
        driver.findElement(By.id("password")).sendKeys("Pass123!");
        driver.findElement(By.id("confirmPassword")).sendKeys("Mismatch123!");

        WebElement alert = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Passwords do not match')]"))
        );
        WebElement submitBtn = driver.findElement(By.xpath("//button[text()='Register']"));

        assertAll("Валідація реєстрації",
                () -> assertTrue(alert.isDisplayed()),
                () -> assertFalse(submitBtn.isEnabled())
        );
    }

    @Test
    @DisplayName("TC-UI-05: перехід на сторінку популярної марки (/make/...) відкриває список моделей")
    void popularMakeOpensBrandModelsTable() {
        WebElement makeLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href^='/make/']"))
        );
        makeLink.click();
        wait.until(ExpectedConditions.urlContains("/make/"));

        WebElement header = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3"))
        );
        List<WebElement> rows = wait.until(d -> {
            List<WebElement> trs = d.findElements(By.cssSelector("table.cars tbody tr"));
            return trs.isEmpty() ? null : trs;
        });

        assertAll("Сторінка марки",
                () -> assertTrue(driver.getCurrentUrl().contains("/make/")),
                () -> assertFalse(header.getText().isBlank()),
                () -> assertFalse(rows.isEmpty())
        );
    }

    @Test
    @DisplayName("TC-UI-06: відкриття сторінки популярної моделі (/model/...) показує деталі та голоси")
    void popularModelOpensDetailsPage() {
        WebElement modelLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href^='/model/']"))
        );
        modelLink.click();
        wait.until(ExpectedConditions.urlContains("/model/"));

        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3"))
        );
        WebElement votesHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[contains(text(),'Votes')]"))
        );

        assertAll("Сторінка моделі",
                () -> assertTrue(driver.getCurrentUrl().contains("/model/")),
                () -> assertFalse(title.getText().isBlank()),
                () -> assertTrue(votesHeader.isDisplayed())
        );
    }
}