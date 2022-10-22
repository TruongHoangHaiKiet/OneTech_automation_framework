package pageObject.wordpress;

import org.openqa.selenium.WebDriver;

import commons.basePage;
import pageUIs.wordpress.AdminDashboardPageUI;

public class AdminDashboardPageObject extends basePage {
	WebDriver driver;
	
	public AdminDashboardPageObject(WebDriver driver) {
		this.driver = driver;
	}

	public AdminPostPageObject clickOnPostLink() {
		waitForElementClickable(driver, AdminDashboardPageUI.POST_MENU_LINK);
		clickToElement(driver, AdminDashboardPageUI.POST_MENU_LINK);
		return PageGeneratorManager.getAdminPostPage(driver);
	}
}
