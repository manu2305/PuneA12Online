package ExtentReportMethods;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeHRM1;
@Listeners(com.crm.Listeners.ExtentReportForMutipleTestCase.class)
public class MultipleTestCases extends OrangeHRM1 {
	@Test
	public void tc_001() {
		Reporter.log("tc_001",true);
		fail();
	}
	@Test
	public void tc_002() {
		Reporter.log("tc_002",true);
	}
	@Test(dependsOnMethods = "tc_001")
	public void tc_003() {
		Reporter.log("tc_003",true);
	}
}
