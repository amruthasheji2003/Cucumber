package com.saucedemo.pom_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutCompletePagePOM {
    @FindBy(xpath = "//h2[@data-test='complete-header']")
    private WebElement orderConfirmationMessage;

    @FindBy(xpath = "//div[@data-test='complete-text']")
    private WebElement orderDispatchMessage;

    @FindBy(xpath = "//button[@name='back-to-products']")
    private WebElement backButton;

    public CheckOutCompletePagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public WebElement getOrderConfirmationMessage() {
        return orderConfirmationMessage;
    }

    public WebElement getOrderDispatchMessage() {
        return orderDispatchMessage;
    }

    public WebElement getBackButton() {
        return backButton;
    }

    public String fetchOrderConfirmationMessage()
    {
        return getOrderConfirmationMessage().getText();
    }

    public String fetchOrderDispatchMessage()
    {
        return getOrderDispatchMessage().getText();
    }

    public void clickOnBackButton()
    {
        getBackButton().click();
    }
}

