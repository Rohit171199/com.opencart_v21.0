package com.Opencart.utilites;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    private FileInputStream fi;
    private FileOutputStream fo;
    private XSSFWorkbook workbook;
    private XSSFSheet sheet;
    private XSSFRow row;
    private XSSFCell cell;
    private CellStyle style;
    private String path;
    
    public Logger logger;

    public ExcelUtility(String path) {
        this.path = path;
        logger=LogManager.getLogger(this.getClass());
    }

    // ================= ROW COUNT =================
    public int getRowCount(String sheetName) throws IOException {

        File file = new File(path);
        logger.info("Object created for File class by java and path sent");
        if (!file.exists()) {
        	logger.error("File Not present or invlid file format");
            return 0;
        }

        try (FileInputStream fi = new FileInputStream(file);
                XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

               logger.info("Workbook opened");
               XSSFSheet sheet = workbook.getSheet(sheetName);
               int rowCount = (sheet == null) ? 0 : sheet.getLastRowNum() + 1;

               logger.info("Sheet '" + sheetName + "' row count: " + rowCount);
               return rowCount;

           } catch (IOException e) {
               logger.error("Failed to open workbook: " + e.getMessage());
               throw e; // propagate exception so caller knows
           }
    }

    // ================= CELL COUNT =================
    public int getCellCount(String sheetName, int rownum) throws IOException {

        File file = new File(path);
        if (!file.exists()) {
            return 0;
        }

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        if (sheet == null || sheet.getRow(rownum) == null) {
            workbook.close();
            fi.close();
            return 0;
        }

        int cellCount = sheet.getRow(rownum).getLastCellNum();

        workbook.close();
        fi.close();
        return cellCount;
    }

    // ================= GET CELL DATA =================
    public String getCellData(String sheetName, int rownum, int colum) throws IOException {

        File file = new File(path);
        if (!file.exists()) {
            return "";
        }

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        if (sheet == null || sheet.getRow(rownum) == null) {
            workbook.close();
            fi.close();
            return "";
        }

        cell = sheet.getRow(rownum).getCell(colum);
        DataFormatter formatter = new DataFormatter();

        String data = (cell == null) ? "" : formatter.formatCellValue(cell);

        workbook.close();
        fi.close();
        return data;
    }

    // ================= SET CELL DATA (FILE CHECK ONLY HERE) =================
    public void setCellData(String sheetName, int rownum, int colum, String data) throws IOException {

        File file = new File(path);

        // ✅ FILE CREATE ONLY HERE
        if (!file.exists()) {
            workbook = new XSSFWorkbook();
            fo = new FileOutputStream(path);
            workbook.write(fo);
            workbook.close();
            fo.close();
        }

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);

        if (workbook.getSheetIndex(sheetName) == -1) {
            sheet = workbook.createSheet(sheetName);
        } else {
            sheet = workbook.getSheet(sheetName);
        }

        if (sheet.getRow(rownum) == null) {
            row = sheet.createRow(rownum);
        } else {
            row = sheet.getRow(rownum);
        }

        cell = row.createCell(colum);
        cell.setCellValue(data);

        fo = new FileOutputStream(path);
        workbook.write(fo);

        workbook.close();
        fi.close();
        fo.close();
    }

    // ================= FILL RED COLOR =================
    public void fillRedColor(String sheetName, int rownum, int colum) throws IOException {

        File file = new File(path);
        if (!file.exists()) {
            return;
        }

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        if (sheet == null || sheet.getRow(rownum) == null ||
            sheet.getRow(rownum).getCell(colum) == null) {
            workbook.close();
            fi.close();
            return;
        }

        cell = sheet.getRow(rownum).getCell(colum);

        style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.RED.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);

        fo = new FileOutputStream(path);
        workbook.write(fo);

        workbook.close();
        fi.close();
        fo.close();
    }
    
    public void fillGreenColor(String sheetName, int rownum, int colum) throws IOException {

        File file = new File(path);
        if (!file.exists()) {
            return;
        }

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        if (sheet == null || sheet.getRow(rownum) == null ||
            sheet.getRow(rownum).getCell(colum) == null) {
            workbook.close();
            fi.close();
            return;
        }

        cell = sheet.getRow(rownum).getCell(colum);

        style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);

        fo = new FileOutputStream(path);
        workbook.write(fo);

        workbook.close();
        fi.close();
        fo.close();
    }

}
