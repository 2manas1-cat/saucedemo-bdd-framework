package com.endava.saucedemo.steps;

import com.endava.saucedemo.core.TestContext;
import com.endava.saucedemo.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private final TestContext context;
    private LoginPage loginPage;

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("the customer is on the SauceDemo login page")
    public void customerIsOnTheLoginPage() {
        loginPage = new LoginPage(context.getDriver());
        loginPage.enterloginpage();
    }

    @When("the customer signs in with {string} and {string}")
    public void customerSignsInWithValidCredentials(String Username,String Password) {
        loginPage.enterlogindetails(Username,Password);
    }

    @Then("the customer is redirected to the product page")
    public void productCatalogueShouldBeDisplayed() { 
        loginPage.checkproductpageurl();
    }

    @Then("alert message is displayed on the login page and user is not redirected to product page")
    public void alertMessageShouldBeDisplayed(){
       loginPage.alertmessagecheck();
    }
}
