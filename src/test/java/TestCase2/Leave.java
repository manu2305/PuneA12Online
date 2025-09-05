package TestCase2;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHRM1;

public class Leave {
	@Test(groups = "retesting")
	public void tc_07() {
	System.out.println("Iam tc_07");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.flipkart.com/");
	driver.close();
	}
	@Test(groups = "retesting")
	public void tc_08() {
	System.out.println("Iam tc_08");
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.flipkart.com/");
	driver.close();
	}
}
