package com.base;

import java.awt.Desktop;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	protected static WebDriver driver;
	protected static JavascriptExecutor js;
	protected static SoftAssert softAssert;
	protected static ExtentReports extentReports;
	protected static File file;

	protected static void launchBrowser(String browserName) {
		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("firefox")) {
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
			} else if (browserName.equalsIgnoreCase("edge")) {
				WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
			} else {
				System.out.println("Invalid BrowserName :" + browserName);
			}
			driver.manage().window().maximize();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void terminateBrowser() {
		try {
			driver.quit();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void implicitWait(int num) {
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(num));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void explicitWaitWithVisibilityOfElement(WebElement element, int second) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(second));
			wait.until(ExpectedConditions.visibilityOf(element));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void explicitWaitWithElementToBeClickable(WebElement element, int seconds) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
			wait.until(ExpectedConditions.elementToBeClickable(element));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void clickJS(WebElement element) {
		try {
			explicitWaitWithElementToBeClickable(element, 10);
			js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", element);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void typeJS(WebElement element, String value) {
		try {
			//explicitWaitWithVisibilityOfElement(element, 10);
			js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].value=arguments[1];", element, value);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void scrollIntoView(WebElement element) {
		try {
			explicitWaitWithVisibilityOfElement(element, 10);
			js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void scrollBy(int x, int y) {
		try {
			implicitWait(5);
			js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(arguments[0],arguments[1]", x, y);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void getUrl(String url) {
		try {
			driver.get(url);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void click(WebElement element) {
		try {
			explicitWaitWithElementToBeClickable(element, 10);
			element.click();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected static void sendKeys(WebElement element, String text) {
		try {
			//explicitWaitWithVisibilityOfElement(element, 10);
			element.clear();
			element.click();
			element.sendKeys(text);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Text equals
	public static void softAssertTextEquals(WebElement element, String expected, String message) {
		softAssert = new SoftAssert();
		softAssert.assertEquals(element.getText(), expected, message);
	}

	// New Screenshot from chatgpt
	public static String takeScreenshot(String screenshotName) {
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		String filePath = System.getProperty("user.dir") + "/Screenshot/" + screenshotName + "_" + timeStamp + ".png";
		try {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File src = ts.getScreenshotAs(OutputType.FILE);
			File dest = new File(filePath);
			// Create folder if missing
			dest.getParentFile().mkdirs();
			FileUtils.copyFile(src, dest);
			System.out.println("Screenshot Saved: " + filePath);
		} catch (Exception e) {
			System.out.println("Screenshot Failed: " + e.getMessage());
		}

		return filePath;
	}

	public static void extentReportStart(String location) {
		try {
			extentReports = new ExtentReports();
			file = new File(location);
			ExtentSparkReporter spark = new ExtentSparkReporter(file);
			extentReports.attachReporter(spark);
			extentReports.setSystemInfo("OS", System.getProperty("os.name"));
			extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

// 	public static void extentReportStart(String location) {
// 		try {
// 			if(location == null || location.isEmpty()) {
// 				location = System.getProperty("user.dir") + "B:\\WorkSpace For Eclipse\\StandardAutomationFramework\\Reports\\index.html";
// 			}
// 			file = new File(location);
// 			
// 			ExtentSparkReporter spark = new ExtentSparkReporter(file);
// 			extentReports = new ExtentReports();
// 			extentReports.attachReporter(spark);
// 			
// 			extentReports.setSystemInfo("OS", System.getProperty("os.name"));
// 			extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
// 		}catch(Exception e) {
// 			throw new RuntimeException("Failed to Start Extent Report",e);
// 		}
// 	}

// 	public static void extentReportTearDown() {
// 		try {
// 			if(extentReports !=null) {
// 				extentReports.flush();
// 			}
// 			
// 			//Open report only for local execution 
// 			if(Desktop.isDesktopSupported()) {
// 				Desktop.getDesktop().browse(file.toURI());
// 			}
// 		}catch(Exception e) {
// 			e.printStackTrace();
// 		}
// 	}

	public static void extentReportsTearDown(String location) {
		try {
			extentReports.flush();
			file = new File(location);
			Desktop.getDesktop().browse((file).toURI());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
