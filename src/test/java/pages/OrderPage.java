package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Поле "Имя"
    private final By firstNameInput = By.xpath(".//input[@placeholder='* Имя']");

    // Поле "Фамилия"
    private final By lastNameInput = By.xpath(".//input[@placeholder='* Фамилия']");

    // Поле "Адрес"
    private final By addressInput = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    // Поле "Станция метро"
    private final By metroStationInput = By.xpath(".//input[@placeholder='* Станция метро']");

    // Поле "Телефон"
    private final By phoneInput = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    // Кнопка "Далее"
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // Поле "Когда привезти самокат"
    private final By deliveryDateInput = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    // Поле "Срок аренды"
    private final By rentPeriodDropdown = By.className("Dropdown-control");

    // Чекбокс "чёрный жемчуг"
    private final By blackColorCheckbox = By.id("black");

    // Чекбокс "серая безысходность"
    private final By greyColorCheckbox = By.id("grey");

    // Поле "Комментарий для курьера"
    private final By commentInput = By.xpath(".//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать" на второй странице формы
    private final By createOrderButton = By.xpath(".//div[contains(@class,'Order_Buttons')]//button[text()='Заказать']");

    // Кнопка подтверждения "Да"
    private final By confirmOrderButton = By.xpath(".//button[text()='Да']");

    // Окно успешного оформления заказа
    private final By orderSuccessModal = By.xpath(".//div[contains(@class,'Order_Modal')]");

    // Заголовок окна успешного заказа
    private final By successHeader = By.xpath(".//div[contains(@class,'Order_ModalHeader')]");

    // Ошибка поля "Имя"
    private final By firstNameError = By.xpath(".//input[@placeholder='* Имя']/following-sibling::div");

    // Ошибка поля "Фамилия"
    private final By lastNameError = By.xpath(".//input[@placeholder='* Фамилия']/following-sibling::div");

    // Ошибка поля "Адрес"
    private final By addressError = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']/following-sibling::div");

    // Ошибка поля "Станция метро"
    private final By metroStationError = By.xpath(".//input[@placeholder='* Станция метро']/following-sibling::div");

    // Ошибка поля "Телефон"
    private final By phoneError = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']/following-sibling::div");

    // Ошибка поля "Когда привезти самокат"
    private final By deliveryDateError = By.xpath(".//input[@placeholder='* Когда привезти самокат']/following-sibling::div");

    // Ошибка поля "Срок аренды"
    private final By rentPeriodError = By.xpath(".//div[contains(@class,'Dropdown-placeholder') and text()='* Срок аренды']/ancestor::div[contains(@class,'Dropdown-root')]/following-sibling::div");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void setFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
    }

    public void setLastName(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void setAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    public void setMetroStation(String metroStation) {
        driver.findElement(metroStationInput).click();
        driver.findElement(metroStationInput).sendKeys(metroStation);

        By stationOption = By.xpath(String.format(".//div[@class='select-search__select']//button/div[text()='%s']", metroStation));
        wait.until(ExpectedConditions.elementToBeClickable(stationOption)).click();
    }

    public void setPhone(String phone) {
        driver.findElement(phoneInput).sendKeys(phone);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    public void setDeliveryDate(String date) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryDateInput)).sendKeys(date);
        driver.findElement(deliveryDateInput).sendKeys(Keys.ENTER);
    }

    public void setRentPeriod(String period) {
        driver.findElement(rentPeriodDropdown).click();
        By periodOption = By.xpath(String.format(".//div[@class='Dropdown-menu']//div[text()='%s']", period));
        wait.until(ExpectedConditions.elementToBeClickable(periodOption)).click();
    }

    public void selectBlackColor() {
        driver.findElement(blackColorCheckbox).click();
    }

    public void selectGreyColor() {
        driver.findElement(greyColorCheckbox).click();
    }

    public void setComment(String comment) {
        driver.findElement(commentInput).sendKeys(comment);
    }

    public void clickCreateOrderButton() {
        driver.findElement(createOrderButton).click();
    }

    public void clickConfirmOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton)).click();
    }

    public boolean isOrderCreated() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccessModal));
        return driver.findElement(successHeader).getText().contains("Заказ оформлен");
    }

    public void fillFirstOrderStep(String firstName, String lastName, String address, String metroStation, String phone) {
        setFirstName(firstName);
        setLastName(lastName);
        setAddress(address);
        setMetroStation(metroStation);
        setPhone(phone);
        clickNextButton();
    }

    public void fillSecondOrderStep(String date, String rentPeriod, String color, String comment) {
        setDeliveryDate(date);
        setRentPeriod(rentPeriod);

        if ("black".equalsIgnoreCase(color)) {
            selectBlackColor();
        } else if ("grey".equalsIgnoreCase(color)) {
            selectGreyColor();
        }

        setComment(comment);
    }

    public void createOrder(String firstName,
                            String lastName,
                            String address,
                            String metroStation,
                            String phone,
                            String date,
                            String rentPeriod,
                            String color,
                            String comment) {
        fillFirstOrderStep(firstName, lastName, address, metroStation, phone);
        fillSecondOrderStep(date, rentPeriod, color, comment);
        clickCreateOrderButton();
        clickConfirmOrderButton();
    }

    private String getErrorText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    public String getFirstNameErrorText() {
        return getErrorText(firstNameError);
    }

    public String getLastNameErrorText() {
        return getErrorText(lastNameError);
    }

    public String getAddressErrorText() {
        return getErrorText(addressError);
    }

    public String getMetroStationErrorText() {
        return getErrorText(metroStationError);
    }

    public String getPhoneErrorText() {
        return getErrorText(phoneError);
    }

    public String getDeliveryDateErrorText() {
        return getErrorText(deliveryDateError);
    }

    public String getRentPeriodErrorText() {
        return getErrorText(rentPeriodError);
    }
}