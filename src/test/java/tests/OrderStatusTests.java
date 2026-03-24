package tests;

import base.BaseTest;
import org.junit.Assert;
import org.junit.Test;
import pages.HomePage;
import pages.OrderStatusPage;

public class OrderStatusTests extends BaseTest {

    @Test
    public void checkNotFoundMessageForWrongOrderNumber() {
        HomePage homePage = new HomePage(driver);
        OrderStatusPage orderStatusPage = new OrderStatusPage(driver);

        homePage.clickCookieButton();
        homePage.searchOrderByNumber("999999");

        Assert.assertTrue(orderStatusPage.isNotFoundMessageDisplayed());
        Assert.assertEquals(
                "Такого заказа нет. Точно верный номер?",
                orderStatusPage.getNotFoundMessageText()
        );
    }
}