package com.vtiger.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {

	public OrganizationsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Update the locator to match the '+' / Create Organization button in your Vtiger build
	@FindBy(xpath = "//img[@title='Create Organization...']")
	private WebElement createOrgBtn;

	public WebElement getCreateOrgBtn() {
		return createOrgBtn;
	}
}