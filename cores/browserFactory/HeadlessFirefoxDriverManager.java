package browserFactory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class HeadlessFirefoxDriverManager implements BrowserFactory{
    WebDriver driver;
    @Override
    public WebDriver getBrowserDriver() {
        FirefoxOptions firefoxHeadOptions = new FirefoxOptions();
        firefoxHeadOptions.addArguments("--headless");
        firefoxHeadOptions.addArguments("window-size=1920x1080");
        driver = WebDriverManager.chromedriver().capabilities(firefoxHeadOptions).create();
        return driver;
    }
}
