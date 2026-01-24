import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class ProfPage extends BasePage{

    @FindBy(xpath = ".//button[text()='Сохранить']")
    private WebElement saveButton;

    @FindBy(xpath = ".//button[text()='Выход']")
    private WebElement exitButton;

    @FindBy(xpath = ".//p[text()='Конструктор']")
    private WebElement constructor;

    public ProfPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String saveButtonText(){
        return saveButton.getText();
    }

    @Step("Вход в личный кабинет")
    public ProfPage openPersonalAcc(String email, String pass){
        StartPage startPage = new StartPage(driver);
        AuthPage authPage = new AuthPage(driver);
        startPage.openPage();
        startPage.getPersonalAccNoAuth();
        authPage.authUser(email, pass);
        startPage.getPersonalAccAuth();
        return new ProfPage(driver);
    }

    @Step("Выход из аккаунта")
    public AuthPage exitAcc(){
        exitButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//button[text()='Войти']")));
        return new AuthPage(driver);
    }

    @Step("Переход из личного кабинета в конструктор")
    public StartPage enterConstructor() {
        constructor.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//button[text()='Оформить заказ']")));
        return new StartPage(driver);
    }

}
