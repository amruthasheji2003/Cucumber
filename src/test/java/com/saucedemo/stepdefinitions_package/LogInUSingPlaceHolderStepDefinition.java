//package com.saucedemo.stepdefinitions_package;
//
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//import org.testng.Reporter;
//
//import java.time.Duration;
//import java.util.List;
//import java.util.Map;
//
//public class LogInUSingPlaceHolderStepDefinition {
//WebDriver driver;
//    @Given("The user is present on swaglablogin website")
//    public void the_user_is_present_on_swaglablogin_website() {
//        driver=new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://www.saucedemo.com/");
//    }
//
//    @When("The user enters the credentials")
//    public void the_user_enters_the_credentials(io.cucumber.datatable.DataTable dataTable) {
//
//        List<Map<String,String>> dataList=dataTable.asMaps();
//
//// System.out.println(dataList.get(0).get("username"));
//// System.out.println(dataList.get(0).get("password"));
//        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(dataList.get(0).get("username"));
//        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(dataList.get(0).get("password"));
//
//
//    }
//    @When("The user perform login functionality")
//    public void the_user_perform_login_functionality() {
//        driver.findElement(By.xpath("//input[@id='login-button']")).click();
//
//    }
//    @Then("The home page should  displayed")
//    public void the_home_page_should_displayed() {
//        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html","Home page is  not dispalyed");
//        Reporter.log("User logged in succesfully and home page is displayed",true);
//    }
//}
