package factoryEnvironment;

import commons.GlobalConstants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class LamdaTestFactory {
    private WebDriver driver;
    private String browserName;
    private String osName;

    public LamdaTestFactory(String browserName, String osName) {
        this.browserName = browserName;
        this.osName = osName;
    }

    public WebDriver createDriver() {
        DesiredCapabilities capability = new DesiredCapabilities();
        capability.setCapability("platform", osName);
        capability.setCapability("browserName", browserName);
        capability.setCapability("version", "latest");
        capability.setCapability("visual","true");
        capability.setCapability("name","Run on " + osName + " and " + browserName);

        if (osName.contains("Windows")) {
            capability.setCapability("resolution", "1920x1080");
        }else {
            capability.setCapability("resolution", "1920x1080");
        }

        try {
            driver = new RemoteWebDriver(new URL(GlobalConstants.getGlobalInstance().getLamdaTestUrl()), capability);
        }catch (MalformedURLException e){
            e.printStackTrace();
        }
        return driver;
    }
}
