package com.vtiger.orgtest;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.vtiger.ObjectRepositoryUtility.CreateNewOrganizationPage;
import com.vtiger.ObjectRepositoryUtility.HomePage;
import com.vtiger.ObjectRepositoryUtility.OrganizationInfoPage;
import com.vtiger.ObjectRepositoryUtility.OrganizationsPage;
import com.vtiger.basetest.BaseClass;
import com.vtiger.webdriverutility.UtilityClassObject;

public class CreateOrgTest extends BaseClass {

	@Test(groups = { "SmokeTest", "RegressionTest" }, retryAnalyzer = com.vtiger.Listenerutility.RetryAnalyzerImplementation.class)
	public void createOrgTest() throws Throwable {
		ExtentTest test = UtilityClassObject.getTest();

		// Read test data from Excel (adjust sheet name, row, and column indexes to match your workbook)
		String orgName = eLib.getDataFromExcel("org", 1, 2) + jLib.getRandomNumber();

		if (test != null) {
			test.log(Status.INFO, "Navigating to Organizations module");
		}
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click(); // Replace with your HomePage navigation method if different

		if (test != null) {
			test.log(Status.INFO, "Opening Create Organization form");
		}
		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateOrgBtn().click(); // Replace with your OrganizationsPage button/method name

		if (test != null) {
			test.log(Status.INFO, "Creating organization: " + orgName);
		}
		CreateNewOrganizationPage cnop = new CreateNewOrganizationPage(driver);
		cnop.createOrg(orgName); // Replace with your POM method that fills org name and clicks Save

		OrganizationInfoPage oip = new OrganizationInfoPage(driver);
		String actOrgName = oip.getHeaderMsg().getText(); // Replace with your header/info getter

		Assert.assertTrue(actOrgName.contains(orgName),
				"Organization creation failed. Expected to contain [" + orgName + "] but got [" + actOrgName + "]");

		if (test != null) {
			test.log(Status.PASS, "Verified organization created: " + orgName);
		}
	}
}