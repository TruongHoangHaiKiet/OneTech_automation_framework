package factoryEnvironment;

import commons.GlobalConstants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class SauceLabFactory {
    private WebDriver driver;
    private String browserName;
    private String osName;

    public SauceLabFactory(String browserName, String osName) {
        this.browserName = browserName;
        this.osName = osName;
    }

    public WebDriver createDriver() {
        DesiredCapabilities capability = new DesiredCapabilities();
        capability.setCapability("platform", osName);
        capability.setCapability("browserName", browserName);
        capability.setCapability("browser_version", "latest");
        capability.setCapability("name","Run on " + osName + " and " + browserName);

        if (osName.contains("Windows")) {
            Map<String, Object> sauceOptions = new HashMap<>();
            sauceOptions.put("screenResolution", "1920x1080");
            capability.setCapability("sauce:options", sauceOptions);
        }else {
            Map<String, Object> sauceOptions = new HashMap<>();
            sauceOptions.put("screenResolution", "1920x1440");
            capability.setCapability("sauce:options", sauceOptions);
        }

        try {
            driver = new RemoteWebDriver(new URL(GlobalConstants.getGlobalInstance().getSauceLabUrl()), capability);
        }catch (MalformedURLException e){
            e.printStackTrace();
        }
        return driver;
    }
}
