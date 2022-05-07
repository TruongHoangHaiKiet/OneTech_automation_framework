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

}
