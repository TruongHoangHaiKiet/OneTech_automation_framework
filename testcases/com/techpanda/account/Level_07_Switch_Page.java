package com.techpanda.account;

import org.testng.annotations.Test;

import common.baseTest;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import static org.testng.Assert.assertTrue;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;

import pageObjects.user.AccountInformationPageObjects;
import pageObjects.user.HomePageObjects;
import pageObjects.user.LoginPageObjects;
import pageObjects.user.MyApplicationPageObjects;
import pageObjects.user.MyDashboardPageObjects;
import pageObjects.user.MyOrderPageObjects;
import pageObjects.user.MyProductReviewPageObjects;
import pageObjects.user.PageGeneratorManager;

public class Level_07_Switch_Page extends baseTest { // Dùng kế thừa sẽ không cần thông qua object/ instance để call data nữa
	// Khai báo = Declare
	WebDriver driver;
	HomePageObjects homePage;
	LoginPageObjects loginPage;
	MyDashboardPageObjects myDashboardPage;
	AccountInformationPageObjects accountInformationPage;
	MyOrderPageObjects myOrderPage;
	MyApplicationPageObjects myApplicationPage;
	MyProductReviewPageObjects myProductReview;
	
	// Khai báo + Khởi tạo = Declare + Initial
	String osName = System.getProperty("os.name");
	String emailAddress;
  
	@Parameters("browser")
	@BeforeClass
	public void beforeClass(String browserName) {
		driver = getBrowserDriver(browserName);
		emailAddress = "afc" + getRandomNumber() + "@mail.vn";
		
		// Khởi tạo HomePageObject để dùng
		homePage = PageGeneratorManager.getHomePage(driver);
	  }

	@Test
	public void TC_01_LoginWithValidEmailAndPassword() {
		loginPage = homePage.clickToMyAccountLink();
		
		loginPage.inputToEmailTextbox("automationfc.vn@gmail.com");
		loginPage.inputToPasswordTextbox("123123");
		myDashboardPage = loginPage.clickToLoginButton();	
		
		assertTrue(myDashboardPage.getInfoContactText("Automation FC"));
		assertTrue(myDashboardPage.getInfoContactText("automationfc.vn@gmail.com"));
	}
	
	@Test
	public void TC_02_Switch_Page() {
		// My Dashboard > My Order
		myOrderPage = myDashboardPage.openMyOrderPage(driver);
		
		// My Order > My Application
		myApplicationPage = myOrderPage.openMyApplicationPage(driver);
		
		// My Application > My Product Review
		myProductReview = myApplicationPage.openMyProductReviewPage(driver);
		
		// My Product Review > My Order
		myOrderPage = myProductReview.openMyOrderPage(driver);
		
		// My Order > My Product Review
		myProductReview = myOrderPage.openMyProductReviewPage(driver);
		
		// My Product Review > My Application
		myApplicationPage = myProductReview.openMyApplicationPage(driver);
	}
	
	

	@AfterClass
	public void afterClass() {
		driver.quit();
	}

}

