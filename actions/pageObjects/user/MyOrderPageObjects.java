package pageObjects.user;

import org.openqa.selenium.WebDriver;
import pageObjects.Navigation.SideBarMyAccountPageObjects;

public class MyOrderPageObjects extends SideBarMyAccountPageObjects {
	WebDriver driver;
	
	public MyOrderPageObjects(WebDriver driver) {
		super(driver);
		this.driver = driver;
	}

}
