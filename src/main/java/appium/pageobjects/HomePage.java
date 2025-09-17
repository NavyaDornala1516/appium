package com.flipkart.pages;

import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import com.flipkart.base.BaseClass;
import org.openqa.selenium.support.PageFactory;
import java.time.Duration;

public class HomePage extends BaseClass {

    public HomePage() {
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    @AndroidFindBy(id = "com.flipkart.android:id/search_widget_textbox")
    private MobileElement searchBox;

    public void enterSearch(String item){
        searchBox.click();
        searchBox.sendKeys(item);
    }
}
