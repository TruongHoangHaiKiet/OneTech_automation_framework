package pageObjects.user;

import org.openqa.selenium.WebDriver;

public class PageGeneratorManager {
	
	public static HomePageObjects getHomePage (WebDriver driver) {
		return new HomePageObjects(driver);
	}
	
	public static LoginPageObjects getLoginPage (WebDriver driver) {
		return new LoginPageObjects(driver);
	}
	
	public static MyDashboardPageObjects getMyDashboardPage (WebDriver driver) {
		return new MyDashboardPageObjects(driver);
	}
	
	public static AccountInformationPageObjects getAccountInformationPage (WebDriver driver) {
		return new AccountInformationPageObjects(driver);
	}
	
	public static MyApplicationPageObjects getMyApplicationPage (WebDriver driver) {
		return new MyApplicationPageObjects(driver);
	}
	
	public static MyOrderPageObjects getMyOrderPage (WebDriver driver) {
		return new MyOrderPageObjects(driver);
	}
	
	public static MyProductReviewPageObjects getMyProductReviewPage (WebDriver driver) {
		return new MyProductReviewPageObjects(driver);
	}
}
