package com.saucedemo.pom_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class InventoryPagePOM {
    WebDriver driver;
    Select select;


    @FindBy(xpath = "//select[@data-test='product-sort-container']")
    private WebElement sortingDropDown;

    @FindBy(xpath = "//div[@class='inventory_item']")
    private List<WebElement> allproductsCard;

    public InventoryPagePOM(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
        select=new Select(sortingDropDown);
    }

    public void selectProductByName(String prodName)
    {
        for(WebElement prod:allproductsCard)
        {
            String productName =prod.findElement(By.xpath(".//descendant::div[contains(@class,'inventory_item_name ')]")).getText();
            if(productName.equals(prodName))
            {
                prod.findElement(By.xpath(".//descendant::button")).click();
                break;
            }
        }
    }
    public void sortProduct_AToZ()
    {
        select.selectByVisibleText("Name (A to Z)");
    }
    public void sortProductByName_ZToA()
    {
        select.selectByVisibleText("Name (Z to A)");
    }
    public void sortProductByPrize_LowToHigh()
    {
        select.selectByVisibleText("Price (low to high)");
    }
    public void sortProductByPrize_HighToLow()
    {
        select.selectByVisibleText("Price (high to low)");
    }

    public WebElement getSortingDropDown() {
        return sortingDropDown;
    }

    public List<WebElement> getAllproductsCard() {
        return allproductsCard;
    }


}
