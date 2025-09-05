package TestCase1;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHRM1;

public class Homepage {
@Test(groups = "sanity")
public void tc_01() {
System.out.println("Iam tc_01");
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
driver.close();
}
@Test(groups = "sanity")
public void tc_02() {
System.out.println("Iam tc_02");
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
driver.close();
}
}
