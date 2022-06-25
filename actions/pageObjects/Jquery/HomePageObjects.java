package pageObjects.Jquery;

import org.openqa.selenium.WebDriver;

import common.basePage;

public class HomePageObjects extends basePage {
	WebDriver driver;
	
	public HomePageObjects (WebDriver driver){
		this.driver = driver;
	}
}
