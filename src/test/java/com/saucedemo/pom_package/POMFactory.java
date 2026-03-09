package com.saucedemo.pom_package;

import assertion_package.CustomAssertion;
import com.saucedemo.pom_package.*;
import com.saucedemo.utilities.UtilityFactory;
import org.openqa.selenium.WebDriver;

public class POMFactory
{
    public UtilityFactory utils;

    public POMFactory(UtilityFactory utils)
    {
        this.utils = utils;
    }

    public LoginPagePom loginPage()
    {
        return new LoginPagePom(utils.browser().getDriver());
    }

    public InventoryPagePOM inventoryPage()
    {
        return new InventoryPagePOM(utils.browser().getDriver());
    }

    public cartPagePOM cartPage()
    {
        return new cartPagePOM(utils.browser().getDriver());
    }

    public CheckOutStepOnePagePOM checkoutStepOnePage()
    {
        return new CheckOutStepOnePagePOM(utils.browser().getDriver());
    }

    public CheckOutStepTwoPOM checkoutStepTwoPage()
    {
        return new CheckOutStepTwoPOM(utils.browser().getDriver());
    }

    public CheckOutCompletePagePOM checkoutCompletePage()
    {
        return new CheckOutCompletePagePOM(utils.browser().getDriver());
    }

    public NavBarPOM navBar()
    {
        return new NavBarPOM(utils.browser().getDriver());
    }
    public CustomAssertion assertion()
    {
        return new CustomAssertion(this);
    }
}
