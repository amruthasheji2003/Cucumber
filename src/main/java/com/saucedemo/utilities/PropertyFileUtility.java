package com.saucedemo.utilities;
import java.io.FileInputStream;
import java.util.Properties;
public class PropertyFileUtility
{
    FileInputStream fis ;
    Properties property;

    public PropertyFileUtility()
    {
        try
        {
            fis = new FileInputStream("./src/test/resources/ConfigDataFolder/SauceDemoConfig.properties");
            property =new Properties();
            property.load(fis);

        } catch (Exception e)
        {
            e.printStackTrace();
        }
    }
    public String getData(String key)
    {
        return property.getProperty(key);
    }
}
