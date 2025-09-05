package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ExcelCode {
	@Test
public void readExcel() throws EncryptedDocumentException, IOException {
		//create connection to the excel file
	FileInputStream fis=new FileInputStream("D:\\Selenium\\DWSLogin.xlsx");
	//enter into the particular Excel file 
	Workbook wb = WorkbookFactory.create(fis);
	//enter into the particular sheet
	Sheet sh = wb.getSheet("Login");
	int row = sh.getPhysicalNumberOfRows();
	int colom = sh.getRow(0).getPhysicalNumberOfCells();
	//enter into the particular cell
	System.out.println("row size :"+row);
	System.out.println("colom size :"+colom);
	for (int i = 0; i <row; i++) {
		for (int j = 0; j <colom; j++) {
			String data = sh.getRow(i).getCell(j).toString();
			System.out.println(data);
		}
	}
	
}
}
