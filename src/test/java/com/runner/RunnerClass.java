package com.runner;

import java.awt.datatransfer.SystemFlavorMap;

import org.testng.ITestListener;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.base.BaseClass;
import com.pageObjectManager.PageObjectManager;

import ITestListner.ExtentReport_Test;
import ITestListner.ITestListnerClass;

@Listeners(ITestListnerClass.class)
public class RunnerClass extends BaseClass {

	PageObjectManager pageObjectManager = new PageObjectManager();
	
	@BeforeSuite
	public void extentReportStarts() {
		extentReportStart(System.getProperty("user.dir")  + "/Reports/index.html");
	}
	
	@BeforeTest
	public void setUp() {
		launchBrowser(pageObjectManager.getFileReaderManager().getDataProperty("browser"));
		getUrl(pageObjectManager.getFileReaderManager().getDataProperty("url"));
	}


	@Test(priority = 1)
	public void LoginPage() {
		ExtentReport_Test.extentTest = extentReports
				.createTest("LoginPage Test" + " : " + Thread.currentThread().getStackTrace()[1].getMethodName().toString())
				.info("Valid Login Module");
		pageObjectManager.getLoginPage().clickOnLoginMethod();
		pageObjectManager.getLoginPage().setUsername();
		pageObjectManager.getLoginPage().setPassword();
		pageObjectManager.getLoginPage().clickOnLoginButton();
	}

	@Test(priority = 2)
	public void HomePage() {
		pageObjectManager.getHomePage().clickOnLaptops();
		pageObjectManager.getHomePage().clickOnMonitors();
		pageObjectManager.getHomePage().clickOnAppleMonitorProduct();
	}

	@Test(priority = 3)
	public void addToCart() {
		pageObjectManager.getAddToCartPage().clickOnAddToCart();
		pageObjectManager.getAddToCartPage().clickCart();
	}

	@Test(priority = 4)
	public void PlaceOrderPage() {
		pageObjectManager.getCheckOutPage().clickPlaceOrder();
		pageObjectManager.getCheckOutPage().enterName();
		pageObjectManager.getCheckOutPage().enterCountry();
		pageObjectManager.getCheckOutPage().enterCity();
		pageObjectManager.getCheckOutPage().entercard();
		pageObjectManager.getCheckOutPage().enterMonth();
		pageObjectManager.getCheckOutPage().enterYear();
		pageObjectManager.getCheckOutPage().clickOnPurchase();
		pageObjectManager.getCheckOutPage().successfulMessage();
	}

	@Test(priority = 5)
	public void OrderPlacedPage() {
		pageObjectManager.getOrderPlacedPage().validateMessage();
		pageObjectManager.getOrderPlacedPage().clickOnOk();
	}

	@AfterTest
	public void tearDown() {
		terminateBrowser();
	}
	
	@AfterSuite
	public void endReport() {
		extentReportsTearDown(System.getProperty("user.dir")+"/Reports/index.html");
	}

}
