package com.flipkart.pages;

import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;
import com.flipkart.base.BaseClass;
import java.time.Duration;

public class LoginPage extends BaseClass {

    public LoginPage() {
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    @AndroidFindBy(id = "com.flipkart.android:id/mobileNo")
    private MobileElement mobileNumberField;

    @AndroidFindBy(id = "com.flipkart.android:id/btn_mlogin")
    private MobileElement loginButton;

    public void enterMobileNumber(String mobileNumber){
        mobileNumberField.sendKeys(mobileNumber);
    }

    public void clickLogin(){
        loginButton.click();
    }
}
