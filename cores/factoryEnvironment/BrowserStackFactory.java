package factoryEnvironment;

import commons.GlobalConstants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class BrowserStackFactory {
    private String browserName;
    private String osName;
    private String osVersion;
    private WebDriver driver;


    public BrowserStackFactory(String browserName, String osName, String osVersion) {
        this.browserName = browserName;
        this.osName = osName;
        this.osVersion = osVersion;
    }

    public WebDriver createDriver() {
        DesiredCapabilities capability = new DesiredCapabilities();
        capability.setCapability("os", osName);
        capability.setCapability("os_version", osVersion);
        capability.setCapability("browser", browserName);
        capability.setCapability("browser_version", "latest");
        capability.setCapability("browserstack.debug","true");
        capability.setCapability("projectName", "TechPanda");
        capability.setCapability("name","Run on " + osName + " and " + osVersion + " and " + browserName);

        if (osName.contains("Windows")){
            capability.setCapability("resolution", "1920x1080");
        }else {
            capability.setCapability("resolution", "1920x1080");
        }

        try {
            driver = new RemoteWebDriver(new URL(GlobalConstants.getGlobalInstance().getBrowserStackUrl()), capability);
        }catch (MalformedURLException e){
            e.printStackTrace();
        }
        return driver;
    }
}
