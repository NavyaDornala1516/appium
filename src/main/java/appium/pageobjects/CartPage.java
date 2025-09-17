package com.flipkart.pages;

import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import com.flipkart.base.BaseClass;
import org.openqa.selenium.support.PageFactory;
import java.time.Duration;

public class CartPage extends BaseClass {

    public CartPage() {
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    @AndroidFindBy(id = "com.flipkart.android:id/cart_toolbar")
    private MobileElement cartToolbar;

    public boolean isCartDisplayed(){
        return cartToolbar.isDisplayed();
    }
}
