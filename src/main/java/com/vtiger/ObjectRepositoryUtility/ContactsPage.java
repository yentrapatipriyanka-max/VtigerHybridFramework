package com.vtiger.ObjectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {

	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//img[@alt='Create Contact...']")
	private WebElement createNewContactBtn;

	@FindBy(name = "lastname")
	private WebElement lastNameEdt;

	@FindBy(id = "mobile")
	private WebElement mobileEdt;

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;

	public WebElement getCreateNewContactBtn() {
		return createNewContactBtn;
	}

	public WebElement getLastNameEdt() {
		return lastNameEdt;
	}

	public WebElement getMobileEdt() {
		return mobileEdt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void createContact(String lastName, String mobile) {
		lastNameEdt.sendKeys(lastName);
		mobileEdt.sendKeys(mobile);
		saveBtn.click();
	}
}