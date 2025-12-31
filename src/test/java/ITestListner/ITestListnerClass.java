package ITestListner;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.base.BaseClass;

public class ITestListnerClass extends BaseClass implements ITestListener {

	@Override
	public void onTestSuccess(ITestResult result) {
		try {
			ExtentReport_Test.extentTest.pass(result.getMethod().getMethodName() + " : " + "Test Pass",
					MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot(result.getMethod().getMethodName()))
							.build());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			ExtentReport_Test.extentTest.fail(result.getMethod().getMethodName() + " : " + "Test Fail",
					MediaEntityBuilder.createScreenCaptureFromPath(takeScreenshot(result.getMethod().getMethodName()))
							.build());
			ExtentReport_Test.extentTest.fail(result.getThrowable());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestStart(ITestResult result) {
		try {
			ExtentReport_Test.extentTest = extentReports.createTest(result.getMethod().getMethodName());

		} catch (Exception e) {

		}

	}

}
