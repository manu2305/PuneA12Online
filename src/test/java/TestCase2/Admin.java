package TestCase2;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHRM1;

public class Admin  {
	@Test(groups = "integration")
	public void tc_05() {
	System.out.println("Iam tc_05");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.amazon.in/");
	driver.close();
	}
	@Test(groups = "integration")
	public void tc_06() {
	System.out.println("Iam tc_06");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.amazon.in/");
	driver.close();
	}
}
