package com.vtiger.basetest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.vtiger.Assertionutility.AssertionUtility;
import com.vtiger.databaseutility.DataBaseUtility;
import com.vtiger.generic.fileutility.ExcelUtility;
import com.vtiger.generic.fileutility.FileUtility;
import com.vtiger.webdriverutility.JavaUtility;
import com.vtiger.webdriverutility.UtilityClassObject;
import com.vtiger.webdriverutility.WebDriverUtility;
import com.vtiger.ObjectRepositoryUtility.HomePage;
import com.vtiger.ObjectRepositoryUtility.LoginPage;

public class BaseClass {

	public DataBaseUtility dbLib = new DataBaseUtility();
	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	public WebDriverUtility wLib = new WebDriverUtility();
	public AssertionUtility aLib = new AssertionUtility();

	public WebDriver driver = null;
	public static WebDriver sdriver = null;

	@BeforeSuite(groups = { "SmokeTest", "RegressionTest" })
	public void configBS() {
		System.out.println("=== Connect to DB, Report Config ===");
	}

	@Parameters("BROWSER")
	@BeforeClass(groups = { "SmokeTest", "RegressionTest" })
	public void configBC(@Optional String browser) throws Throwable {
		String sysBrowser = System.getProperty("BROWSER", System.getProperty("browser"));
		String BROWSER = (browser != null && !browser.isEmpty()) ? browser
				: (sysBrowser != null && !sysBrowser.isEmpty()) ? sysBrowser
				: fLib.getDataFromPropertiesFile("browser");

		boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", "false"));

		if (BROWSER.equalsIgnoreCase("chrome")) {
			org.openqa.selenium.chrome.ChromeOptions options = new org.openqa.selenium.chrome.ChromeOptions();
			if (isHeadless) {
				options.addArguments("--headless=new");
			}
			driver = new ChromeDriver(options);
		} else if (BROWSER.equalsIgnoreCase("firefox")) {
			org.openqa.selenium.firefox.FirefoxOptions options = new org.openqa.selenium.firefox.FirefoxOptions();
			if (isHeadless) {
				options.addArguments("-headless");
			}
			driver = new FirefoxDriver(options);
		} else if (BROWSER.equalsIgnoreCase("edge")) {
			String edgeDriverPath = System.getProperty("webdriver.edge.driver");
			if (edgeDriverPath != null && !edgeDriverPath.isEmpty()) {
				System.setProperty("webdriver.edge.driver", edgeDriverPath);
			}
			org.openqa.selenium.edge.EdgeOptions options = new org.openqa.selenium.edge.EdgeOptions();
			if (isHeadless) {
				options.addArguments("--headless=new");
			}
			driver = new EdgeDriver(options);
		} else {
			driver = new ChromeDriver();
		}

		sdriver = driver;
		UtilityClassObject.setDriver(driver);
	}
	@BeforeMethod(groups = { "SmokeTest", "RegressionTest" })
	public void configBM() throws Throwable {
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");

		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL, USERNAME, PASSWORD);
	}

	@AfterMethod(groups = { "SmokeTest", "RegressionTest" })
	public void configAM() {
		HomePage hp = new HomePage(driver);
		hp.logout();
	}

	@AfterClass(groups = { "SmokeTest", "RegressionTest" })
	public void configAC() {
		driver.quit();
	}

	@AfterSuite(groups = { "SmokeTest", "RegressionTest" })
	public void configAS() {
		System.out.println("=== Close DB, Report Backup ===");
	}
}