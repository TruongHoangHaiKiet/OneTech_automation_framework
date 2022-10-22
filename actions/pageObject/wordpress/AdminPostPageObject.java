package pageObject.wordpress;

import org.openqa.selenium.WebDriver;

import commons.basePage;

public class AdminPostPageObject extends basePage {
	WebDriver driver;
	
	public AdminPostPageObject(WebDriver driver) {
		this.driver = driver;
	}
}
