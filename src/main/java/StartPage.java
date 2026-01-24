import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StartPage extends BasePage{

    @FindBy(xpath = ".//button[text()='Войти в аккаунт']")
    private WebElement enterAccButton;

    @FindBy(xpath = ".//p[text()='Личный Кабинет']")
    private WebElement personalAccButton;

    @FindBy(xpath = ".//p[text()='Конструктор']")
    private WebElement constructor;

    @FindBy(xpath = ".//span[text()='Булки']")
    private WebElement bun;

    @FindBy(xpath = ".//span[text()='Соусы']")
    private WebElement sauce;

    @FindBy(xpath = ".//span[text()='Начинки']")
    private WebElement toppings;

    @FindBy(xpath = ".//p[text()='Краторная булка N-200i']")
    private WebElement bun200i;

    @FindBy(xpath = ".//p[text()='Соус традиционный галактический']")
    private WebElement galSouce;

    @FindBy(xpath = ".//p[text()='Сыр с астероидной плесенью']")
    private WebElement cheeseMold;

    @FindBy(xpath = ".//button[text()='Оформить заказ']")
    private WebElement orderButton;


    public StartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Override
    public StartPage openPage(){
        super.openPage();
        return this;
    }

    public String orderButtonText(){
        return orderButton.getText();
    }

    public String bunText(){
        return bun200i.getText();
    }

    public String galSouceText(){
        return galSouce.getText();
    }

    public String cheeseMoldText(){
        return cheeseMold.getText();
    }

    public String enterAccButtonText(){
        return enterAccButton.getText();
    }

    @Step("Переход на страницу авторизации по кнопке входа в акк")
    public AuthPage getAuthPage(){
        enterAccButton.click();
        return new AuthPage(driver);
    }

    @Step("Клик по кнопке личного кабинета. No Authorise - AuthPage")
    public AuthPage getPersonalAccNoAuth(){
        personalAccButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//a[@href='/register']")));
        return new AuthPage(driver);
    }

    @Step("Клик по кнопке личного кабинета. Authorise - ProfPage")
    public ProfPage getPersonalAccAuth(){
        personalAccButton.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//button[text()='Сохранить']")));
        return new ProfPage(driver);
    }

    @Step("Тыкаем по булочкам")
    public void getBuns(){
        bun.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOf(bun200i));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", bun200i);

    }

    @Step("Тыкаем по соусам")
    public void getSouce(){
        sauce.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOf(galSouce));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", galSouce);
    }

    @Step("Тыкаем по начинкам")
    public void getToppings(){
        toppings.click();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOf(cheeseMold));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", cheeseMold);
    }
}
