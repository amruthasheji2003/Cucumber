package com.saucedemo.runner_package;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "./src/test/resources/Features/UsingTagsWithHooks.feature",
        glue = "com.saucedemo.stepdefinitions_package",
        tags = " @AddMultipleItems"
        //tags="not @AddMultipleItems"
        //tags=" @AddMultipleItems and @Logout"

)
public class UsingTags_hooks_RunnerClass extends AbstractTestNGCucumberTests {
}
