package com.saucedemo.pom_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class cartPagePOM {
    @FindBy(xpath = "//div[@class='cart_item']")
    private List<WebElement> addedItemsCard;

    @FindBy(xpath = "//button[@id='continue-shopping']")
    private WebElement continueShoppingButton;

    @FindBy(xpath = "//button[@id='checkout']")
    private WebElement checkOutButton;

    public List<WebElement> getAddedItemsCard() {
        return addedItemsCard;
    }

    public WebElement getcontinueShoppingButton()
    {
        return continueShoppingButton;
    }
    public WebElement getcheckButton()
    {
        return checkOutButton;
    }



    public cartPagePOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public List<String> getAddedProductName()
    {
        List<String> allItemNames=new ArrayList<>();
        for(WebElement prod:getAddedItemsCard())
        {
           allItemNames.add(prod.findElement(By.xpath(".//descendant::div[@class='inventory_item_name']")).getText());
        }
        return allItemNames;
    }
    public List<String> getProductDetails()
    {
        List<String> allItemDetails=new ArrayList<>();
        for(WebElement prod:getAddedItemsCard())
        {
             allItemDetails.add(prod.findElement(By.xpath(".//descendant::div[@class='inventory_item_desc']")).getText());
        }
        return allItemDetails;

    }
    public List<String> getProductPrice()
    {
        List<String> allItemPrice=new ArrayList<>();
        for(WebElement prod:getAddedItemsCard())
        {
             allItemPrice.add(prod.findElement(By.xpath(".//descendant::div[@class='inventory_item_price']")).getText().replace("$",""));
        }
        return allItemPrice;
    }

    public void removeItemProductCartPage(String desiredProdName)
    {
        for(WebElement prod:getAddedItemsCard())
        {
            String itemName=prod.findElement(By.xpath(".//descendant::div[@class='inventory_item_desc']")).getText();
            if(itemName.equals(desiredProdName))
            {
                prod.findElement(By.xpath(".//descendant::button")).click();
            }
        }
    }
    public void ClickAndCOntinueShoppingButton()
    {
        getcontinueShoppingButton().click();
    }
    public void ClickAndCheckOutButton()
    {
        getcheckButton().click();
    }

}
