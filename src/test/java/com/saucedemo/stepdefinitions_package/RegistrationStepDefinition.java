//package com.saucedemo.stepdefinitions_package;
//
//import io.cucumber.java.en.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import java.time.Duration;
//import java.util.List;
//import java.util.Map;
//
//public class RegistrationStepDefinition {
//    WebDriver driver;
//    @Given("the user is present on {string}")
//    public void the_user_is_present_on(String url) {
//        driver=new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get(url);
//        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//
//    }
//    @When("the user enters following data")
//    public void the_user_enters_following_data(io.cucumber.datatable.DataTable dataTable) {
//        try {
//            Map<String, String> allData = dataTable.asMap(String.class, String.class);
//            driver.findElement(By.id("firstName")).sendKeys(allData.get("fName"));
//            driver.findElement(By.id("lastName")).sendKeys(allData.get("lName"));
//            driver.findElement(By.id("userEmail")).sendKeys(allData.get("email"));
//            List<WebElement> allGenders = driver.findElements(By.xpath("//input[@name='gender']/following-sibling::label"));
//            for (WebElement element : allGenders) {
//                if (element.getText().equalsIgnoreCase(allData.get("gender"))) {
//                    element.click();
//                    break;
//                }
//            }
//            driver.findElement(By.id("userNumber")).sendKeys(allData.get("mobile"));
//            driver.findElement(By.id("dateOfBirthInput")).clear();
//
//            driver.findElement(By.id("dateOfBirthInput")).sendKeys(allData.get("dob"));
//            driver.findElement(By.id("subjectsInput")).sendKeys(allData.get("sub"));
//            List<WebElement> allhobbies = driver.findElements(By.xpath("//input[@class='custom-control-input'  and @type='checkbox']/following-sibling::label"));
//            for (WebElement element : allhobbies) {
//                if (element.getText().equalsIgnoreCase(allData.get("hobby"))) {
//                    element.click();
//                    break;
//                }
//            }
//
//
//            } catch(Exception e){
//                e.printStackTrace();
//            }
//
//
//
//    }
//    @Then("the Registration should be successfull")
//    public void the_registration_should_be_successfull() {
//        driver.findElement(By.xpath("//button[@id='submit']")).click();
//    }
//}
