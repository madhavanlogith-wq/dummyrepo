package testcase5;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.testng.annotations.Test;


public class ReadDataFromExcel {
	@Test
	public void test() throws EncryptedDocumentException, IOException {
		FileInputStream fis  = new FileInputStream("D:/addVacancy.xlsx");
		
		// work book factory
		
		Workbook workbook = WorkbookFactory.create(fis);
		
		//sheet  name = new ();
		
		Sheet sheet = workbook.getSheet("addVacancy");
		
		// Row 
		
		Row row =  sheet.getRow(1);
		
		Cell cell = row.getCell(1);
		
		String vacancyName = cell.getStringCellValue();
		
		System.out.println(vacancyName);
		
		workbook.close();
		//"D:\addVacancy.xlsx"
	}
}
