//package com.saucedemo.stepdefinitions_package;
//
//import io.cucumber.java.en.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Reporter;
//import org.testng.asserts.SoftAssert;
//
//import java.time.Duration;
//
//public class DynamicExcelStepDefinition {
//    WebDriver driver;
//    String username;
//    @Given("The user is currently on swag login page")
//    public void the_user_is_currently_on_swag_login_page()
//    {
//        driver=new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.saucedemo.com/");
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//    }
//    @When("The user gives {string} and {string}")
//    public void the_user_gives_and(String username, String password) {
//        this.username=username;
//        driver.findElement(By.xpath("//input[@name='user-name']")).sendKeys(username);
//        driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
//
//    }
//    @When("The user hits login button")
//    public void the_user_hits_login_button() {
//        driver.findElement(By.xpath("//input[@name='login-button']")).click();
//
//    }
//    @Then("The home page should be visible")
//    public void the_home_page_should_be_visible() {
//        SoftAssert softAssert=new SoftAssert();
//        softAssert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html","login i sunsuccessfull for the user"+username);
//        softAssert.assertAll();
//        Reporter.log("the login is succesfull-->"+username,true);
//
//    }
//
//}
