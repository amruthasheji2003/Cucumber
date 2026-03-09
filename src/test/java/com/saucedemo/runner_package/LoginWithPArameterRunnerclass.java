package com.saucedemo.runner_package;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "./src/test/resources/Features/LoginFeatureWIthParameter.feature",
        glue = "com.saucedemo.stepdefinitions_package"

)

public class LoginWithPArameterRunnerclass extends AbstractTestNGCucumberTests {
}
