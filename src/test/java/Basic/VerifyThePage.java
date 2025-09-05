package Basic;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(com.crm.Listeners.Simple.class)
public class VerifyThePage {
@Test
public void test1() throws InterruptedException {
	String url="https://demowebshop.tricentis.com";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	String actual_url = driver.getCurrentUrl();
	assertEquals(url, actual_url,"iam not in dws page");
	System.out.println("iam in dws page ");
	System.out.println("TakeScreenshot");
	}
}

