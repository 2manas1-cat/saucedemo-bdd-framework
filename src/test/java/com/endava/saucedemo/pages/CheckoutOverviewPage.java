package com.endava.saucedemo.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.endava.saucedemo.core.ConfigReader;

public class CheckoutOverviewPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public CheckoutOverviewPage (WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(Long.parseLong(ConfigReader.get("explicitWaitSeconds"))));
        PageFactory.initElements(driver, this);
    }

    @FindBy(css="[data-test=\"inventory-item\"]")
    private List<WebElement>products;

    @FindBy(id="finish")
    private WebElement finishbutton;

    public void visiblepage(){
         wait.until(
            ExpectedConditions.urlToBe(
                    ConfigReader.get("checkoutOverviewPageUrl")
            ));
    }
    public void checkproductdetails(String productname,String quantity){
         wait.until(ExpectedConditions.visibilityOfAllElements(products));
         boolean check = false;
         for(WebElement element:products){
            String Productname = element.findElement(By.cssSelector(".inventory_item_name")).getText().trim();
            if(Productname.equals(productname)){
                String quantityofproduct = element.findElement(By.cssSelector(("[data-test=\"item-quantity\"]"))).getText().trim();
                Assert.assertEquals(quantityofproduct, quantity,
                        "Incorrect checkout quantity for " + productname);
                check=true;
                break;
            }
         }
         if(!check){
            Assert.fail("Product was not found on the checkout overview: " + productname);
         }
    }
    public void clickfinish(){
         wait.until(
            ExpectedConditions.elementToBeClickable(finishbutton)
    ).click();
    }
    

}
