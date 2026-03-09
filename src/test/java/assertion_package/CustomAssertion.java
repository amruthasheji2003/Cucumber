package assertion_package;

import com.saucedemo.pom_package.POMFactory;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;

import java.util.List;

public class CustomAssertion
{
    POMFactory pom;
    public CustomAssertion(POMFactory pom)
    {
       this.pom=pom;
    }
    public void checkExpectedUrl(String expectedUrl)
    {
        Assert.assertEquals(pom.utils.browser().runningUrl(),expectedUrl,"The Actual URL and The expected URL are different");
        Reporter.log("The actual url and expected url are same",true);
    }
    public void checkElementVisibility(WebElement element)
    {
        Assert.assertTrue(element.isDisplayed(),"The element is not displayed");
        Reporter.log("The Element is displayed",true);
    }
    public void checkUrlContains(String partialUrl)
    {
        Assert.assertTrue(pom.utils.browser().runningUrl().contains(partialUrl),"The partial URL ~ "+partialUrl+" is not matching");
        Reporter.log("The partial URL ~ "+partialUrl+" is  matching",true);

    }

    public void checkElementText(WebElement element, String expectedText)
    {
        Assert.assertEquals(element.getText(),expectedText,"The expected Text ~~ "+expectedText+" is not present in the element");
        Reporter.log("The expected Text ~~ "+expectedText+" is present in the element",true);
    }

    public void checkElementTextContains(WebElement element, String partialText)
    {
        Assert.assertTrue(element.getText().contains(partialText),"The expected partial text ~~ "+partialText+" is not present in the element");
        Reporter.log("The expected partial text ~~ "+partialText+" is present in the element",true);
    }

    public void checkListSize(List<WebElement> elements, int expectedSize)
    {
        Assert.assertEquals(elements.size(),expectedSize,"Expected List size ~~ "+expectedSize+" but actual size is ~~ "+elements.size());
        Reporter.log("The size of the List is as expected ~~ "+expectedSize,true);
    }

    public void checkListContainsText(List<String> actualList, String expectedText)
    {
        Assert.assertTrue(actualList.contains(expectedText),"The Expected Text is not present in the List");
        Reporter.log("The Expected Text is present in the List",true);
    }

    public void checkElementNotVisible(WebElement element)
    {
        Assert.assertFalse(element.isDisplayed(),"The element is visible");
        Reporter.log("The element is not visible",true);
    }
    public void checkTextContains(String actualText,String partialText)
    {
      Assert.assertTrue(actualText.contains(partialText),"The partialtext ~~"+partialText+" is not present in the text");
      Reporter.log("The partialtext ~~"+partialText+" is  present in the text",true);
    }

}
