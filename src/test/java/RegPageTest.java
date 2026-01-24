import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


import java.io.File;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class RegPageTest extends BrowserTest{

    private final String browser;

    String name;

    String email;

    String pass;

    String fakePass;

    User user;

    private String token;


    public RegPageTest(String browser) {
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
        name = "uimishanya";
        email = "uimishanya@yandex.ru";
        pass = "password";
        fakePass = "pass";
        user = new User("uimishanya@yandex.ru", "password","uimishanya");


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
    @DisplayName("Регистрация тестового пользователя")
    @Description("Переходим на страницу регистрации и вводим нормальные данные")
    public void regNormUserTest(){
        AuthPage authPage = new AuthPage(driver);
        RegPage regPage = new RegPage(driver);
        regPage.openPage();
        regPage.regUser(name, email, pass);
        String expected = "Войти";
        assertEquals("Регистрация не удалась", expected, authPage.enterButtonText());
    }

    @Test
    @DisplayName("Регистрация тестового пользователя c невалидным паролем")
    @Description("Переходим на страницу регистрации и вводим данные с коротким паролем")
    public void regFailPassUserTest(){
        RegPage regPage = new RegPage(driver);
        regPage.openPage();
        regPage.regFailPassUser(name, email, fakePass);
        String expected = "Некорректный пароль";
        assertEquals("Регистрация с некорректным паролем!", expected, regPage.incorPassText());
    }

    @Test
    @DisplayName("Проверяем переход на страницу авторизации по кнопке «Личный кабинет»")
    public void openAuthFromRegPageTest() {
        AuthPage authPage = new AuthPage(driver);
        RegPage regPage = new RegPage(driver);
        regPage.openPage();
        regPage.getEnterButton();
        String expected = "Войти";
        assertEquals("Выход не выполнен", expected, authPage.enterButtonText());
    }

    @After
    public void tearDown() {
        driver.quit();

        UserApi userApi = new UserApi();
        Response response = userApi.authUser(user);
        if(200 == response.then().extract().statusCode()) {
        token = response.jsonPath().getString("accessToken");
        userApi.deleteUser(token);
        }
    }
}