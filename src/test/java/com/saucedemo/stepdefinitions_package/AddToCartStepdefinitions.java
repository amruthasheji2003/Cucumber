//package com.saucedemo.stepdefinitions_package;
//
//
//import io.cucumber.java.en.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
//
//import java.time.Duration;
//
//
//public class AddToCartStepdefinitions {
//WebDriver driver;
//
//    @Given("The user is in {string}")
//    public void the_user_is_in(String url) {
//        driver=new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get(url);
//    }
//    @When("The user enter {string}")
//    public void the_user_enter(String username) {
//        driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys(username);
//
//
//    }
//    @When("user enter {string}")
//    public void user_enter(String password) {
//        driver.findElement(By.xpath("//input[@id='password']")).sendKeys(password);
//    }
//    @When("click on login button")
//    public void click_on_login_button() {
//        driver.findElement(By.xpath("//input[@id='login-button']")).click();
//
//    }
//    @When("add {string} and {string} to cart")
//    public void add_and_to_cart(String prod1, String prod2) {
//        driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-backpack']")).click();
//        driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-bike-light']")).click();
//
//    }
//    @When("click on cart icon")
//    public void click_on_cart_icon() {
//        driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']")).click();
//    }
//    @Then("Items should be added to cart")
//    public void items_should_be_added_to_cart() {
//        String count=driver.findElement(By.xpath("//span[@class='shopping_cart_badge']")).getText();
//        if(count.equals("2"))
//        {
//            System.out.println("Product succeefully added to cart");
//        }
//        else {
//            System.out.println("Product not addded to cart");
//        }
//    }
//
//}
