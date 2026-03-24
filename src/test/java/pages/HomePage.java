package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;

public class HomePage {

    private final WebDriver driver;
    // Кнопка принятия cookie
    private final By cookieButton = By.id("rcc-confirm-button");
    // Верхняя кнопка "Заказать"
    private final By topOrderButton = By.xpath(".//button[contains(@class, 'Button_Button__ra12g')]");
    // Нижняя кнопка "Заказать"
    private final By bottomOrderButton = By.xpath(".//div[contains(@class, 'Home_FinishButton')]//button");
    // Логотип Яндекса
    private final By yandexLogo = By.xpath(".//a[contains(@class,'Header_LogoYandex')]");
    // Логотип Самоката
    private final By scooterLogo = By.xpath(".//a[contains(@class,'Header_LogoScooter')]");
    // Кнопка "Статус заказа"
    private final By statusOrderButton = By.xpath(".//button[text()='Статус заказа']");
    // Поле "Введите номер заказа"
    private final By orderNumberInput = By.xpath(".//input[@placeholder='Введите номер заказа']");
    // Кнопка "Go!"
    private final By goButton = By.xpath(".//button[text()='Go!']");


    // Блок "Вопросы о важном"
    // Вопросы
    private final By question0 = By.id("accordion__heading-0");
    private final By question1 = By.id("accordion__heading-1");
    private final By question2 = By.id("accordion__heading-2");
    private final By question3 = By.id("accordion__heading-3");
    private final By question4 = By.id("accordion__heading-4");
    private final By question5 = By.id("accordion__heading-5");
    private final By question6 = By.id("accordion__heading-6");
    private final By question7 = By.id("accordion__heading-7");

    // Ответы
    private final By answer0 = By.id("accordion__panel-0");
    private final By answer1 = By.id("accordion__panel-1");
    private final By answer2 = By.id("accordion__panel-2");
    private final By answer3 = By.id("accordion__panel-3");
    private final By answer4 = By.id("accordion__panel-4");
    private final By answer5 = By.id("accordion__panel-5");
    private final By answer6 = By.id("accordion__panel-6");
    private final By answer7 = By.id("accordion__panel-7");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCookieButton() {
        driver.findElement(cookieButton).click();
    }

    public void clickTopOrderButton() {
        driver.findElement(topOrderButton).click();
    }

    public void clickBottomOrderButton() {
        WebElement button = driver.findElement(bottomOrderButton);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", button);
        button.click();
    }

    public void clickQuestionByIndex(int index) {
        driver.findElement(getQuestionLocator(index)).click();
    }

    public String getAnswerTextByIndex(int index) {
        return driver.findElement(getAnswerLocator(index)).getText();
    }

    private By getQuestionLocator(int index) {
        switch (index) {
            case 0:
                return question0;
            case 1:
                return question1;
            case 2:
                return question2;
            case 3:
                return question3;
            case 4:
                return question4;
            case 5:
                return question5;
            case 6:
                return question6;
            case 7:
                return question7;
            default:
                throw new IllegalArgumentException("Нет вопроса с индексом: " + index);
        }
    }

    private By getAnswerLocator(int index) {
        switch (index) {
            case 0:
                return answer0;
            case 1:
                return answer1;
            case 2:
                return answer2;
            case 3:
                return answer3;
            case 4:
                return answer4;
            case 5:
                return answer5;
            case 6:
                return answer6;
            case 7:
                return answer7;
            default:
                throw new IllegalArgumentException("Нет ответа с индексом: " + index);
        }
    }

    public void clickYandexLogo() {
        driver.findElement(yandexLogo).click();
    }

    public void clickScooterLogo() {
        driver.findElement(scooterLogo).click();
    }

    public void clickStatusOrderButton() {
        driver.findElement(statusOrderButton).click();
    }

    public void setOrderNumber(String orderNumber) {
        driver.findElement(orderNumberInput).sendKeys(orderNumber);
    }

    public void clickGoButton() {
        driver.findElement(goButton).click();
    }

    public void searchOrderByNumber(String orderNumber) {
        clickStatusOrderButton();
        setOrderNumber(orderNumber);
        clickGoButton();
    }

    public void switchToNewWindow() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
    }
}