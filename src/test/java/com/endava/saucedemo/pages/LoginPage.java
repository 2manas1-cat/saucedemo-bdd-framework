package com.endava.saucedemo.pages;


import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import com.endava.saucedemo.core.ConfigReader;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(Long.parseLong(ConfigReader.get("explicitWaitSeconds"))));
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="user-name")
    private WebElement username;

    @FindBy(id="password")
    private WebElement password;

    @FindBy(id="login-button")
    private WebElement loginbutton;

    @FindBy(css=".error-message-container.error")
    private WebElement alertBox;

    public void enterloginpage(){
        driver.get(ConfigReader.get("baseUrl"));
    }

    public void enterlogindetails(String Username,String Password){
        wait.until(
            ExpectedConditions.visibilityOf(username)
    ).clear();
    username.sendKeys(Username);
    wait.until(
            ExpectedConditions.visibilityOf(password)
    ).clear();
    password.sendKeys(Password);

    wait.until(
            ExpectedConditions.elementToBeClickable(loginbutton)
    ).click();
    }

    public boolean checkproductpageurl(){
         return wait.until(
            ExpectedConditions.urlToBe(
                    ConfigReader.get("productPageUrl")
            )
    );
    }

    public void alertmessagecheck(){
        wait.until(
        ExpectedConditions.visibilityOf(alertBox)
     );
     Assert.assertTrue(alertBox.getText().contains("Username and password do not match"),
             "Unexpected login error: " + alertBox.getText());
     wait.until(
            ExpectedConditions.urlToBe(
                    ConfigReader.get("baseUrl")
            ));
    }
    
}


