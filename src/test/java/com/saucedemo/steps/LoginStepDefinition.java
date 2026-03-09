package com.saucedemo.steps;

import assertion_package.CustomAssertion;
import com.saucedemo.pom_package.POMFactory;
import io.cucumber.java.en.*;

public class LoginStepDefinition {

        POMFactory pom;
        CustomAssertion assertion;
        public LoginStepDefinition(POMFactory pom,CustomAssertion assertion)
        {
            this.pom=pom;
            this.assertion=assertion;
        }

    @Given("the customer accesses the application")
    public void the_customer_accesses_the_application() {
            //beacuse we r not writing here anythng as it is already mentioned in hooks

    }
    @When("the customer provides valid account information")
    public void the_customer_provides_valid_account_information()
    {
       pom.loginPage().performLogin(pom.utils.property().getData("validUser"),pom.utils.property().getData("validPassword"));
    }
    @Then("the customer gains access to the product catalog")
    public void the_customer_gains_access_to_the_product_catalog()
    {
       pom.assertion().checkExpectedUrl(pom.utils.property().getData("inventoryPageURL"));
    }

    @When("the customer provides an invalid username")
    public void the_customer_provides_an_invalid_username()
    {
      String invalidUserName = pom.utils.excel().getData("User",3,0);
      String validPassword = pom.utils.excel().getData("User",3,1);
      pom.loginPage().performLogin(invalidUserName,validPassword);
    }

    @When("the customer provides an invalid password")
    public void the_customer_provides_an_invalid_password() {

    }
    @Then("the customer is informed that access is not allowed")
    public void the_customer_is_informed_that_access_is_not_allowed()
    {
        pom.assertion().checkTextContains(pom.loginPage().getErrorMessage(),"Epic sadface");
    }

    @When("the customer attempts to access the account without providing required information")
    public void the_customer_attempts_to_access_the_account_without_providing_required_information() {

    }
    @Then("the customer is informed that information is required")
    public void the_customer_is_informed_that_information_is_required() {

    }

    @When("the locked customer attempts to access the account")
    public void the_locked_customer_attempts_to_access_the_account() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Then("the customer is informed that the account is locked")
    public void the_customer_is_informed_that_the_account_is_locked() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

}
