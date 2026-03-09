package com.saucedemo.runner_package;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "./src/test/resources/Features/UsingHooks.feature",
        glue = {"com.saucedemo.stepdefinitions_package","com.saucedemo.Hookspackage"}
)

public class USingHooksRunnerClass extends AbstractTestNGCucumberTests {
}
