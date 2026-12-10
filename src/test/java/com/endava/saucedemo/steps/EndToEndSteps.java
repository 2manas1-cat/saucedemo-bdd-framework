package com.endava.saucedemo.steps;

import com.endava.saucedemo.core.TestContext;
import com.endava.saucedemo.pages.CheckoutCompletePage;
import com.endava.saucedemo.pages.CheckoutOverviewPage;
import com.endava.saucedemo.pages.CheckoutYourInformationPage;
import com.endava.saucedemo.pages.YourCartPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EndToEndSteps {
     private final TestContext context;
     public YourCartPage yourcartpage;
     public CheckoutYourInformationPage checkoutinfopage;
     public CheckoutOverviewPage checkoutoverviewpage;
     public CheckoutCompletePage checkoutcompletepage;

    public EndToEndSteps(TestContext context) {
        this.context = context;
    }

    @When("the customer proceeds to checkout")
    public void customerclicksoncheckout(){
       yourcartpage = new YourCartPage(context.getDriver());
       yourcartpage.clickcheckout();
    }

    @Then("the checkout information page is displayed")
    public void checkoutinformationpageisdisplayed(){
        checkoutinfopage = new CheckoutYourInformationPage(context.getDriver());
        checkoutinfopage.visiblepage();
    }

    @When("the customer enters {string}, {string} and {string}")
    public void entercustomerdetails(String firstname,String lastname,String postalcode){
        checkoutinfopage.entercustdetails(firstname,lastname,postalcode);
    }

    @And("the customer continues to the order overview")
    public void customercontinuestoorderoverview(){
        checkoutinfopage.clickcontinue();
    }

    @Then("the order overview page is displayed")
    public void orderoverviewpagedisplayed(){
        checkoutoverviewpage = new CheckoutOverviewPage(context.getDriver());
        checkoutoverviewpage.visiblepage();
    }

    @And("the selected product has the correct {string} and {string}")
    public void checkproductdetails(String productname,String quantityofproduct){
        checkoutoverviewpage.checkproductdetails(productname,quantityofproduct);
    }

    @When("the customer finishes the order")
    public void customerfinishestheorder(){
        checkoutoverviewpage.clickfinish();
    }

    @Then("the checkout complete page is displayed")
    public void checkoutcompletepageisdisplayed(){
        checkoutcompletepage = new CheckoutCompletePage(context.getDriver());
        checkoutcompletepage.visiblepage();
    }

    @And("an order confirmation message is displayed")
    public void orderconfirmationmessageisdisplayed(){
        checkoutcompletepage.checkthankyoumessage();
    }
}
