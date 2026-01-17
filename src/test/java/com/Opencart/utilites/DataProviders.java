package com.Opencart.utilites;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

public class DataProviders {

    public Logger logger;

    @DataProvider(name = "LoginData")
    public String[][] getData() throws IOException {

        logger = LogManager.getLogger(this.getClass());

        String path = System.getProperty("user.dir") + "\\testdata\\Login_Test_Data.xlsx";
        logger.info("Excel file path created: " + path);

        ExcelUtility ex = new ExcelUtility(path);
        logger.info("ExcelUtility object created");

        // IMPORTANT: Sheet name must match Excel exactly
        String sheetName = "LoginData";

        int rowCount = ex.getRowCount(sheetName);
        logger.info("Total rows (including header): " + rowCount);

        int colCount = ex.getCellCount(sheetName, 1);
        logger.info("Total columns: " + colCount);

        // Exclude header row
        String[][] data = new String[rowCount - 1][colCount];
        logger.info("DataProvider array initialized");

        for (int i = 1; i < rowCount; i++) {        // start from row 1 (skip header)
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = ex.getCellData(sheetName, i, j);
            }
        }

        return data;
    }
}
