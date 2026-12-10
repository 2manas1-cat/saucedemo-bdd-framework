package com.endava.saucedemo.steps;

import com.endava.saucedemo.core.TestContext;
import com.endava.saucedemo.pages.LoginPage;
import com.endava.saucedemo.pages.ProductPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;


public class ProductSteps {
    private final TestContext context;
    private ProductPage productPage;

    public ProductSteps(TestContext context) {
        this.context = context;
    }

    @Given("the customer is logged in and on the products page")
    public void customerisloggedin(){
        LoginPage loginPage = new LoginPage(context.getDriver());
        loginPage.enterloginpage();
        loginPage.enterlogindetails("standard_user", "secret_sauce");
        loginPage.checkproductpageurl();
        productPage = new ProductPage(context.getDriver());
    }

    @Then("every product card shows a name, description, price,image and has add to cart")
    public void checkproductcarddata(){
       productPage.checkProductCardData();
    }

    @When("the customer adds {string} to the cart")
    public void customerAddsProductToCart(String product) {
        productPage.addproducttocart(product);
    }

    @When("the customer opens the cart")
    public void customerOpensCart() {
        productPage.opencartpage();
    }

    @When("the customer opens details for {string} using the {string} link")
    public void customerOpensProductDetails(String product, String linkType) {
        productPage.openProductDetails(product, linkType);
    }

    @Then("the product details show the same name and price as the catalogue")
    public void productDetailsMatchCatalogue() {
        productPage.checkProductDetailsMatchCatalogue();
    }

    @Then("{string} is displayed in the cart")
    public void productIsDisplayedInCart(String product) {
        productPage.productisdisplayed(product);
    }

    @Then("the cart badge shows 2 items")
    public void cartbadgeitems(){
        productPage.cartbadgeiconcheck();
    }

    @And("the customer removes {string} from the cart")
    public void removeProductFromCart(String product){
         productPage.removeitemFromCart(product);
    }

    @Then("the cart badge is not displayed")
    public void cartBadgeDisplayCheck(){
            productPage.cartbadgedisplaycheck();
    }

    @When("the customer sorts products by price from low to high")
    public void sortproductlowtohigh(){
        productPage.sortProductlowtohigh();
    }

    @When("the customer sorts products by price from high to low")
    public void sortproducthightolow(){
        productPage.sortProducthightolow();
    }

    @Then("product prices are displayed in ascending order")
    public void checkpriceareinascendingorder(){
       productPage.checkprodascending();
    }

    @Then("product prices are displayed in descending order")
    public void checkpriceareindescendingorder(){
       productPage.checkproddescending();
    }

    @When("the customer sorts products by name from A to Z")
    public void sortproductatoz(){
        productPage.sortProductatoz();
    }

    @When("the customer sorts products by name from Z to A")
    public void sortproductztoa(){
        productPage.sortProductztoa();
    }

    @Then("product names are displayed in ascending order")
    public void checknamesareinascendingorder(){
        productPage.checkprodnameascending();
    }

    @Then("product names are displayed in descending order")
    public void checknamesareindescendingorder(){
        productPage.checkprodnamedescending();
    }
    
}
