package ITestListner;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentTest;
import com.base.BaseClass;

public class ExtentReport_Test {

	public static ExtentTest extentTest;

	@BeforeSuite
	public void extentTestReportStartup() {
		BaseClass.extentReportStart(System.getProperty("user.dir") + "/Reports/index.html");
	}

	@AfterSuite
	public void extentReportEnd() {
		BaseClass.extentReportsTearDown(System.getProperty("user.dir") + "/Reports/index.html");
	}

}
