//package com.saucedemo.stepdefinitions_package;
//
//import io.cucumber.java.en.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//import org.testng.Reporter;
//
//import java.time.Duration;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//public class USingTags_Hooks_StepDefinition {
//    WebDriver driver;
//    WebDriverWait wait;
//    @Given("The user is logged in to swag lab application")
//    public void the_user_is_logged_in_to_swag_lab_application() {
//        Map<String,Object> prefs=new HashMap<>();
//        prefs.put("credentials_enable_service",false);
//        prefs.put("profile_password_manager_enabled",false);
//        prefs.put("profile.password_manager_leak_detection",false);
//        ChromeOptions options=new ChromeOptions();
//        options.setExperimentalOption("prefs",prefs);
//        options.addArguments("--disable-save-password-bubble");
//        options.addArguments("--headless");
//        driver=new ChromeDriver(options);
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get("https://www.saucedemo.com/");
//        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        driver.findElement(By.id("login-button")).click();
//        wait=new WebDriverWait(driver,Duration.ofSeconds(15));
//
//
//    }
//    @When("The user adds multiple items to cart:")
//    public void the_user_adds_multiple_items_to_cart(io.cucumber.datatable.DataTable dataTable) {
//        List<WebElement> allProd=wait.until(ExpectedConditions.visibilityOfAllElements(driver.findElements(By.xpath("//div[contains(@class,'inventory_item_name ')]"))));
//        List<String> allItems=dataTable.asList(String.class);
//        for(String item: allItems)
//        {
//            Reporter.log(item,true);
//            for(WebElement element : allProd) {
//                if (element.getText().equals(item)) {
//                    element.findElement(By.xpath(".//ancestor::div[@class='inventory_item_description']/descendant::button"))
//                            .click();
//                    break;
//                }
//            }
//
//        }
//    }
//    @When("user navigates to cart page")
//    public void user_navigates_to_cart_page() {
//        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
//
//    }
//    @Then("The cart badge count should be {string}")
//    public void the_cart_badge_count_should_be(String prodCount) {
//        String actualCount=driver.findElement(By.xpath("//div[@id='shopping_cart_container']/descendant::span")).getText();
//        Assert.assertEquals(actualCount,prodCount,"VIsible count in cart is different");
//        Reporter.log("Visible count in cart is same",true);
//
//    }
//    @Then("The cart should display {int} items")
//    public void the_cart_should_display_items(Integer count) {
//        List<WebElement> allVisibleProd=driver.findElements(By.xpath("//div[@class='cart_list']/child::div[@class='cart_item']"));
//        int visibleProdCount= allVisibleProd.size();
//        Assert.assertEquals(visibleProdCount,count,"The number of items in cart is different");
//        Reporter.log("The number of items in cart is same",true);
//
//    }
//    @When("The user clicks om the menu icon")
//    public void the_user_clicks_om_the_menu_icon()
//    {
//        driver.findElement(By.xpath("//button[@id='react-burger-menu-btn']")).click();
//    }
//    @When("The user clicks on the logout link")
//    public void the_user_clicks_on_the_logout_link()
//    {
//        driver.findElement(By.xpath("//a[text()='Logout']")).click();
//
//    }
//    @Then("The user should be redirected to the login page")
//    public void the_user_should_be_redirected_to_the_login_page()
//    {
//        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/","The user is not directed to login page");
//        Reporter.log("The user i sdirected to login page",true);
//    }
//
//
//
//}
