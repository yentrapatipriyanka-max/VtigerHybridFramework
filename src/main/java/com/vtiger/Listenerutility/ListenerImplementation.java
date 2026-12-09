package com.vtiger.Listenerutility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.vtiger.webdriverutility.UtilityClassObject;

public class ListenerImplementation implements ITestListener, ISuiteListener {

	public static ExtentReports report;
	public static ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReports/report_" + time + ".html");
		spark.config().setDocumentTitle("Vtiger CRM Execution Report");
		spark.config().setReportName("CRM Automation Report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows 11");
		report.setSystemInfo("Browser", "Chrome");
	}

	@Override
	public void onTestStart(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		test = report.createTest(methodName);
		UtilityClassObject.setTest(test);
		UtilityClassObject.getTest().log(Status.INFO, methodName + " ====> STARTED <====");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		UtilityClassObject.getTest().log(Status.PASS, methodName + " ====> PASSED <====");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		UtilityClassObject.getTest().log(Status.FAIL, methodName + " ====> FAILED <====");
		UtilityClassObject.getTest().log(Status.FAIL, result.getThrowable());

		TakesScreenshot ts = (TakesScreenshot) UtilityClassObject.getDriver();
		String src = ts.getScreenshotAs(OutputType.BASE64);
		UtilityClassObject.getTest().addScreenCaptureFromBase64String(src, methodName);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		UtilityClassObject.getTest().log(Status.SKIP, methodName + " ====> SKIPPED <====");
	}
//jai mahishmathi
	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}
}