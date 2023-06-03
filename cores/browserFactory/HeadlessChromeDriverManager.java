package browserFactory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessChromeDriverManager implements BrowserFactory{
    WebDriver driver;
    @Override
    public WebDriver getBrowserDriver() {
        ChromeOptions chromeHeadOptions = new ChromeOptions();
        chromeHeadOptions.addArguments("--headless");
        chromeHeadOptions.addArguments("window-size=1920x1080");
        driver = WebDriverManager.chromedriver().capabilities(chromeHeadOptions).create();
        return driver;
    }
}
