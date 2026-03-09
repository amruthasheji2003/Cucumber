package com.saucedemo.runner_package;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "./src/test/resources/Features/AddingItemToCart.feature",
        glue = "com.saucedemo.stepdefinitions_package",
        plugin = {"pretty",
                "html:TestOutput/Cucumber_Report.html",
                "json:TestOutput/Json_Report.json"
        }
)
public class MultipleScenarioRunnerClass extends AbstractTestNGCucumberTests {
}
