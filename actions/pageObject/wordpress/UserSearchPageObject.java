package pageObject.wordpress;

import org.openqa.selenium.WebDriver;

import commons.basePage;

public class UserSearchPageObject extends basePage {
	WebDriver driver;
	
	public UserSearchPageObject(WebDriver driver) {
		this.driver = driver;
	}
}
