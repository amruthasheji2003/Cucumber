package com.saucedemo.Hookspackage;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import com.saucedemo.pom_package.POMFactory;

public class Hooks
{
    POMFactory pom;



    public Hooks(POMFactory pom)
    {
        this.pom = pom;
    }


    @Before
    public void openDesiredBrowser()
    {
        pom.utils.browser().openBrowser(pom.utils.property().getData("browser"));
        pom.utils.browser().maximizeBrowser();
        pom.utils.browser().openUrl(pom.utils.property().getData("url"));
        pom.utils.browser().waitForElementToLoad(5);
    }

    @After
    public void quiteBrowser()
    {
        pom.utils.browser().closeBrowser();
    }
}
