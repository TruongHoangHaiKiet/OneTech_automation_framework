package commons;

import lombok.Getter;
import lombok.Setter;

import java.io.File;
@Getter
@Setter
public class GlobalConstants {
	private static GlobalConstants globalInstance;
	private GlobalConstants(){

	}

	public static synchronized GlobalConstants getGlobalInstance(){
		if (globalInstance == null){
			globalInstance = new GlobalConstants();
		}
		return  globalInstance;
	}
	// System info
	private final String projectPath = System.getProperty("user.dir");
	private final String osName = System.getProperty("os.name");
	private final String javaVersion = System.getProperty("java.version");

	// App info user
	private final String devUserUrl = "https://dev.techpanda.org/";
	private final String testingUserUrl = "https://testing.techpanda.org/";
	private final String stagingUserUrl = "https://staging.techpanda.org/";
	private final String liveUserUrl = "https://live.techpanda.org/";

	// App info admin
	private final String devAdminUrl = "http://dev.techpanda.org/index.php/backendlogin";
	private final String testingAdminUrl = "http://testing.techpanda.org/index.php/backendlogin";
	private final String stagingAdminUrl = "http://staging.techpanda.org/index.php/backendlogin";
	private final String liveAdminUrl = "http://live.techpanda.org/index.php/backendlogin";

	private final String adminUsername = "user01";
	private final String adminPassword = "guru99com";

	// Wait info
	private final long shortTimeout = 5;
	private final long longTimeout = 10;

	// Download/ Upload file
	private final String uploadPath = projectPath + File.separator + "uploadFiles" + File.separator;
	private final String downloadPath = projectPath + "/downloadFiles/";

	// Data test
	private final String dataPath = projectPath + File.separator + "testdata" + File.separator;

	// Retry Case failed
	private final int retryNumber = 3;

	// Browser logs/ Extension
	private final String browserLogPath = projectPath + File.separator + "browserLogs" + File.separator;
	private final String browserExtensionPath = projectPath + File.separator + "browserExtensions" + File.separator;

	// HTML Report Folder
	private final String reportNGScreenShotPath = projectPath + File.separator + "screenshotReportNG" + File.separator;
	private final String extentPath = projectPath + File.separator + "htmlExtent" + File.separator;
	private final String allurePath = projectPath + File.separator + "htmlAllure" + File.separator;

	//BrowserStack Info
	private final String browserStackUsername = "kittrng_rzQbaZ";
	private final String browserStackAutomateKey = "zoomM3y82qrhxNF43tpW";
	private final String browserStackUrl = "https://" + browserStackUsername + ":" + browserStackAutomateKey + "@hub-cloud.browserstack.com/wd/hub";

	// SauceLab Info
	private final String sauceLabUsername = "oauth-truongkiet0817-c5490";
	private final String sauceLabAutomateKey = "44b39c5b-d98c-4a43-a767-7cb9bdc46c66";
	private final String sauceLabUrl = "https://" + sauceLabUsername + ":" + sauceLabAutomateKey + "@ondemand.eu-central-1.saucelabs.com:443/wd/hub";

	// Lamda Test
	private final String lamdaTestUsername = "truongkiet0817";
	private final String lamdaTestAutomateKey = "Oq0WwNeTZlS6EqkKOesf2MMlGCBpGlSBdKP3VmNcjmXQol87wK";
	private final String lamdaTestUrl = "https://" + lamdaTestUsername + ":" + lamdaTestAutomateKey + "@hub.lambdatest.com/wd/hub";
}


