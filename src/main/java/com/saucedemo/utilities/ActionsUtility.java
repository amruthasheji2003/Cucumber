package com.saucedemo.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsUtility
{
    Actions action;

    public ActionsUtility(WebDriver driver)
    {
        action = new Actions(driver);
    }

    public void clickOnElement(WebElement element)
    {
        action.click(element).perform();
    }

    public void writeInElement(WebElement element,String data)
    {
        element.clear();
        action.sendKeys(element,data).perform();
    }

    public void moveMouseOverElement(WebElement element)
    {
        action.moveToElement(element).perform();
    }

    public void scrollTillElement(WebElement element)
    {
        action.scrollToElement(element).perform();
    }
}