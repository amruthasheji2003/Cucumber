package com.saucedemo.runner_package;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "./src/test/resources/Features/LoginFeature.feature",
        dryRun = false,
        glue = "com.saucedemo.stepdefinitions_package"

)

public class LoginFunctionalityRunnerclass extends AbstractTestNGCucumberTests {
}
