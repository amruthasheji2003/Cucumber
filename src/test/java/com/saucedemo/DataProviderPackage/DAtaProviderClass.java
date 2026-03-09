package com.saucedemo.DataProviderPackage;

import com.saucedemo.utilities.ExcelFileUtility;
import org.testng.annotations.DataProvider;

public class DAtaProviderClass {

    @DataProvider
    public static Object[][] getData()
    {
        try {
            ExcelFileUtility excel = new ExcelFileUtility();
            return excel.getDynamicData("Sheet1");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
