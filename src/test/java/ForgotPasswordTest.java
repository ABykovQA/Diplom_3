import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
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
public class ForgotPasswordTest extends BrowserTest{

    private final String browser;

    public ForgotPasswordTest(String browser) {
        this.browser = browser;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"chrome"},
                {"yandex"}
        });
    }

    @Before
    public void setUp(){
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
    public void openAuthFromForPassTest() {
        StartPage startPage = new StartPage(driver);
        AuthPage authPage = new AuthPage(driver);
        ForgotPassword forgotPassword = new ForgotPassword(driver);
        startPage.openPage();
        startPage.getPersonalAccNoAuth();
        authPage.getRecoverPass();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//a[text()='Войти']")));
        forgotPassword.getEnterButton();
        String expected = "Войти";
        assertEquals("Выход не выполнен", expected, authPage.enterButtonText());
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}