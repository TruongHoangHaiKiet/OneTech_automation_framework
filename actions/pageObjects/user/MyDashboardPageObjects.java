package pageObjects.user;

import org.openqa.selenium.WebDriver;

import common.basePage;
import pageUIs.MyDashboardPageUI;

public class MyDashboardPageObjects extends basePage {
	WebDriver driver;
	
	public MyDashboardPageObjects(WebDriver driver) {
		this.driver = driver;
	}

	public String getInfoContactText() {
		waitForElementVisible(driver, MyDashboardPageUI.CONTACT_INFO_TEXT);
		return getElementText(driver, MyDashboardPageUI.CONTACT_INFO_TEXT);
	}

}
