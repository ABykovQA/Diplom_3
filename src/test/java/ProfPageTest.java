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
public class ProfPageTest extends BrowserTest{

    private final String browser;
    User user;
    UserApi userApi;
    String name;
    String pass;
    String email;
    private String token;

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"chrome"},
                {"yandex"}
        });
    }

    public ProfPageTest(String browser) {
        this.browser = browser;
    }

    @Before
    public void setUp() {
        name = "uimishanya";
        email = "uimishanya@yandex.ru";
        pass = "password";
        user = new User("uimishanya@yandex.ru", "password","uimishanya");
        userApi = new UserApi();
        userApi.createUser(user);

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
    @DisplayName("Переход в личный кабинет авторизованным пользователем")
    @Description("Авторизуемся и кликаем по кнопке личного кабинета")
    public void openPersonalAccTest(){
        ProfPage profPage = new ProfPage(driver);
        profPage.openPersonalAcc(email, pass);
        String expected = "Сохранить";
        assertEquals("Вход не выполнен", expected, profPage.saveButtonText());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    public void enterConstructorTest() {
        StartPage startPage = new StartPage(driver);
        ProfPage profPage = new ProfPage(driver);
        profPage.openPersonalAcc(email, pass);
        profPage.enterConstructor();
        String expected = "Оформить заказ";
        assertEquals("Всё сломалоось", expected, startPage.orderButtonText());
    }

    @Test
    @DisplayName("Выход из аккаунта")
    public void exitAccTest(){
        AuthPage authPage = new AuthPage(driver);
        ProfPage profPage = new ProfPage(driver);
        profPage.openPersonalAcc(email, pass);
        profPage.exitAcc();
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