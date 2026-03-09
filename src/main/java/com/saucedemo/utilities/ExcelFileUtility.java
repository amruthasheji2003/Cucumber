package com.saucedemo.utilities;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;

public class ExcelFileUtility
{
    FileInputStream fis;
//    public ExcelFileUtility() throws Exception
//    {
//        fis=new FileInputStream("./src/test/resources/TestDataFolder/BOD_ExcelSheet.xlsx");
//
//
//    }
    public String getData( String sheetName,int rowNum,int cellNum) {
        String data="";
        try {
            //fis=new FileInputStream("./src/test/resources/TestDataFolder/BOD_ExcelSheet.xlsx");
            Workbook workbook = WorkbookFactory.create(fis);
            data = workbook.getSheet(sheetName).getRow(rowNum).getCell(cellNum).toString();
//return data
        } catch (Exception e) {
            e.printStackTrace();

        }
        //return null
        return data;
    }
    public Object[][] getDynamicData(String sheetName) throws Exception
    {
        Object[][] data;

            fis=new FileInputStream("./src/test/resources/TestDataFolder/SwagLabCredentials.xlsx");
            Workbook workbook=WorkbookFactory.create(fis);
            Sheet sheet =workbook.getSheet(sheetName);
            int firstRowNum= sheet.getFirstRowNum();
            int lastRowNum= sheet.getLastRowNum();

            int firstCellNum=sheet.getRow(0).getFirstCellNum();
            int lastCellNum=sheet.getRow(0).getLastCellNum();

            data=new Object[lastRowNum][lastCellNum];

            for(int r=firstRowNum+1;r<=lastRowNum;r++)
            {
                Row newRow=sheet.getRow(r);
                for(int c=firstCellNum;c<lastCellNum;c++)
                {
                    data[r][c]=newRow.getCell(c).toString();
                }
            }


        return data;

    }
}
