//package com.saucedemo.stepdefinitions_package;
//
//import com.saucedemo.utilities.ExcelFileUtility;
//import io.cucumber.java.en.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Reporter;
//import org.testng.asserts.SoftAssert;
//
//import java.time.Duration;
//
//public class ExcelReadingStepDefinitions {
//    WebDriver driver;
//    ExcelFileUtility excel;
//    String userName,password;
//    @Given("The user is present on {string}")
//    public void the_user_is_present_on(String url) {
//        driver=new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.get(url);
//
//    }
//    @When("The user enters the data from excel {string}")
//    public void the_user_enters_the_data_from_excel(String stringNum) {
//        try{
//            int rowNum=Integer.parseInt(stringNum);
//            excel=new ExcelFileUtility();
//            userName = excel.getData("Sheet1",rowNum,0);
//            password= excel.getData("Sheet1",rowNum,1);
//
//            driver.findElement(By.id("user-name")).sendKeys(userName);
//            driver.findElement(By.id("password")).sendKeys(password);
//
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//    }
//    @When("The user clicks on the login button")
//    public void the_user_clicks_on_the_login_button() {
//driver.findElement(By.id("login-button")).click();
//    }
//    @Then("home page will be displayed")
//    public void home_page_will_be_displayed() {
//        SoftAssert softAssert=new SoftAssert();
//        softAssert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html","home page is not dispayed");
//        Reporter.log("The login is successful",true);
//
//    }
//
//
//}
