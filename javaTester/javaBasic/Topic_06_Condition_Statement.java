package javaBasic;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;

import commons.basePage;

public class Topic_06_Condition_Statement extends basePage {
	String projectPath = System.getProperty("user.dir");
	WebDriver driver;

	public void TC_01_IF() {
		boolean status = 5 > 3;
		// == phép so sánh
		int number = 10;
		boolean statusNum = (number != 10);
		System.out.println(statusNum);

		// Hàm if sẽ nhận vào 1 điều kiện đúng
		if (status) {
			// Đúng thì vào phần thân của IF
			// Sai thì bỏ qua
			System.out.println("Go to IF body");
		}

		WebDriver driver = new FirefoxDriver();
		// Element luôn luôn có trong DOM dù popup hiển thị hay không
		WebElement salePopup = driver.findElement(By.id(""));
		if (salePopup.isDisplayed()) {

		}

		// Element ko có trong DOM khi popup không hiển thị
		List<WebElement> salePopups = driver.findElements(By.id(""));

		// Check element ko hiển thị
		if (salePopups.size() > 0 && salePopups.get(0).isDisplayed()) {

		}

		// Uncheck to checkbox
		WebElement languagesCheckbox = driver.findElement(By.id(""));
		if (languagesCheckbox.isSelected()) {
			languagesCheckbox.click();
		}

		// Uncheck to checkbox
		if (!languagesCheckbox.isSelected()) {
			languagesCheckbox.click();
		}
	}

//	@Test
	public void TC_02_IF_ELSE() {
		// Có tới 2 điều kiện: nếu như đúng thì vào IF - sai thì vào else
		// Nếu driver start vs browser như Chrome/ Firefox/ Edge/ Safari thì dùng hàm
		// click
		// thông thường (builtin) của Selenium WebElement
		System.setProperty("webdriver.chrome.driver", projectPath + "\\browserDrivers\\chromedriver.exe");
		driver = new ChromeDriver();

//		System.setProperty("webdriver.ie.driver", projectPath + "\\browserDrivers\\IEDriverServer.exe");
//		driver = new InternetExplorerDriver();
		System.out.println(driver.toString());

		if (driver.toString().contains("internet explorer")) {
			System.out.println("Click by Javascript");
		} else {
			System.out.println("Click by Selenium builtin");
		}
	}

	@Parameters("browser")
//	@Test
	public void TC_03_Many_IF_ELSE(String browserName) {
		if (browserName.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", projectPath + "\\browserDrivers\\chromedriver.exe");
			driver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("firefox")) {
			System.setProperty("webdriver.gecko.driver", projectPath + "\\browserDrivers\\geckodriver.exe");
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", projectPath + "\\browserDrivers\\msedgedriver.exe");
			driver = new EdgeDriver();
		} else {
			throw new RuntimeException("Please input the correct browser name!");
		}

		System.out.println(browserName);
		System.out.println(driver.toString());
		sleepInSecond(3);
		driver.quit();
	}

	public void TC_04_Many_IF_ELSE(String browserName) {
		// Page Object
		// Dynamic Page
		String pageName = "Login";

		if (pageName.equals("Login")) {
//			 LoginPage loginPage = new LoginPage();
//			 return loginPage;
		} else if (pageName.equals("Register")) {
//			 RegisterPage registerPage = new RegisterPage();
//			 return loginPage;
		} else if (pageName.equals("Customer")) {
//			 CustomerPage customerPage = new CustomerPage();
//			 return customerPage;
		} else {
			// HomePage homePage = new HomePage();
			// return homePage;
		}
		
		// if-else
		int age = 20;
		String access = (age < 18) ? "You can not access" : "Welcom to our system!";
		
		// On the same
		if (age <18) {
			access = "You can not access";
		} else {
			access = "Welcom to our system!";
		}
		System.out.println(access);
	}

}
