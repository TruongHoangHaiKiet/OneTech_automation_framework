package pageObject.wordpress;

import org.openqa.selenium.WebDriver;

import commons.basePage;

public class UserHomePageObject extends basePage {
	WebDriver driver;
	
	public UserHomePageObject(WebDriver driver) {
		this.driver = driver;
	}
}
