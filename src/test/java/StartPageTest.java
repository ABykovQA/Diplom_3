import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class StartPageTest extends BrowserTest {

    private final String browser;

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"chrome"},
                {"yandex"}
        });
    }

    public StartPageTest(String browser) {
        this.browser = browser;
    }


    @Before
    public void setUp() {
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            driver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("yandex")) {
            // Получаем путь к драйверу из resources
            URL resourceUrl = getClass().getResource("/drivers/yandexdriver.exe");
            if (resourceUrl == null) {
                throw new RuntimeException("Driver not found in resources/drivers/");
            }

            File driverFile = new File(resourceUrl.getFile());
            System.setProperty("webdriver.chrome.driver", driverFile.getAbsolutePath());

            ChromeOptions options = new ChromeOptions();
            String yandexPath = System.getenv("YANDEX_BROWSER_PATH");
            options.setBinary(yandexPath);
            options.addArguments("--start-maximized");
            driver = new ChromeDriver(options);
        } else {
            throw new IllegalArgumentException("Неподдерживаемый браузер: " + browser);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    @DisplayName("Проверяем наличие элемента булочек")
    @Description("Элемент изначально выбран и не кликабелен, переходим в топинги и обратно")
    public void getBunsTest() {
        StartPage startPage = new StartPage(driver);
        startPage.openPage();
        startPage.getToppings();
        startPage.getBuns();
        String expected = "Краторная булка N-200i";
        assertEquals("Названия не совпали", expected, startPage.bunText());
    }

    @Test
    @DisplayName("Проверяем наличие элемента соусов")
    @Description("Проверка элемента в изначальном методе, цель убедится что это тот самый")
    public void getSouceTest() {
        StartPage startPage = new StartPage(driver);
        startPage.openPage();
        startPage.getSouce();
        String expected = "Соус традиционный галактический";
        assertEquals("Названия не совпали", expected, startPage.galSouceText());
    }

    @Test
    @DisplayName("Проверяем наличие элемента toppings")
    @Description("Проверка элемента в изначальном методе, цель убедится что это тот самый")
    public void getToppingsTest() {
        StartPage startPage = new StartPage(driver);
        startPage.openPage();
        startPage.getToppings();
        String expected = "Сыр с астероидной плесенью";
        assertEquals("Названия не совпали", expected, startPage.cheeseMoldText());
    }

    @Test
    @DisplayName("Проверяем переход на страницу авторизации по кнопке «Войти в аккаунт»")
    public void openAuthPageTest(){
        StartPage startPage = new StartPage(driver);
        AuthPage authPage = new AuthPage(driver);
        startPage.openPage();
        startPage.getAuthPage();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//button[text()='Войти']")));
        String expected = "Войти";
        assertEquals("Выход не выполнен", expected, authPage.enterButtonText());
    }

    @Test
    @DisplayName("Проверяем переход на страницу авторизации по кнопке «Личный кабинет»")
    public void openAuthPagePersAccButtonTest(){
        StartPage startPage = new StartPage(driver);
        AuthPage authPage = new AuthPage(driver);
        startPage.openPage();
        startPage.getPersonalAccNoAuth();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//button[text()='Войти']")));
        String expected = "Войти";
        assertEquals("Выход не выполнен", expected, authPage.enterButtonText());
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}