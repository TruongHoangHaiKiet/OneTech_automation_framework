package pageObject.wordpress;

import org.openqa.selenium.WebDriver;

import commons.basePage;

public class UserPostPageObject extends basePage {
	WebDriver driver;
	
	public UserPostPageObject(WebDriver driver) {
		this.driver = driver;
	}
}
