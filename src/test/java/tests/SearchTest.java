package tests;

import appium.base.BaseClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import appium.pageobjects.HomePage;
import appium.pageobjects.ProductPage;

import java.io.IOException;

public class SearchTest extends BaseClass {
    HomePage homePage;
    ProductPage searchPage;

    @BeforeClass
    public void setUp() throws IOException {
        initializeDriver();
        homePage = new HomePage(driver);
        searchPage = new ProductPage(driver);
    }

    @Test
    public void testSearch() {
        homePage.searchProduct("iPhone");
        String productTitle = searchPage.getFirstProductTitle();
        System.out.println("First product found: " + productTitle);
    }

    @AfterClass
    public void close() {
        tearDown();
    }
}
