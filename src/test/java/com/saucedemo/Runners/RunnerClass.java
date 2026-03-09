package com.saucedemo.Runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "./src/test/resources/FeatureFiles/LoginFeatures.feature",
        glue = {"com.saucedemo.steps","com.saucedemo.Hookspackage"}
//        dryRun = true,
//        monochrome = true
)

public class RunnerClass extends AbstractTestNGCucumberTests {
}
