package com.saucedemo.pom_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class CheckOutStepTwoPOM {
    @FindBy(xpath = "//div[@class='cart_item']")
    private List<WebElement> addedProductCard;

    @FindBy(xpath = "//div[@class='summary_info']")
    private WebElement summaryInfoBox;

     @FindBy(xpath = "//button[@name='cancel']")
    private WebElement cancelButton;

    @FindBy(xpath = "//button[@name='finish']")
    private WebElement finishButton;

    public CheckOutStepTwoPOM(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public List<WebElement> getAddedProductCard() {
        return addedProductCard;
    }

    public WebElement getSummaryInfoBox() {
        return summaryInfoBox;
    }

    public WebElement getCancelButton() {
        return cancelButton;
    }

    public WebElement getFinishButton() {
        return finishButton;
    }

    public List<String> getAddedProductName()
    {
        List<String> allItemNames=new ArrayList<>();
        for(WebElement prod:getAddedProductCard())
        {
            allItemNames.add(prod.findElement(By.xpath(".//descendant::div[@class='inventory_item_name']")).getText());
        }
        return allItemNames;
    }
    public List<String> getProductDetails()
    {
        List<String> allItemDetails=new ArrayList<>();
        for(WebElement prod:getAddedProductCard())
        {
            allItemDetails.add(prod.findElement(By.xpath(".//descendant::div[@class='inventory_item_desc']")).getText());
        }
        return allItemDetails;

    }
    public List<String> getProductPrice()
    {
        List<String> allItemPrice=new ArrayList<>();
        for(WebElement prod:getAddedProductCard())
        {
            allItemPrice.add(prod.findElement(By.xpath(".//descendant::div[@class='inventory_item_price']")).getText().replace("$",""));
        }
        return allItemPrice;
    }
    public String getPaymentInformation()
    {
         return getSummaryInfoBox().findElement(By.xpath("//div[text()='Payment Information:']/following-sibling::div[@data-test='payment-info-value']")).getText();
    }

    public String getShippingInformation()
    {
        return  getSummaryInfoBox().findElement(By.xpath("//div[text()='Shipping Information:']/following-sibling::div[@data-test='shipping-info-value']"))
                .getText();
    }

    public long getPriceInformation()
    {
        return Long.parseLong(getSummaryInfoBox().findElement(By.xpath("//div[text()='Price Total']/following-sibling::div[@data-test='total-label']"))
                .getText().replaceAll("[^0-9.]", ""));
    }

    public void clickOnCancelButton()
    {
        getCancelButton().click();
    }

    public void clickOnFinishButton()
    {
        getFinishButton().click();
    }
}