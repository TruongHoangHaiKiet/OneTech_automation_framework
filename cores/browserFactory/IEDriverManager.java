package browserFactory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.remote.CapabilityType;

import static org.apache.commons.lang3.SystemUtils.IS_OS_WINDOWS;

public class IEDriverManager implements BrowserFactory{

    @Override
    public WebDriver getBrowserDriver() {
        WebDriverManager.iedriver().arch32().setup();
        if (!IS_OS_WINDOWS){
           throw new BrowserNotSupportedException("IE is not supported on " + System.getProperty("os.name"));
        }

        //Seleium 2.x
//        DesiredCapabilities capability = DesiredCapabilities.internetExplorer();
//        capability.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
//        capability.setCapability(CapabilityType.ELEMENT_SCROLL_BEHAVIOR, true);
//        capability.setCapability(InternetExplorerDriver.NATIVE_EVENTS, false);
//        capability.setCapability("ignoreProtectedModeSetting", true);
//        capability.setCapability("ignoreZoomSetting", true);
//        capability.setCapability("requireWindowFocus", true);
//        capability.setCapability("enableElementCacheCleanup", true);
//        capability.setJavascriptEnabled(true);
//        capability.setBrowserName("internet explorer");
//        capability.setPlatform(Platform.ANY);

        //Selenium 3x
        InternetExplorerOptions options = new InternetExplorerOptions();
        options.setCapability(CapabilityType.ACCEPT_SSL_CERTS, "true");
        options.setCapability(CapabilityType.ELEMENT_SCROLL_BEHAVIOR, "true");
        options.setCapability(InternetExplorerDriver.NATIVE_EVENTS, "false");
        options.setCapability("ignoreProtectedModeSetting", "true");
        options.setCapability("ignoreZoomSetting", "true");
        options.setCapability("requireWindowFocus", "true");
        options.setCapability("enableElementCacheCleanup", "true");

        return new InternetExplorerDriver(options);
    }
}
