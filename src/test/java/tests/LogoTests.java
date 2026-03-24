package tests;

import base.BaseTest;
import org.junit.Assert;
import org.junit.Test;
import pages.HomePage;

public class LogoTests extends BaseTest {

    @Test
    public void checkScooterLogoRedirectsToHomePage() {
        HomePage homePage = new HomePage(driver);

        homePage.clickCookieButton();
        homePage.clickTopOrderButton();
        homePage.clickScooterLogo();

        Assert.assertEquals("https://qa-scooter.praktikum-services.ru/", driver.getCurrentUrl());
    }

    @Test
    public void checkYandexLogoOpensYandexInNewWindow() {
        HomePage homePage = new HomePage(driver);

        homePage.clickCookieButton();
        homePage.clickYandexLogo();
        homePage.switchToNewWindow();

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                currentUrl.contains("yandex")
                        || currentUrl.contains("ya.ru")
                        || currentUrl.contains("dzen.ru")
        );
    }
}