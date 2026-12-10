package com.endava.saucedemo.pages;

import java.time.Duration;
import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.endava.saucedemo.core.ConfigReader;

public class ProductPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final LoginPage loginpage;
    private String selectedProductName;
    private String selectedProductPrice;
    public ProductPage(WebDriver driver){
        this.driver = driver;
        this.loginpage = new LoginPage(this.driver);
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(Long.parseLong(ConfigReader.get("explicitWaitSeconds"))));
        PageFactory.initElements(driver, this);
    }


    @FindBy(css = ".inventory_item")
private List<WebElement> productCards;

@FindBy(css = ".inventory_item .inventory_item_name")
private List<WebElement> productNames;

@FindBy(css = ".inventory_item .inventory_item_desc")
private List<WebElement> descriptions;

@FindBy(css = ".inventory_item .inventory_item_price")
private List<WebElement> prices;

@FindBy(css = ".inventory_item img")
private List<WebElement> images;

@FindBy(css = ".inventory_item button[id^='add-to-cart']")
private List<WebElement> addButtons;

@FindBy(css=".shopping_cart_link")
private WebElement productpagecartbutton;

@FindBy(css =".inventory_item_name")
private WebElement cartproductName;


@FindBy(css=".shopping_cart_badge")
private WebElement shoppingcartbadge;

@FindBy(css = "select[data-test='product-sort-container']")
private WebElement productSortDropdown;


public void checkProductCardData() {
    wait.until(ExpectedConditions.visibilityOfAllElements(productCards));
    int cardCount = productCards.size();
    Assert.assertTrue(cardCount > 0, "No product cards found");
    Assert.assertEquals(productNames.size(), cardCount);
    Assert.assertEquals(descriptions.size(), cardCount);
    Assert.assertEquals(prices.size(), cardCount);
    Assert.assertEquals(images.size(), cardCount);
    Assert.assertEquals(addButtons.size(), cardCount);
}

public void openProductDetails(String product, String linkType) {
    By link;
    if (linkType.equals("name")) {
        link = By.cssSelector(".inventory_item_name");
    } else if (linkType.equals("image")) {
        link = By.cssSelector(".inventory_item_img a");
    } else {
        throw new IllegalArgumentException("Unknown product link type: " + linkType);
    }

    wait.until(ExpectedConditions.visibilityOfAllElements(productCards));
    for (WebElement card : productCards) {
        String name = card.findElement(By.cssSelector(".inventory_item_name")).getText().trim();
        if (name.equals(product)) {
            // Capture catalogue values before navigating to the details page.
            selectedProductName = name;
            selectedProductPrice = card.findElement(By.cssSelector(".inventory_item_price"))
                    .getText().trim();
            wait.until(ExpectedConditions.elementToBeClickable(card.findElement(link))).click();
            return;
        }
    }
    Assert.fail("Product was not found in the catalogue: " + product);
}

public void checkProductDetailsMatchCatalogue() {
    Assert.assertNotNull(selectedProductName, "Select a product before checking its details");
    wait.until(ExpectedConditions.urlContains("/inventory-item.html?id="));
    WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".inventory_details_name")));
    WebElement price = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector(".inventory_details_price")));
    Assert.assertEquals(name.getText().trim(), selectedProductName,
            "Product details name does not match the catalogue");
    Assert.assertEquals(price.getText().trim(), selectedProductPrice,
            "Product details price does not match the catalogue");
}
public void enterwebsite(){
        driver.get(ConfigReader.get("baseUrl"));
        loginpage.enterlogindetails("standard_user","secret_sauce");
        loginpage.checkproductpageurl();
}
public void addproducttocart(String product){
    wait.until(ExpectedConditions.visibilityOfAllElements(productCards));
    boolean found = false;
    for(WebElement element:productCards){
        String name = element.findElement(By.cssSelector(".inventory_item_name")).getText().trim();
        if(name.equals(product)){
            wait.until(ExpectedConditions.elementToBeClickable(
                    element.findElement(By.cssSelector("button[id^='add-to-cart']")))).click();
            found=true;
            break;
        }
    }
    Assert.assertTrue(found,"product not found");
}
public void opencartpage(){
    wait.until(
            ExpectedConditions.elementToBeClickable(productpagecartbutton)
    ).click();
}
public void productisdisplayed(String productname){
    wait.until(
            ExpectedConditions.visibilityOf(cartproductName)
    );
    Assert.assertTrue(driver.findElements(By.cssSelector(".cart_item .inventory_item_name"))
            .stream().anyMatch(item -> item.getText().trim().equals(productname)),
            "The product was not visible in the cart: " + productname);
}
public void cartbadgeiconcheck(){
wait.until(
            ExpectedConditions.visibilityOf(shoppingcartbadge)
    ); 
       String number = shoppingcartbadge.getText().trim();
       int num = Integer.parseInt(number);
       if(num!=2){
        Assert.fail();
       }
}

public void removeitemFromCart(String product){
    boolean found = false;
    wait.until(ExpectedConditions.visibilityOfAllElements(productCards));
    for(WebElement element:productCards){
        String name = element.findElement(By.cssSelector(".inventory_item_name")).getText().trim();
        if(name.equals(product)){
            wait.until(ExpectedConditions.elementToBeClickable(
                    element.findElement(By.cssSelector("button[id^='remove']")))).click();
            found = true;
            break;
        }
    }
    Assert.assertTrue(found, "Product to remove was not found: " + product);
}

public void cartbadgedisplaycheck(){
     wait.until(ExpectedConditions.invisibilityOf(shoppingcartbadge));
}
public void sortProductlowtohigh(){
    new Select(wait.until(ExpectedConditions.elementToBeClickable(productSortDropdown)))
            .selectByValue("lohi");
}
public void sortProducthightolow(){
    new Select(wait.until(ExpectedConditions.elementToBeClickable(productSortDropdown)))
            .selectByValue("hilo");
}
public void checkprodascending(){
    wait.until(ExpectedConditions.visibilityOfAllElements(productCards));
    List<Double>priceofproduct = new ArrayList<>();
    for(WebElement element:productCards){
        String priceofProduct = element.findElement(By.cssSelector(".inventory_item_price")).getText().trim();
        double price = Double.parseDouble(priceofProduct.substring(1,priceofProduct.length()));
        priceofproduct.add(price);
    }
    List<Double>finalproductPrice= new ArrayList<>(priceofproduct);
    Collections.sort(finalproductPrice);
    if(!priceofproduct.equals(finalproductPrice)){
       Assert.fail();
    }

}
public void sortProductatoz(){
    new Select(wait.until(ExpectedConditions.elementToBeClickable(productSortDropdown)))
            .selectByValue("az");
}
public void sortProductztoa(){
    new Select(wait.until(ExpectedConditions.elementToBeClickable(productSortDropdown)))
            .selectByValue("za");
}
public void checkprodnameascending(){
    wait.until(ExpectedConditions.visibilityOfAllElements(productCards));
    List<String>nameofproduct = new ArrayList<>();
    for(WebElement element:productCards){
        String nameofProduct = element.findElement(By.cssSelector(".inventory_item_name")).getText().trim();
        nameofproduct.add(nameofProduct);
    }
    List<String>finalproductName = new ArrayList<>(nameofproduct);
    Collections.sort(finalproductName);
    System.out.println("Actual names on page (A-Z): " + nameofproduct);
    System.out.println("Expected names (A-Z): " + finalproductName);
    if(!nameofproduct.equals(finalproductName)){
        Assert.fail("Product names are not sorted from A to Z");
    }
}
public void checkprodnamedescending(){
    wait.until(ExpectedConditions.visibilityOfAllElements(productCards));
    List<String>nameofproduct = new ArrayList<>();
    for(WebElement element:productCards){
        String nameofProduct = element.findElement(By.cssSelector(".inventory_item_name")).getText().trim();
        nameofproduct.add(nameofProduct);
    }
    List<String>finalproductName = new ArrayList<>(nameofproduct);
    Collections.sort(finalproductName);
    Collections.reverse(finalproductName);
    System.out.println("Actual names on page (Z-A): " + nameofproduct);
    System.out.println("Expected names (Z-A): " + finalproductName);
    if(!nameofproduct.equals(finalproductName)){
        Assert.fail("Product names are not sorted from Z to A");
    }
}
public void checkproddescending(){
    wait.until(ExpectedConditions.visibilityOfAllElements(productCards));
List<Double>priceofproduct = new ArrayList<>();
    for(WebElement element:productCards){
        String priceofProduct = element.findElement(By.cssSelector(".inventory_item_price")).getText().trim();
        double price = Double.parseDouble(priceofProduct.substring(1,priceofProduct.length()));
        priceofproduct.add(price);
    }
    List<Double>finalproductPrice= new ArrayList<>(priceofproduct);
    Collections.sort(finalproductPrice);
    Collections.reverse(finalproductPrice);
    System.out.println("Actual prices on page: " + priceofproduct);
    if(!priceofproduct.equals(finalproductPrice)){
       Assert.fail();
    }
}
}
