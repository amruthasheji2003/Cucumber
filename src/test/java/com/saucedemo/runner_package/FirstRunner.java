package com.saucedemo.runner_package;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "./src/test/resources/Features/FirstFeature.feature",
        monochrome = true,
        dryRun = false,
        glue = "com.saucedemo.stepdefinitions_package"


)

public class FirstRunner extends AbstractTestNGCucumberTests {
}
