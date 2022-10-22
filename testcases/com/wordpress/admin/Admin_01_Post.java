package com.wordpress.admin;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import commons.baseTest;
import pageObject.wordpress.AdminDashboardPageObject;
import pageObject.wordpress.AdminLoginPageObject;
import pageObject.wordpress.AdminPostPageObject;
import pageObject.wordpress.PageGeneratorManager;
import pageObject.wordpress.UserHomePageObject;
import pageObject.wordpress.UserPostPageObject;
import pageObject.wordpress.UserSearchPageObject;
import reportConfig.ExtentManager;

public class Admin_01_Post extends baseTest { // Dùng kế thừa sẽ không cần thông qua object/ instance để call data nữa
	// Khai báo = Declare
	WebDriver driver;
	String userUrl, adminUrl;
	AdminDashboardPageObject adminDashboardPage;
	AdminLoginPageObject adminLoginPage;
	AdminPostPageObject adminPostPage;
	UserHomePageObject userHomePage;
	UserPostPageObject userPostPage;
	UserSearchPageObject userSearchPage;

	// Khai báo + Khởi tạo = Declare + Initial
	String osName = System.getProperty("os.name");
	String browserName, username, password;

	@Parameters({ "browser", "userUrl", "adminUrl" })
	@BeforeClass
	public void beforeClass(String browserName, String userUrl, String adminUrl) {
		this.userUrl = userUrl;
		this.adminUrl = adminUrl;
		this.browserName = browserName.toUpperCase();
		driver = getBrowserDriver(browserName, adminUrl);
		username = "kietthh@automation";
		password = "kietthh@automation";

		adminLoginPage = PageGeneratorManager.getAdminLoginPage(driver);
		adminLoginPage.inputToUsernameTextbox(username);
		adminLoginPage.inputToPasswordTextbox(password);
		
		adminDashboardPage = adminLoginPage.clickOnLoginButton();
	}

	@Test
	public void Post_01_Create_New_Post(Method method) {
		ExtentManager.startTest(method.getName() + "_" + browserName, "Post_01_Create_New_Post");
		ExtentManager.getTest().log(Status.INFO, "Post_01 - Step 01: Click on Post link on Menu");
		adminPostPage = adminDashboardPage.clickOnPostLink();
		
		ExtentManager.getTest().log(Status.INFO, "Post_01 - Step 02: Click to Add New button");

		ExtentManager.getTest().log(Status.INFO, "Post_01 - Step 03: Enter to Post title");

		ExtentManager.getTest().log(Status.INFO, "Post_01 - Step 04: Enter to Post body");

		ExtentManager.getTest().log(Status.INFO, "Post_01 - Step 05: Select Categories checkbox");

		ExtentManager.getTest().log(Status.INFO, "Post_01 - Step 06: Enter to Tag textbox");

		ExtentManager.getTest().log(Status.INFO, "Post_01 - Step 07: Click on Publish button");

		ExtentManager.getTest().log(Status.INFO, "Post_01 - Step 08: Verify success message is displayed ");

	}

	@Test
	public void Post_02_Search_View_Post(Method method) {
		ExtentManager.startTest(method.getName() + "_" + browserName, "Post_02_Search_View_Post");
		ExtentManager.getTest().log(Status.INFO, "Post_02 - Step 01: Click on Post link on sidebar");

		ExtentManager.getTest().log(Status.INFO, "Post_02 - Step 02: Enter to Search textbox");

		ExtentManager.getTest().log(Status.INFO, "Post_02 - Step 03: Click on Search Posts button");

		ExtentManager.getTest().log(Status.INFO, "Post_02 - Step 04: Verify the Created Post is displayed");

		ExtentManager.getTest().log(Status.INFO, "Post_02 - Step 05: Open User site");

		ExtentManager.getTest().log(Status.INFO,
				"Post_02 - Step 06: Verify the Created Post is displayed at Home Page");

		ExtentManager.getTest().log(Status.INFO, "Post_02 - Step 07: Open Post detail");

		ExtentManager.getTest().log(Status.INFO, "Post_02 - Step 08: Verify Post title and body info");
	}

	@Test
	public void Post_03_Edit_Post(Method method) {
		ExtentManager.startTest(method.getName() + "_" + browserName, "Post_03_Edit_Post");
		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 01: Open Admin site");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 02: Click on Post link on sidebar");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 03: Enter to Search textbox");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 04: Click on Search Posts button");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 05: Click on Edit button");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 06: Enter to Post title");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 07: Enter to Post body");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 08: Select Categories checkbox");
		// Uncheck cái cũ
		// Check cái mới

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 09: Enter to Tag textbox");
		// Remove cái cũ
		// Add cái mới

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 10: Click on Update button");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 11: Verify 'Post updated' message is displayed ");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 12: Click on Post link on sidebar");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 13: Enter to Search textbox");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 14: Click on Search Posts button");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 15: Verify the Updated Post is displayed");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 16: Open User site");

		ExtentManager.getTest().log(Status.INFO,
				"Post_03 - Step 17: Verify the Updated Post is displayed at Home Page");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 18: Open Post detail");

		ExtentManager.getTest().log(Status.INFO, "Post_03 - Step 19: Verify Post title and body info");

	}

	@Test
	public void Post_04_Delete_Post(Method method) {
		ExtentManager.startTest(method.getName() + "_" + browserName, "Post_04_Delete_Post");
		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 01: Open Admin site");

		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 02: Click on Post link on sidebar");

		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 03: Enter to Search textbox");

		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 04: Click on Search Posts button");

		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 05: Click on Trash button");
		
		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 06: Verify '1 post move to the Trash' message is displayed ");
		
		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 07: Enter to Search textbox");

		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 08: Click on Search Posts button");
		
		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 09: Verify 'No posts found ' message is displayed in Post table ");
		
		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 10: Open User site");

		ExtentManager.getTest().log(Status.INFO,
				"Post_04 - Step 11: Verify the Deleted Post is not displayed at Home Page");
		
		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 12: Enter Delete Post to Search textbox at Home Page");
		
		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 13: Click on Search button");
		
		ExtentManager.getTest().log(Status.INFO, "Post_04 - Step 14: Verify 'Sorry, no post found on this archive.' message is displayed");
	}
	
	@AfterClass
	public void afterClass() {
		driver.quit();
	}

}
