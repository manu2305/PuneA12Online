package ActualTestCase;

import static org.testng.Assert.fail;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHRM1;
import com.crm.FileUtility.ExcelFile;
import com.crm.POM.Admin;
import com.crm.POM.HomePage;
import com.crm.javaUtility.DynamicName;

public class FollowingPrinciple extends OrangeHRM1 {
@Test
public void admin() throws InterruptedException, EncryptedDocumentException, IOException {
	String emp_name=ExcelFile.readExcel("Sheet1", 1, 1);
	String username = ExcelFile.readExcel("Sheet1", 1, 2);
	String password = ExcelFile.readExcel("Sheet1", 1, 3);
	String confirm_password = ExcelFile.readExcel("Sheet1", 1, 4);
	String name = DynamicName.generateName(10000,username);
  HomePage h=new HomePage(driver);
  h.admin();
  Admin a=new Admin(driver);
  a.addAdmin();
  WebElement user_role = a.userRole();
  Actions act=new Actions(driver);
	act.click(user_role).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	WebElement status=a.status();
	act.click(status).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	a.password(password);
	a.employeeName(emp_name);
	Thread.sleep(2000);
	act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	a.username(name);
	a.confirmPassword(confirm_password);
	a.save();
	try {
		driver.findElement(By.xpath("//div[text()='"+name+"']"));
		System.out.println("admin is created successfull");
	} catch (Exception e) {
		System.out.println("admin is created unsuccessfull");
		fail();
	}
	
	
}
}
