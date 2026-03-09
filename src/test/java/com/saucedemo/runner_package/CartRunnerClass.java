package com.saucedemo.runner_package;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "./src/test/resources/FeatureFiles/CartFeatures.feature",
        dryRun = true,
        monochrome = true
)

public class CartRunnerClass extends AbstractTestNGCucumberTests {
}
