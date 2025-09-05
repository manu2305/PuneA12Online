package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.Propertiesfile;
import com.crm.POM.HomePage;
import com.crm.POM.Login;

public class OrangeHRM1 {
	public static WebDriver driver=null;
	@BeforeClass
public void precondition() throws IOException {
		String browser=Propertiesfile.readProperty("browser");
		String url=Propertiesfile.readProperty("url");
	if(browser.equals("chrome")) {
	driver=new ChromeDriver();
	}
	else if (browser.equals("edge")) {
		driver=new EdgeDriver();
	}
	else if(browser.equals("browser")) {
		driver=new FirefoxDriver();
	}
	else {
		driver=new ChromeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
}
	@BeforeMethod
public void login() throws InterruptedException, IOException {
		String user=Propertiesfile.readProperty("user");
		String password=Propertiesfile.readProperty("password");
		Login log=new Login(driver);
		log.username(user);
		log.password(password);
		log.login_button();
		
}
	@AfterMethod
public void logOut() throws InterruptedException {
HomePage home=new HomePage(driver);
home.profileIcon();
home.logout();
}
	@AfterClass
public void postCondition() {
	driver.quit();
}
}
