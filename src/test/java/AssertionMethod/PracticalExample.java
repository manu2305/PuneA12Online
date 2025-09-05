package AssertionMethod;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PracticalExample {
@Test
public void login() throws InterruptedException {
	String expected_homepage="https://demowebshop.tricentis.com/";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	String actual_url1 = driver.getCurrentUrl();
	assertEquals(expected_homepage, actual_url1,"iam not in dws");
	System.out.println("iam in dws");
	WebElement login = driver.findElement(By.className("ico-login"));
	assertTrue(login.isEnabled(),"login is not enable");
	System.out.println("login is enabled");
	login.click();
	driver.findElement(By.id("Email")).sendKeys("admin01@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("admin01");
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	Thread.sleep(2000);
	String actual_url2 = driver.getCurrentUrl();
	assertEquals(expected_homepage, actual_url2,"login is unsuccessfull");
	System.out.println("login is successfull");
	
	
}
}
