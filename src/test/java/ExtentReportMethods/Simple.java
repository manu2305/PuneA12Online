package ExtentReportMethods;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Simple {
@Test
public void testCase1() {
	//Create ExtentSparkReporter
	ExtentSparkReporter spark=new ExtentSparkReporter(".\\src\\test\\resources\\Report\\Simple.html");
	//Set configuration for ExtentSparkReporter
    spark.config().setDocumentTitle("OrangeHRM");
    spark.config().setReportName("Manikandan");
    spark.config().setTheme(Theme.DARK);
    //Create ExtentReports
    ExtentReports report=new ExtentReports();
    //Set System info to the ExtentReports
    report.setSystemInfo("Brand", "HP");
    report.setSystemInfo("OS","windows-11");
    report.setSystemInfo("Browser", "Chrome-111");
    //Attach ExtentSparkReporter to the ExtentReport
    report.attachReporter(spark);
    //Create Or Attach the Test Cases
    ExtentTest test = report.createTest("testCase1");
    test.log(Status.INFO, "open browser");
    test.log(Status.INFO, "Maximize");
    test.log(Status.INFO, "Enter into WebPage");
    test.log(Status.INFO, "Close");
    //Push all the details to the report
    report.flush();
}
}
