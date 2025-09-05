package DDT;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataproviderDwslogin {
	@DataProvider
	public Object[][] sender() throws EncryptedDocumentException, IOException{
		FileInputStream fis=new FileInputStream("D:\\Selenium\\DPAndDDT.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int row = sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println(row);
		System.out.println(colom);
		Object[][]obj=new Object[row][colom];
		for (int i = 0; i < obj.length; i++) {
			for (int j = 0; j < obj.length; j++) {
				obj[i][j]=sh.getRow(i).getCell(j).toString();
			}
		}
		
		return obj;
	}
		
@Test(dataProvider = "sender")
public void login(String user,String password,String credential) throws InterruptedException {
	String homepage="https://demowebshop.tricentis.com/";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys(user);
	driver.findElement(By.id("Password")).sendKeys(password);
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	String actual_url = driver.getCurrentUrl();
	if(credential.equals("correct")) {
	assertEquals(homepage, actual_url,"login is unsuccessfull and bug is found");
	Reporter.log("login is successfull..",true);
	}
	else {
		assertNotEquals(homepage,actual_url,"login is successfull and bug is found");
		Reporter.log("login is unsuccessfull...",true);
	}
	driver.close();
}
}
