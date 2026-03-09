package com.saucedemo.utilities;

import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class BrowserUtility
{
    private WebDriver driver;
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();
    public WebDriver getDriver()
    {
        return tlDriver.get();
    }

    public void openBrowser(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                tlDriver.set(new ChromeDriver());
                break;
            case "firefox":
                tlDriver.set(new FirefoxDriver());
                break;
            case "edge":

                System.setProperty("webdriver.edge.driver", "./msedgedriver.exe");
                tlDriver.set(new EdgeDriver());
                break;
            default:
                throw new InvalidArgumentException("invalid browser name");
        }
        getDriver().manage().window().maximize();

    }

    public void openUrl(String url)
    {
        getDriver().get(url);
    }

    public void waitForPageLoad(int num)
    {
        getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(num));
    }

    public void waitForElementToLoad(int num)
    {
        getDriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(num));
    }

    public void closeBrowser() {
        if (getDriver() != null) {
            getDriver().quit();
        }
    }

    public void dumbWait(int num) throws Exception
    {
        Thread.sleep(num*1000);
    }
    public void maximizeBrowser()
    {
        getDriver().manage().window().maximize();
    }
    public void mimimizeBrowser()
    {
        getDriver().manage().window().minimize();
    }
    public String runningUrl()
    {
        return getDriver().getCurrentUrl();

    }

}
