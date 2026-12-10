package com.endava.saucedemo.pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.endava.saucedemo.core.ConfigReader;

public class CheckoutYourInformationPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public CheckoutYourInformationPage (WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(Long.parseLong(ConfigReader.get("explicitWaitSeconds"))));
        PageFactory.initElements(driver, this);
    }

    @FindBy(id="first-name")
    private WebElement firstname;

    @FindBy(id="last-name")
    private WebElement lastname;

    @FindBy(id="postal-code")
    private WebElement postalcode;

    @FindBy(id="continue")
    private WebElement Continue;

    public void visiblepage(){
        wait.until(
            ExpectedConditions.urlToBe(
                    ConfigReader.get("checkoutInfoPageUrl")
            ));
    }
    public void entercustdetails(String Firstname,String Lastname,String Postalcode){
         wait.until(
            ExpectedConditions.visibilityOf(firstname)
    ).sendKeys(Firstname);

    wait.until(
            ExpectedConditions.visibilityOf(lastname)
    ).sendKeys(Lastname);

    wait.until(
            ExpectedConditions.visibilityOf(postalcode)
    ).sendKeys(Postalcode);
    }

    public void clickcontinue(){
 wait.until(
            ExpectedConditions.elementToBeClickable(Continue)
    ).click();
    }

}
