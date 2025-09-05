package ActualTestCase;

import static org.testng.Assert.fail;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Admin {
	@Test
public void CreateAdmin() throws InterruptedException {
		//Generating random numbers
		Random r=new Random();
		int num = r.nextInt(10000);
		System.out.println(num);
		//dynamic name
		String name="Manikandan"+num;
		//precondition
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	//login
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	//testcase
	driver.findElement(By.xpath("//span[text()='Admin']")).click();
	driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
	WebElement user_role = driver.findElement(By.xpath("(//div[@class='oxd-select-text--after'])[1]"));
	Actions act=new Actions(driver);
	act.click(user_role).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	WebElement status = driver.findElement(By.xpath("(//div[@class='oxd-select-text--after'])[2]"));
	act.click(status).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	WebElement password = driver.findElement(By.xpath("(//input[@type='password'])[1]"));
	password.sendKeys("Mani123");
	WebElement employee = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
	employee.sendKeys("john");
	Thread.sleep(2000);
	act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	WebElement username = driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
	username.sendKeys(name);
	WebElement confirm_password = driver.findElement(By.xpath("(//input[@type='password'])[2]"));
	confirm_password.sendKeys("Mani123");
	WebElement save = driver.findElement(By.xpath(""));
	save.click();
	//verification
	try {
		driver.findElement(By.xpath("//div[text()='"+name+"//button[@type='submit']']"));
		System.out.println("admin is created successfull");
	} catch (Exception e) {
		System.out.println("admin is created unsuccessfull");
		fail();
	}
	//logout
	WebElement profile = driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']"));
	profile.click();
	WebElement logout = driver.findElement(By.xpath("//a[text()='Logout']"));
	logout.click();
	//post condition
	driver.quit();
	
}
}
