package com.saucedemo.pom_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePom
{
    @FindBy(xpath = "//input[@id='user-name']")
    private WebElement usernameField;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//input[@id='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//h3[@data-test='error']")
    private WebElement errormessageBox;

    public LoginPagePom(WebDriver driver)
    {

        PageFactory.initElements(driver,this);
    }

    public WebElement getUsernameField() {
        return usernameField;
    }

    public WebElement getPasswordField() {
        return passwordField;
    }

    public WebElement getLoginButton() {
        return loginButton;
    }

    public WebElement getErrormessageBox() {
        return errormessageBox;
    }

    //srp-single responsibility principle:1 class need only 1 work
public void performLogin(String username,String password)
{
    usernameField.sendKeys(username);
    passwordField.sendKeys(password);
    loginButton.click();
}
public String getErrorMessage()
{
    return getErrormessageBox().getText();
}

}
