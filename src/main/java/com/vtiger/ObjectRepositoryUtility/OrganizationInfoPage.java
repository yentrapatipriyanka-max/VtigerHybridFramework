package com.vtiger.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {

	public OrganizationInfoPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(className = "dvHeaderText")
	private WebElement headerMsg;

	@FindBy(id = "dtlview_Organization Name")
	private WebElement orgNameEdt;

	public WebElement getHeaderMsg() {
		return headerMsg;
	}

	public WebElement getOrgNameEdt() {
		return orgNameEdt;
	}
}