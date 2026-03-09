//package com.saucedemo.stepdefinitions_package;
//
//import io.cucumber.java.en.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//import org.testng.Reporter;
//
//import java.time.Duration;
//
//public class LoginFunctionality_stepdefinitions {
//    WebDriver driver;
//    @Given("The user is present on swaglablogin page")
//    public void the_user_is_present_on_swaglablogin_page() {
//        driver=new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://www.saucedemo.com/");
//
//    }
//    @When("The user enters valid username")
//    public void the_user_enters_valid_username() {
//        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
//
//    }
//    @When("The user enters valid password")
//    public void the_user_enters_valid_password() {
//        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
//    }
//    @When("The user clicks login button")
//    public void the_user_clicks_login_button() {
//        driver.findElement(By.xpath("//input[@id='login-button']")).click();
//
//    }
//
//
//    @Then("The home page should be displayed")
//    public void the_home_page_should_be_displayed() {
//        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html","The home page is not displayed");
//        Reporter.log("The home page is displayed",true);
//    }
//    @When("The user enters invalid username")
//    public void the_user_enters_invalid_username() {
//        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("locked_out_user");
//    }
//    @When("The user enters invalid password")
//    public void the_user_enters_invalid_password() {
//        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
//
//    }
//
//
//
//
//
//}
