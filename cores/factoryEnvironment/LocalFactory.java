package factoryEnvironment;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class LocalFactory {
    private String browserName;
    private WebDriver driver;

    public LocalFactory(String browserName) {
        this.browserName = browserName;
    }

    public WebDriver createDriver() {
        BrowserList browserList = BrowserList.valueOf(browserName.toUpperCase());
        switch (browserList) {
            case FIREFOX:
                driver = WebDriverManager.firefoxdriver().create();
                break;
            case FIREFOX_HEADLESS:
                FirefoxOptions firefoxHeadOptions = new FirefoxOptions();
                firefoxHeadOptions.addArguments("-headless");
                firefoxHeadOptions.addArguments("window-size=1920x1080");
                driver = WebDriverManager.firefoxdriver().capabilities(firefoxHeadOptions).create();
                break;
            case CHROME:
                // Lastest browser driver version - create() auto download and initiate driver of browser
                driver = WebDriverManager.chromedriver().create();

                // Specific Browser driver version = browser version
//			WebDriverManager.chromedriver().driverVersion("101.0.4951.67").setup();

                // Base on: Browser version
//			WebDriverManager.chromedriver().browserVersion("101.0.4951.67").setup();
                break;
            case CHROME_HEADLESS:
                ChromeOptions chromeHeadOptions = new ChromeOptions();
                chromeHeadOptions.addArguments("--headless");
                chromeHeadOptions.addArguments("window-size=1920x1080");
                driver = WebDriverManager.chromedriver().capabilities(chromeHeadOptions).create();
                break;
            case EDGE:
                driver = WebDriverManager.edgedriver().create();
                break;
            case IE:
                driver = WebDriverManager.iedriver().arch32().create();
                break;
            default:
                throw new RuntimeException("Browser name is not found");
        }
        return driver;
    }
}
