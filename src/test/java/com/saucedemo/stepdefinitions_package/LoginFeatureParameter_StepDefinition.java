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
//public class LoginFeatureParameter_StepDefinition {
//    WebDriver driver;
//    @Given("The user is on {string}")
//    public void the_user_is_on(String url) {
//        driver=new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get(url);
//    }
//    @When("The user enters {string} and enters {string}")
//    public void the_user_enters_and_enters(String username, String password) {
//        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(username);
//        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
//
//    }
//    @When("clicks on login button")
//    public void clicks_on_login_button() {
//        driver.findElement(By.xpath("//input[@id='login-button']")).click();
//
//    }
//    @Then("home page is dispalyed")
//    public void home_page_is_dispalyed() {
//        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html","The login is unsuccessfull and home page is not displayed");
//        Reporter.log("The login is successfull and home page is displayed",true);
//    }
//
//}
