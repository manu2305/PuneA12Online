package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFile {
public static String readExcel(String sheet,int row,int colom) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("D:\\Selenium\\FollowingPrinciple.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet(sheet);
	String data = sh.getRow(row).getCell(colom).toString();
	return data;
}
}
