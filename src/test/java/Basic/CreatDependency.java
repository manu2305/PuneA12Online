package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CreatDependency {

	@Test()
	public void dws() throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://demowebshop.tricentis.com/");
			driver.close();
			}
	@Test(dependsOnMethods = "dws")
	public void csk() throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(1000);
			driver.get("https://www.chennaisuperkings.com/");
			driver.close();
	}
	@Test(dependsOnMethods = {"dws","csk"})
	public void rcb() throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(1000);
			driver.get("https://www.royalchallengers.com/");
			driver.close();
	}
}
