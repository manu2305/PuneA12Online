package DDT;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.FileUtility.Propertiesfile;

public class PropertiesCode {
@Test
public void readProperties() throws InterruptedException, IOException {
    String url = Propertiesfile.readProperty("url");
    String user = Propertiesfile.readProperty("user");
    String password = Propertiesfile.readProperty("password");
		
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
	Thread.sleep(1000);
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys(user);
	driver.findElement(By.id("Password")).sendKeys(password);
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	driver.close();
}
}
