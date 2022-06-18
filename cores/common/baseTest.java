package common;

import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class baseTest {
	WebDriver driver;
	String projectPath = System.getProperty("user.dir");
	
	protected WebDriver getBrowserDriver(String browserName) {
		BrowserList browserList = BrowserList.valueOf(browserName.toUpperCase());
		
		switch (browserList) {
		case FIREFOX:
			driver = WebDriverManager.firefoxdriver().create();
			break;
		case CHROME:
			// Lastest browser driver version - create() auto download and initiate driver of browser
			driver = WebDriverManager.chromedriver().create();
			
			// Specific Browser driver version = browser version
//			WebDriverManager.chromedriver().driverVersion("101.0.4951.67").setup();
			
			// Base on: Browser version
//			WebDriverManager.chromedriver().browserVersion("101.0.4951.67").setup();
			break;
		case EDGE:
			driver = WebDriverManager.edgedriver().create();
			break;
		default:
			throw new RuntimeException("Browser is not found");
		}
		
		// Set thời gian chờ để tìm được element
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("http://live.techpanda.org/");
		return driver;
	}
	
	protected WebDriver getBrowserDriver(String browserName, String urlValue) {
		BrowserList browserList = BrowserList.valueOf(browserName.toUpperCase());
		
		switch (browserList) {
		case FIREFOX:
			driver = WebDriverManager.firefoxdriver().create();
			break;
		case CHROME:
			// Lastest browser driver version - create() auto download and initiate driver of browser
			driver = WebDriverManager.chromedriver().create();
			
			// Specific Browser driver version = browser version
//			WebDriverManager.chromedriver().driverVersion("101.0.4951.67").setup();
			
			// Base on: Browser version
//			WebDriverManager.chromedriver().browserVersion("101.0.4951.67").setup();
			break;
		case EDGE:
			driver = WebDriverManager.edgedriver().create();
			break;
		default:
			throw new RuntimeException("Browser is not found");
		}
		
		// Set thời gian chờ để tìm được element
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(urlValue);
		return driver;
	}
	
	protected int getRandomNumber() {
		Random rand = new Random();
		return rand.nextInt(999999);
	}
}
