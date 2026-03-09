//package com.saucedemo.stepdefinitions_package;
//
//import io.cucumber.java.en.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.testng.Reporter;
//import org.testng.asserts.SoftAssert;
//
//import java.time.Duration;
//import java.util.HashMap;
//import java.util.Map;
//
//
//public class AddingItemsTOCartStepDefinition {
//    WebDriver driver;
//    @Given("I am present on Swag lab Login Page")
//    public void i_am_present_on_swag_lab_login_page() {
//       Map<String,Object> prefs=new HashMap<>();
//        prefs.put("credentials_enable_service",false);
//        prefs.put("profile_password_manager_enabled",false);
//        prefs.put("profile.password_manager_leak_detection",false);
//        ChromeOptions options=new ChromeOptions();
//        options.setExperimentalOption("prefs",prefs);
//        options.addArguments("--disable-save-password-bubble");
//        driver=new ChromeDriver(options);
//        driver.manage().window().maximize();
//        driver.get("https://www.saucedemo.com/");
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//    }
//    @When("I have done login")
//    public void i_have_done_login() {
//        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        driver.findElement(By.id("login-button")).click();
//    }
//    @When("I have added bag to Cart")
//    public void i_have_added_bag_to_cart() {
//        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
//    }
//    @Then("the bag should be present in cart")
//    public void the_bag_should_be_present_in_cart()
//    {
//       driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
//        SoftAssert softAssert =new SoftAssert();
//        softAssert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/cart.html","The cart page is not dispalyed");
//        Reporter.log("The cart page is dispalyed",true);
//        softAssert.assertTrue(driver.findElement(By.xpath("//div[@class='inventory_item_name']")).isDisplayed(),"Bag is not present in cart");
//        Reporter.log("Bag is present in cart",true);
//        softAssert.assertAll();
//    }
//    @When("I have added Tshirt to Cart")
//    public void i_have_added_tshirt_to_cart() {
//        driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
//    }
//    @Then("the Tshirt should be present in cart")
//    public void the_tshirt_should_be_present_in_cart() {
//        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
//        SoftAssert softAssert =new SoftAssert();
//        softAssert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/cart.html","The cart page is not dispalyed");
//        Reporter.log("The cart page is dispalyed",true);
//        softAssert.assertTrue(driver.findElement(By.xpath("//div[@class='inventory_item_name']")).isDisplayed(),"Tshirt is not present in cart");
//        Reporter.log("Tshirt is present in cart",true);
//        softAssert.assertAll();
//
//    }
//
//}
