package tests;

import base.BaseTest;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.HomePage;
import pages.OrderPage;

@RunWith(Parameterized.class)
public class OrderTests extends BaseTest {

    private final String buttonType;
    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final String date;
    private final String rentPeriod;
    private final String color;
    private final String comment;

    public OrderTests(String buttonType,
                      String firstName,
                      String lastName,
                      String address,
                      String metroStation,
                      String phone,
                      String date,
                      String rentPeriod,
                      String color,
                      String comment) {
        this.buttonType = buttonType;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.date = date;
        this.rentPeriod = rentPeriod;
        this.color = color;
        this.comment = comment;
    }

    @Parameterized.Parameters
    public static Object[][] getOrderData() {
        return new Object[][]{
                {
                        "top",
                        "Александра",
                        "Иванова",
                        "Москва, ул. Ленина, д. 1",
                        "Черкизовская",
                        "89001234567",
                        "30.03.2026",
                        "сутки",
                        "black",
                        "Позвонить за час"
                },
                {
                        "bottom",
                        "Мария",
                        "Петрова",
                        "Москва, ул. Тверская, д. 10",
                        "Сокольники",
                        "89998887766",
                        "31.03.2026",
                        "двое суток",
                        "grey",
                        "Домофон не работает"
                }
        };
    }

    @Test
    public void checkPositiveOrderFlow() {
        HomePage homePage = new HomePage(driver);
        OrderPage orderPage = new OrderPage(driver);

        homePage.clickCookieButton();

        if ("top".equals(buttonType)) {
            homePage.clickTopOrderButton();
        } else if ("bottom".equals(buttonType)) {
            homePage.clickBottomOrderButton();
        }

        orderPage.createOrder(
                firstName,
                lastName,
                address,
                metroStation,
                phone,
                date,
                rentPeriod,
                color,
                comment
        );

        Assert.assertTrue(orderPage.isOrderCreated());
    }
}