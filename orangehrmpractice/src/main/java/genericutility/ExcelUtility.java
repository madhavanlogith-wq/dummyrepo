package genericutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

    Workbook workbook;

    // Open Excel
    public void openExcel(String filePath) throws EncryptedDocumentException, IOException {
        FileInputStream fis = new FileInputStream(filePath);
        workbook = WorkbookFactory.create(fis);
        fis.close();
    }

    // Read Data (Safe for all types)
    public String readDataFromExcel(String filePath, String sheetName, int rowNum, int colNum)
            throws EncryptedDocumentException, IOException {

        openExcel(filePath);

        Sheet sheet = workbook.getSheet(sheetName);
        Row row = sheet.getRow(rowNum);
        Cell cell = row.getCell(colNum);

        String data = "";

        if (cell != null) {
            switch (cell.getCellType()) {
                case STRING:
                    data = cell.getStringCellValue();
                    break;
                case NUMERIC:
                    data = String.valueOf(cell.getNumericCellValue());
                    break;
                case BOOLEAN:
                    data = String.valueOf(cell.getBooleanCellValue());
                    break;
                default:
                    data = "";
            }
        }

        workbook.close();
        return data;
    }

    // Write Data
    public void writeDataToExcel(String filePath, String sheetName, int rowNum, int colNum, String data)
            throws EncryptedDocumentException, IOException {

        openExcel(filePath);

        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            sheet = workbook.createSheet(sheetName);
        }

        Row row = sheet.getRow(rowNum);
        if (row == null) {
            row = sheet.createRow(rowNum);
        }

        Cell cell = row.getCell(colNum);
        if (cell == null) {
            cell = row.createCell(colNum);
        }

        cell.setCellValue(data);

        FileOutputStream fos = new FileOutputStream(filePath);
        workbook.write(fos);

        fos.close();
        workbook.close();
    }

    // Get Row Count
    public int getRowCount(String filePath, String sheetName)
            throws EncryptedDocumentException, IOException {

        openExcel(filePath);

        Sheet sheet = workbook.getSheet(sheetName);
        int count = (sheet != null) ? sheet.getLastRowNum() : 0;

        workbook.close();
        return count;
    }

    // Get Cell Count
    public int getCellCount(String filePath, String sheetName, int rowNum)
            throws EncryptedDocumentException, IOException {

        openExcel(filePath);

        Sheet sheet = workbook.getSheet(sheetName);
        Row row = (sheet != null) ? sheet.getRow(rowNum) : null;

        int count = (row != null) ? row.getLastCellNum() : 0;

        workbook.close();
        return count;
    }
}