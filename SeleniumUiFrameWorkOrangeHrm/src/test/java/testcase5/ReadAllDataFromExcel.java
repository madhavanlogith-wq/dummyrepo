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

public class ReadAllDataFromExcel {
	
	@Test
	public void read() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("D:/addVacancy.xlsx");
		Workbook workbook = WorkbookFactory.create(fis);
		Sheet sheet = workbook.getSheet("addVacancy");
		// sheet.getLastRowNum(); ---> It takes the last row no of the String
		int rowCount = sheet.getPhysicalNumberOfRows();
		for(int i=0;i<rowCount;i++) {
			Row row = sheet.getRow(i);
			if(row!=null) {
				int colcount = row.getPhysicalNumberOfCells();
			for(int j=0;j<colcount;j++) {
				Cell cell = row.getCell(j);
				
				
				if(cell!=null) {
					System.out.print(cell+ "|");
				}
				else {
					System.out.print("NOT FOUND");
				}
			}
		}
			System.out.println();
	}
		workbook.close();
}

}