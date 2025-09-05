package AssertionMethod;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

public class SoftAssertMethod {
public static void main(String[] args) {
	ChromeDriver d=new ChromeDriver();
	String expected_homepage="https://demowebshop.tricentis.com";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	SoftAssert soft=new SoftAssert();
	String actual_url1 = driver.getCurrentUrl();
	System.out.println(actual_url1);
	soft.assertEquals(expected_homepage, actual_url1,"iam not in dws");
	WebElement good = driver.findElement(By.id("pollanswers-2"));
	good.click();
	soft.assertTrue(good.isSelected(),"good is not selected");
	soft.assertAll();
}
}
