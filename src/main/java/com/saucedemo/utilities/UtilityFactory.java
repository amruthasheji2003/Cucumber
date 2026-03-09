
package com.saucedemo.utilities;

import com.saucedemo.utilities.ActionsUtility;
import com.saucedemo.utilities.BrowserUtility;
import com.saucedemo.utilities.ExcelFileUtility;
import com.saucedemo.utilities.PropertyFileUtility;

public class UtilityFactory
{
    public UtilityFactory()
    {

    }

    public BrowserUtility browser()
    {
        return new BrowserUtility();
    }

    public ActionsUtility action()
    {
        return new ActionsUtility(browser().getDriver());
    }

    public PropertyFileUtility property()
    {
        return new PropertyFileUtility();
    }

    public ExcelFileUtility excel()
    {
        return new ExcelFileUtility();
    }
}
 