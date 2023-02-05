package javaBasic;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import commons.basePage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Topic_07_Switch_Case extends basePage {
	WebDriver driver;
	String projectPath = System.getProperty("user.dir");
	Scanner scanner = new Scanner(System.in);

	@Parameters("browser")
//	@Test
	public void TC_01_Switch_Browser(String browserName) {
		getBrowserDriver(browserName);
		System.out.println(browserName);
		sleepInSecond(3);
		driver.quit();
	}
	
	@Test
	public void TC_02_Switch_Month() {
		int month = scanner.nextInt();
		switch (month) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			System.out.println("This month has 31 days");
			break;
		case 2:
			System.out.println("This month has 28 or 29 days");
			break;
		case 4:
		case 6:
		case 9:
		case 11:
			System.out.println("This month has 30 days");
			break;
		default:
			System.out.println("Please input month range from 1 to 12 !");
			break;
		}
	}
	
	public WebDriver getBrowserDriver(String browserName) {
		switch (browserName.toLowerCase()) {
		case "chrome" :
			driver = WebDriverManager.chromedriver().create();
			break;
		case "firefox" :
			driver = WebDriverManager.firefoxdriver().create();
			break;
		case "edge" :
			driver = WebDriverManager.edgedriver().create();
			break;
		default:
			new RuntimeException("Please input the correct browser name!");
			break;
		}
		return driver; // Có thể sử dụng return thay break để thoát khỏi switch case và loop
	}
		
	

}
