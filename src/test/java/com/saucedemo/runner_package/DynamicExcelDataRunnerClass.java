package com.saucedemo.runner_package;

import com.saucedemo.DataProviderPackage.DAtaProviderClass;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "./src/test/resources/Features/CustomExcelDataFetching.feature",
        glue = "com.saucedemo.stepdefinitions_package",
        monochrome = true
)

public class DynamicExcelDataRunnerClass extends AbstractTestNGCucumberTests
{
    @DataProvider(parallel = false)
    @Override
    public Object[][] scenarios()
    {

           // return DAtaProviderClass.getData();
        return super.scenarios();

    }
}
