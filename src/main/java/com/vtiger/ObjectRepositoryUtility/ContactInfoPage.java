package com.vtiger.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInfoPage {

	public ContactInfoPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(className = "dvHeaderText")
	private WebElement headerTxt;

	@FindBy(id = "dtlview_Last Name")
	private WebElement lastNameEdt;

	public WebElement getHeaderTxt() {
		return headerTxt;
	}

	public WebElement getLastNameEdt() {
		return lastNameEdt;
	}
}