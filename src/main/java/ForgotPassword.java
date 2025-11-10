import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgotPassword extends BasePage{
    public ForgotPassword(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = ".//a[text()='Войти']")
    private WebElement enterButton;

    @Step("Переход на страницу авторизации по кнопке вход")
    public AuthPage getEnterButton(){
        enterButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//button[text()='Войти']")));
        return new AuthPage(driver);
    }
}
