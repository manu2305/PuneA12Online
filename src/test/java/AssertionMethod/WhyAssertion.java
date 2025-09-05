package AssertionMethod;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WhyAssertion {
public static void main(String[] args) {
	String expected_url="https://demowebshop.tricentis.com/";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	String actual_url = driver.getCurrentUrl();
	if(expected_url.equals(actual_url)) {
		System.out.println("iam in dws");
		driver.findElement(By.id("small-searchterms")).sendKeys("jwellery");
	}
	else {
		System.out.println("iam not in dws ");
		driver.close();
	}
	System.out.println("successfull done ");
	driver.close();
	
}
}
