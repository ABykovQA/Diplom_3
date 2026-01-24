import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AuthPage extends BasePage{

    @FindBy(xpath = ".//input[@type='text']")
    private WebElement emailInput;

    @FindBy(xpath = ".//input[@type='password']")
    private WebElement passInput;

    @FindBy(xpath = ".//button[text()='Войти']")
    private WebElement enterButton;

    @FindBy(xpath = ".//a[@href='/register']")
    private WebElement regButton;

    @FindBy(xpath = ".//a[text()='Восстановить пароль']")
    private WebElement recoverPass;

    public AuthPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public StartPage authUser(String email, String pass){
        emailInput.sendKeys(email);
        passInput.sendKeys(pass);
        enterButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//button[text()='Оформить заказ']")));
        return new StartPage(driver);
    }

    public String enterButtonText(){
        return enterButton.getText();
    }

    public ForgotPassword getRecoverPass(){
        recoverPass.click();
        return new ForgotPassword(driver);
    }

    public RegPage registr(){
        regButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//button['Зарегистрироваться']")));
        return new RegPage(driver);
    }
}
