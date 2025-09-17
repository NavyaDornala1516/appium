package tests;


import appium.base.BaseClass;
import appium.pageobjects.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass {

    @Test
    public void testSkipLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.skipLogin();

        Assert.assertTrue(loginPage.isSearchBoxDisplayed(), "Search box is not displayed after skipping login.");
    }
}
