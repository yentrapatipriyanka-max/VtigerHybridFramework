package com.vtiger.Assertionutility;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.vtiger.webdriverutility.UtilityClassObject;

public class AssertionUtility {

	public SoftAssert sa = new SoftAssert();

	// Hard Asserts
	public void hardAssertEquals(String actual, String expected) {
		Assert.assertEquals(actual.trim(), expected.trim());
		UtilityClassObject.getTest().log(Status.PASS, "Hard Assert Equals verified: " + expected);
	}
//updATE
	public void hardAssertTrue(boolean condition, String message) {
		Assert.assertTrue(condition, message);
		UtilityClassObject.getTest().log(Status.PASS, "Hard Assert True verified: " + message);
	}

	public void hardAssertFalse(boolean condition, String message) {
		Assert.assertFalse(condition, message);
		UtilityClassObject.getTest().log(Status.PASS, "Hard Assert False verified: " + message);
	}

	// Soft Asserts
	public void softAssertEquals(String actual, String expected) {
		sa.assertEquals(actual.trim(), expected.trim());
		UtilityClassObject.getTest().log(Status.INFO, "Soft Assert Equals checked: " + expected);
	}

	public void softAssertTrue(boolean condition, String message) {
		sa.assertTrue(condition, message);
		UtilityClassObject.getTest().log(Status.INFO, "Soft Assert True checked: " + message);
	}

	public void softAssertFalse(boolean condition, String message) {
		sa.assertFalse(condition, message);
		UtilityClassObject.getTest().log(Status.INFO, "Soft Assert False checked: " + message);
	}

	public void assertAll() {
		sa.assertAll();
		sa = new SoftAssert();
	}
}