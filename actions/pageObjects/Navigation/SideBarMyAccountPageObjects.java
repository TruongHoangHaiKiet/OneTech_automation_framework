package pageObjects.Navigation;

import org.openqa.selenium.WebDriver;

import common.basePage;
import pageObjects.user.AccountInformationPageObjects;
import pageObjects.user.MyApplicationPageObjects;
import pageObjects.user.MyDashboardPageObjects;
import pageObjects.user.MyOrderPageObjects;
import pageObjects.user.MyProductReviewPageObjects;
import pageUIs.navigation.SideBarMyAccountPageUI;

public class SideBarMyAccountPageObjects extends basePage {
	WebDriver driver;
	
	public SideBarMyAccountPageObjects(WebDriver driver) {
		this.driver = driver;
	}
	
	// Mỗi page chỉ có 1 hàm mở page đại diện
		public MyOrderPageObjects openMyOrderPage() {
			waitForElementClickable(driver, SideBarMyAccountPageUI.MY_ORDER_LINK);
			clickToElement(driver,  SideBarMyAccountPageUI.MY_ORDER_LINK);
			return PageGeneratorManager.getMyOrderPage(driver);
		}

		public MyApplicationPageObjects openMyApplicationPage() {
			waitForElementClickable(driver, SideBarMyAccountPageUI.MY_APPLICATIONS_LINK);
			clickToElement(driver, SideBarMyAccountPageUI.MY_APPLICATIONS_LINK);
			return PageGeneratorManager.getMyApplicationPage(driver);
		}

		public MyProductReviewPageObjects openMyProductReviewPage() {
			waitForElementClickable(driver, SideBarMyAccountPageUI.MY_PRODUCT_REVIEW_LINK);
			clickToElement(driver, SideBarMyAccountPageUI.MY_PRODUCT_REVIEW_LINK);
			return PageGeneratorManager.getMyProductReviewPage(driver);
		}

		public AccountInformationPageObjects openAccountInformationPage() {
			waitForElementClickable(driver, SideBarMyAccountPageUI.ACCOUNT_INFORMATION_LINK);
			clickToElement(driver, SideBarMyAccountPageUI.ACCOUNT_INFORMATION_LINK);
			return PageGeneratorManager.getAccountInformationPage(driver);
		}
		
		public MyDashboardPageObjects openOpenMyDashboardPage() {
			waitForElementClickable(driver, SideBarMyAccountPageUI.MY_DASHBOARD_LINK);
			clickToElement(driver, SideBarMyAccountPageUI.MY_DASHBOARD_LINK);
			return PageGeneratorManager.getMyDashboardPage(driver);
		}
}
