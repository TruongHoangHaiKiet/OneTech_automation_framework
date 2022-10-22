package pageObject.wordpress;

import org.openqa.selenium.WebDriver;

import commons.basePage;
import pageUIs.wordpress.AdminLoginPageUI;

public class AdminLoginPageObject extends basePage {
	WebDriver driver;
	
	public AdminLoginPageObject(WebDriver driver) {
		this.driver = driver;
	}

	public void inputToUsernameTextbox(String username) {
		waitForElementVisible(driver, AdminLoginPageUI.LOGIN_TEXTBOX);
		sendkeyToElement(driver, AdminLoginPageUI.LOGIN_TEXTBOX, username);	
	}

	public void inputToPasswordTextbox(String password) {
		waitForElementVisible(driver, AdminLoginPageUI.PASSWORD_TEXTBOX);
		sendkeyToElement(driver, AdminLoginPageUI.PASSWORD_TEXTBOX, password);	
	}
	
	public AdminDashboardPageObject clickOnLoginButton() {
		waitForElementClickable(driver, AdminLoginPageUI.LOGIN_BUTTON);
		clickToElement(driver, AdminLoginPageUI.LOGIN_BUTTON);
		return PageGeneratorManager.getAdminDashboardPage(driver);
	}

}
