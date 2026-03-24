package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderStatusPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Текст ошибки "Такого заказа нет..."
    private final By notFoundMessage = By.xpath(".//*[contains(text(),'Такого заказа нет')]");

    public OrderStatusPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getNotFoundMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notFoundMessage)).getText();
    }

    public boolean isNotFoundMessageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notFoundMessage)).isDisplayed();
    }
}