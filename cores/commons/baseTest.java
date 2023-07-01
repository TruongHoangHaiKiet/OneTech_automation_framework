package commons;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.*;
import java.util.concurrent.TimeUnit;

import browserFactory.BrowserList;
import factoryEnvironment.*;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeSuite;

import io.github.bonigarcia.wdm.WebDriverManager;

public abstract class baseTest {
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	protected final Log log;
	String projectPath = GlobalConstants.getGlobalInstance().getProjectPath();
	
	public baseTest() {
		log = LogFactory.getLog(getClass());
	}
	
	
	protected WebDriver getBrowserDriver(String envName, String browserName,String serverName, String osName, String osVersion) {
		switch (envName.toLowerCase()){
			case "local":
				driver.set(new LocalFactory(browserName).createDriver());
				break;
			case "grid":
				driver.set(new LocalFactory(browserName).createDriver());
				break;
			case "browserstack":
				driver.set(new BrowserStackFactory(browserName, osName, osVersion).createDriver());
				break;
			case "saucelab":
				driver.set(new SauceLabFactory(browserName, osName).createDriver());
				break;
			case "lamdatest":
				driver.set(new LamdaTestFactory(browserName, osName).createDriver());
				break;
			default:
				driver.set(new LocalFactory(browserName).createDriver());
				break;
		}
		// Set thời gian chờ để tìm được element
		driver.get().manage().timeouts().implicitlyWait(GlobalConstants.getGlobalInstance().getLongTimeout(), TimeUnit.SECONDS);
		driver.get().manage().window().maximize();
		driver.get().get(getUserAppURLByServerName(serverName));
		return driver.get();
	}

	protected WebDriver getBrowserDriverByRoleName(String browserName, String serverName, String roleName) {
		BrowserList browserList = BrowserList.valueOf(browserName.toUpperCase());
		switch (browserList) {
			case FIREFOX:
				driver.set(WebDriverManager.firefoxdriver().create());
				break;
			case FIREFOX_HEADLESS:
				FirefoxOptions firefoxHeadOptions = new FirefoxOptions();
				firefoxHeadOptions.addArguments("-headless");
				firefoxHeadOptions.addArguments("window-size=1920x1080");
				driver.set(WebDriverManager.firefoxdriver().capabilities(firefoxHeadOptions).create());
				break;
			case CHROME:
				// Lastest browser driver version - create() auto download and initiate driver of browser
				driver.set(WebDriverManager.chromedriver().create());

				// Specific Browser driver version = browser version
//			WebDriverManager.chromedriver().driverVersion("101.0.4951.67").setup();

				// Base on: Browser version
//			WebDriverManager.chromedriver().browserVersion("101.0.4951.67").setup();
				break;
			case CHROME_HEADLESS:
				ChromeOptions chromeHeadOptions = new ChromeOptions();
				chromeHeadOptions.addArguments("--headless");
				chromeHeadOptions.addArguments("window-size=1920x1080");
				driver.set(WebDriverManager.chromedriver().capabilities(chromeHeadOptions).create());
				break;
			case EDGE:
				driver.set(WebDriverManager.edgedriver().create());
				break;
			case IE:
				driver.set(WebDriverManager.iedriver().arch32().create());
				break;
			default:
				throw new RuntimeException("Browser name is not found");
		}
		
		// Set thời gian chờ để tìm được element
		driver.get().manage().timeouts().implicitlyWait(GlobalConstants.getGlobalInstance().getLongTimeout(), TimeUnit.SECONDS);
		driver.get().manage().window().maximize();
		driver.get().get(getAppURLByRoleName(serverName, roleName));
		return driver.get();
	}

	protected WebDriver getBrowserDriverCrossBrowser(String browserName, String osName) {
		DesiredCapabilities capability = new DesiredCapabilities();
		capability.setCapability("platform", osName);
		capability.setCapability("browserName", browserName);
		capability.setCapability("version", "latest");
		capability.setCapability("name","Run on " + osName + " and " + browserName);

		if (osName.contains("Windows")) {
			capability.setCapability("screenResolution", "1920x1080");
		}else {
			capability.setCapability("screenResolution", "1920x1440");
		}

		try {
			driver.set(new RemoteWebDriver(new URL(GlobalConstants.getGlobalInstance().getSauceLabUrl()), capability));
		}catch (MalformedURLException e){
			e.printStackTrace();
		}

		// Set thời gian chờ để tìm được element
		driver.get().manage().timeouts().implicitlyWait(GlobalConstants.getGlobalInstance().getLongTimeout(), TimeUnit.SECONDS);
		driver.get().manage().window().maximize();
		driver.get().get(GlobalConstants.getGlobalInstance().getLiveUserUrl());
		return driver.get();
	}

	private String getAppURLByRoleName(String serverName, String roleName ){
		if (roleName.toUpperCase().equals("USER")){
			return getUserAppURLByServerName (serverName);
		} else {
			return getAdminAppURLByServerName (serverName);
		}
	}

	private String getUserAppURLByServerName(String serverName){
		EnvironmentList serverList = EnvironmentList.valueOf(serverName.toUpperCase());
		switch (serverList){
			case DEV:
				return GlobalConstants.getGlobalInstance().getDevUserUrl();
			case TESTING:
				return GlobalConstants.getGlobalInstance().getTestingUserUrl();
			case STAGING:
				return GlobalConstants.getGlobalInstance().getStagingUserUrl();
			case LIVE:
				return GlobalConstants.getGlobalInstance().getLiveUserUrl();
			default:
				throw new RuntimeException("Server name is not found");
		}
	}
	private String getAdminAppURLByServerName(String serverName){
		System.out.println("Server name: " +serverName);
		EnvironmentList serverList = EnvironmentList.valueOf(serverName.toUpperCase());
		System.out.println("Server name after converting: " +serverList);
		switch (serverList){
			case DEV:
				return GlobalConstants.getGlobalInstance().getDevAdminUrl();
			case TESTING:
				return GlobalConstants.getGlobalInstance().getTestingAdminUrl();
			case STAGING:
				return GlobalConstants.getGlobalInstance().getStagingAdminUrl();
			case LIVE:
				return GlobalConstants.getGlobalInstance().getLiveAdminUrl();
			default:
				throw new RuntimeException("Server name is not found");
		}
	}
	
	protected int getRandomNumber() {
		Random rand = new Random();
		return rand.nextInt(999999);
	}
	
	protected String getCurrentTime() {
		Date date = new Date();
		return date.toString();
	}
	
	protected boolean verifyTrue(boolean condition) {
		boolean status = true;
		try {
			Assert.assertTrue(condition);
			log.info("-------------------------- Passed -----------------------------");
		} catch (Throwable e) {
			status = false;
			VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
			Reporter.getCurrentTestResult().setThrowable(e);
			log.info("-------------------------- Failed -----------------------------");
		}
		return status;
	}
	
	protected boolean verifyFalse(boolean condition) {
		boolean status = true;
		try {
			Assert.assertFalse(condition);
			log.info("-------------------------- Passed -----------------------------");
		} catch (Throwable e) {
			status = false;
			VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
			Reporter.getCurrentTestResult().setThrowable(e);
			log.info("-------------------------- Failed -----------------------------");
		}
		return status;
	}
	
	protected boolean verifyEquals(Object actual, Object expected) {
		boolean status = true;
		try {
			Assert.assertEquals(actual, expected);
			log.info("-------------------------- Passed -----------------------------");
		} catch (Throwable e) {
			status = false;
			VerificationFailures.getFailures().addFailureForTest(Reporter.getCurrentTestResult(), e);
			Reporter.getCurrentTestResult().setThrowable(e);
			log.info("-------------------------- Failed -----------------------------");
		}
		return status;
	}
	
	public WebDriver getDriver() {
		return this.driver.get();
	}
	
	@BeforeSuite
	public void deleteAllFilesInScreenshotFolder() {
		deleteAllFilesInReportNGScreenshotFolder();
	}
	
	public void deleteAllFilesInReportNGScreenshotFolder() {
		try {
			File file = new File(GlobalConstants.getGlobalInstance().getReportNGScreenShotPath());
			File[] listOfFiles = file.listFiles();
			for (int i = 0; i < listOfFiles.length; i++) {
				if (listOfFiles[i].isFile()) {
					new File(listOfFiles[i].toString()).delete();
				}
			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
	}

	protected void showBrowserConsoleLogs() {
		if (driver.toString().contains("chrome")||driver.toString().contains("edge")) {
			LogEntries logs = driver.get().manage().logs().get("browser");
			List<LogEntry> logList = logs.getAll();
			for (LogEntry logging: logList) {
				if (logging.getLevel().toString().toLowerCase().contains("error")) {
					log.info("----------" + logging.getLevel().toString() + "----------\n" + logging.getMessage());
				}
			}
		}
	}

	protected void closeBrowserDriver(String envName) {
		if (envName.equals("local") || envName.equals("grid")){
			String cmd = null;
			try {
				String osName = GlobalConstants.getGlobalInstance().getOsName();
				log.info("OS name = " + osName);

				String driverInstanceName = driver.get().toString().toLowerCase();
				log.info("Driver instance name = " + driverInstanceName);

				String browserDriverName = null;

				if (driverInstanceName.contains("chrome")) {
					browserDriverName = "chromedriver";
				} else if (driverInstanceName.contains("internetexplorer")) {
					browserDriverName = "IEDriverServer";
				} else if (driverInstanceName.contains("firefox")) {
					browserDriverName = "geckodriver";
				} else if (driverInstanceName.contains("edge")) {
					browserDriverName = "msedgedriver";
				} else if (driverInstanceName.contains("opera")) {
					browserDriverName = "operadriver";
				} else {
					browserDriverName = "safaridriver";
				}

				if (osName.contains("Window")) {
					cmd = "taskkill /F /FI \"IMAGENAME eq " + browserDriverName + "*\"";
				} else {
					cmd = "pkill " + browserDriverName;
				}

				if (driver != null) {
					driver.get().manage().deleteAllCookies();
					driver.get().quit();
					driver.remove();
				}
			} catch (Exception e) {
				log.info(e.getMessage());
			} finally {
				try {
					Process process = Runtime.getRuntime().exec(cmd);
					process.waitFor();
				} catch (IOException e) {
					e.printStackTrace();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}else {
			driver.get().quit();
		}
	}
}




