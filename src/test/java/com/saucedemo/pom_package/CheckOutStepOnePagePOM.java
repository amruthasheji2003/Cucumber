package com.saucedemo.pom_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutStepOnePagePOM {

    @FindBy(xpath = "//input[@name='firstName']")
    private WebElement firstNameField;


    @FindBy(xpath = "//input[@name='lastName']")
    private WebElement lastNameField;

    @FindBy(xpath = "//input[@name='postalCode']")
    private WebElement postalCodeeField;

    @FindBy(xpath = "//button[@name='cancel']")
    private WebElement cancelButton;

    @FindBy(xpath = "//input[@name='continue']")
    private WebElement continueButton;

    public CheckOutStepOnePagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public WebElement getFirstNameField() {
        return firstNameField;
    }

    public WebElement getLastNameField() {
        return lastNameField;
    }

    public WebElement getPostalCodeeField() {
        return postalCodeeField;
    }

    public WebElement getCancelButton() {
        return cancelButton;
    }

    public WebElement getContinueButton() {
        return continueButton;
    }

    public void writeFirstName(String firstName)
    {
        getFirstNameField().clear();
        getFirstNameField().sendKeys(firstName);
    }
    public void writeLastName(String lastName)
    {
        getLastNameField().clear();
        getLastNameField().sendKeys(lastName);
    }
    public void writePostalCode(String zipcode)
    {
        getPostalCodeeField().clear();
        getPostalCodeeField().sendKeys(zipcode);
    }
    public void cancelButton()
    {
        getCancelButton().click();
    }
    public void continueButton()
    {
        getContinueButton().click();
    }
}


