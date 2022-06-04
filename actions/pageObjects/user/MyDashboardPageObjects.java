package pageObjects.user;

import org.openqa.selenium.WebDriver;

import common.basePage;
import pageUIs.MyDashboardPageUI;

public class MyDashboardPageObjects extends basePage {
	WebDriver driver;
	
	public MyDashboardPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	public boolean getInfoContactText(String exptectedInfoContact) {
		waitForElementVisible(driver, MyDashboardPageUI.CONTACT_INFO_TEXT);
		String actualInfoContact = getElementText(driver, MyDashboardPageUI.CONTACT_INFO_TEXT);
		return actualInfoContact.contains(exptectedInfoContact);
	}

	public AccountInformationPageObjects clickToAccountInformationLink() {
		waitForElementClickable(driver, MyDashboardPageUI.ACCOUNT_INFORMATION_LINK);
		clickToElement(driver, MyDashboardPageUI.ACCOUNT_INFORMATION_LINK);
		return PageGeneratorManager.getAccountInformationPage(driver);
	}

	public boolean isAccountInformationDisplay(String expectedUpdatedInfo) {
		waitForElementVisible(driver, MyDashboardPageUI.UPDATED_ACCOUNT_INFORMATION_MESS);
		String actualUpdatedInfo = getElementText(driver, MyDashboardPageUI.UPDATED_ACCOUNT_INFORMATION_MESS);
		return actualUpdatedInfo.contains(expectedUpdatedInfo);
	}


}
