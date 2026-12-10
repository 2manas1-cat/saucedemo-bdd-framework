package com.endava.saucedemo.pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.endava.saucedemo.core.ConfigReader;

public class YourCartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public YourCartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(Long.parseLong(ConfigReader.get("explicitWaitSeconds"))));
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="checkout")
    private WebElement checkout;
    
    public void clickcheckout(){
         wait.until(
            ExpectedConditions.elementToBeClickable(checkout)
    ).click();
    }

}
