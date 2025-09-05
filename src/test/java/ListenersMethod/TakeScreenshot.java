package ListenersMethod;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHRM1;
@Listeners(com.crm.Listeners.ScreenshotForFailedTestCase.class)
public class TakeScreenshot extends OrangeHRM1 {
@Test
public void assignLeave() {
	WebElement assign = driver.findElement(By.xpath("//button[@title='Assign Leave']"));
	assertFalse(assign.isEnabled(),"assign leave is enabled defect is found");
	System.out.println("assign leave is disbaled defect is not found");
}
}
