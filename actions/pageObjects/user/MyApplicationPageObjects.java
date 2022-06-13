package pageObjects.user;

import org.openqa.selenium.WebDriver;

import common.basePage;

public class MyApplicationPageObjects extends basePage {
	WebDriver driver;
	
	public MyApplicationPageObjects(WebDriver driver) {
		this.driver = driver;
	}

}
