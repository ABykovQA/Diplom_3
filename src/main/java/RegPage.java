import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class RegPage extends BasePage{

    @FindBy(xpath = ".//form/fieldset[1]/div/div/input")
    private WebElement nameInput;

    @FindBy(xpath = ".//form/fieldset[2]/div/div/input")
    private WebElement emailInput;

    @FindBy(xpath = ".//form/fieldset[3]/div/div/input")
    private WebElement passInput;

    @FindBy(xpath = ".//button['Зарегистрироваться']")
    private WebElement regButton;

    @FindBy(xpath = ".//p[@class='input__error text_type_main-default']")
    private WebElement incorPass;

    @FindBy(xpath = ".//a[text()='Войти']")
    private WebElement enterButton;

    public RegPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public String incorPassText(){
        return incorPass.getText();
    }

    public AuthPage getEnterButton(){
        enterButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//a[@href='/register']")));
        return new AuthPage(driver);
    }


    public AuthPage regUser(String name, String email, String pass) {
        nameInput.sendKeys(name);
        emailInput.sendKeys(email);
        passInput.sendKeys(pass);
        regButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//a[@href='/register']")));
        return new AuthPage(driver);
    }

        public RegPage regFailPassUser(String name, String email, String pass){
            nameInput.sendKeys(name);
            emailInput.sendKeys(email);
            passInput.sendKeys(pass);
            regButton.click();
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//p[@class='input__error text_type_main-default']")));
            return new RegPage(driver);
    }

    public RegPage openPage(){
        StartPage startPage = new StartPage(driver);
        AuthPage authPage = new AuthPage(driver);
        startPage.openPage();
        authPage = startPage.getPersonalAccNoAuth();
        authPage.registr();
        return new RegPage(driver);
    }


}
