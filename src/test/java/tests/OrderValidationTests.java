package tests;

import base.BaseTest;
import org.junit.Assert;
import org.junit.Test;
import pages.HomePage;
import pages.OrderPage;

public class OrderValidationTests extends BaseTest {

    @Test
    public void checkErrorsForAllRequiredFieldsOnFirstStep() {
        HomePage homePage = new HomePage(driver);
        OrderPage orderPage = new OrderPage(driver);

        homePage.clickCookieButton();
        homePage.clickTopOrderButton();

        orderPage.clickNextButton();

        Assert.assertFalse(orderPage.getFirstNameErrorText().isEmpty());
        Assert.assertFalse(orderPage.getLastNameErrorText().isEmpty());
        Assert.assertFalse(orderPage.getAddressErrorText().isEmpty());
        Assert.assertFalse(orderPage.getMetroStationErrorText().isEmpty());
        Assert.assertFalse(orderPage.getPhoneErrorText().isEmpty());
    }

    @Test
    public void checkErrorsForRequiredFieldsOnSecondStep() {
        HomePage homePage = new HomePage(driver);
        OrderPage orderPage = new OrderPage(driver);

        homePage.clickCookieButton();
        homePage.clickTopOrderButton();

        orderPage.fillFirstOrderStep(
                "Александра",
                "Иванова",
                "Москва, ул. Ленина, д. 1",
                "Черкизовская",
                "89001234567"
        );

        orderPage.clickCreateOrderButton();

        Assert.assertFalse(orderPage.getDeliveryDateErrorText().isEmpty());
        Assert.assertFalse(orderPage.getRentPeriodErrorText().isEmpty());
    }
}