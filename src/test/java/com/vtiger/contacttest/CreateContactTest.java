package com.vtiger.contacttest;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.vtiger.basetest.BaseClass;
import com.vtiger.webdriverutility.UtilityClassObject;
import com.vtiger.ObjectRepositoryUtility.ContactInfoPage;
import com.vtiger.ObjectRepositoryUtility.ContactsPage;
import com.vtiger.ObjectRepositoryUtility.HomePage;

public class CreateContactTest extends BaseClass {

	@Test(groups = "RegressionTest")
	public void createContactTest() throws Throwable {
		String lastName = eLib.getDataFromExcel("contact", 1, 2) + "_" + jLib.getRandomNumber();
		String mobile = eLib.getDataFromExcel("contact", 1, 3);

		HomePage hp = new HomePage(driver);
		UtilityClassObject.getTest().log(Status.INFO, "Navigate to Contacts page");
		hp.getContactLink().click();

		ContactsPage cp = new ContactsPage(driver);
		cp.getCreateNewContactBtn().click();
		UtilityClassObject.getTest().log(Status.INFO, "Create new Contact: " + lastName);
		cp.createContact(lastName, mobile);

		ContactInfoPage cip = new ContactInfoPage(driver);
		String actHeader = cip.getHeaderTxt().getText();
		aLib.hardAssertTrue(actHeader.contains(lastName), "Header verified for: " + lastName);

		String actLastName = cip.getLastNameEdt().getText();
		aLib.softAssertEquals(actLastName, lastName);
		aLib.assertAll();
	}
}