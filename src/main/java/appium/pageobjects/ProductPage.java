package com.flipkart.pages;

import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import com.flipkart.base.BaseClass;
import org.openqa.selenium.support.PageFactory;
import java.time.Duration;

public class ProductPage extends BaseClass {

    public ProductPage() {
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add to Cart']")
    private MobileElement addToCartButton;

    public void clickAddToCart(){
        addToCartButton.click();
    }
}
