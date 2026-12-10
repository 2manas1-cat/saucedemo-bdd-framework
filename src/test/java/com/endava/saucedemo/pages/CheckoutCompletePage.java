package com.endava.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import com.endava.saucedemo.core.ConfigReader;
import java.time.Duration;


public class CheckoutCompletePage {
     private final WebDriver driver;
    private final WebDriverWait wait;

    public CheckoutCompletePage (WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(Long.parseLong(ConfigReader.get("explicitWaitSeconds"))));
        PageFactory.initElements(driver, this);
    }

     @FindBy(css="[data-test=\"complete-header\"]")
     private WebElement header;

    public void visiblepage(){
wait.until(
            ExpectedConditions.urlToBe(
                    ConfigReader.get("checkoutCompletePageUrl")
            ));
    }
    public void checkthankyoumessage(){
        String message = "Thank you";
         wait.until(
            ExpectedConditions.visibilityOf(header)
    );
        String headermessage = header.getText().trim();
        boolean check = false;
        if(headermessage.contains(message)){
           check =true;    
        }
        if(!check){
            Assert.fail("Expected confirmation containing '" + message
                    + "' but found: " + headermessage);
        }
    }

}
