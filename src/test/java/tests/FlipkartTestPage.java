package com.flipkart.tests;

import com.flipkart.base.BaseClass;
import com.flipkart.pages.LoginPage;
import com.flipkart.pages.HomePage;
import com.flipkart.pages.ProductPage;
import com.flipkart.pages.CartPage;

public class FlipkartTest extends BaseClass {

    public static void main(String[] args) throws Exception {
        BaseClass base = new BaseClass();
        base.setUp();

        // Login
        LoginPage login = new LoginPage();
        login.enterMobileNumber("1234567890");
        login.clickLogin();

        // Search Item
        HomePage home = new HomePage();
        home.enterSearch("iPhone");

        // Add to Cart
        ProductPage product = new ProductPage();
        product.clickAddToCart();

        // Verify Cart
        CartPage cart = new CartPage();
        System.out.println("Cart Displayed: " + cart.isCartDisplayed());

        base.tearDown();
    }
}
