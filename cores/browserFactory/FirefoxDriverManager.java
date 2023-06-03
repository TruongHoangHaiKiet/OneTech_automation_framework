package browserFactory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;

public class FirefoxDriverManager implements BrowserFactory {
    WebDriver driver;
    @Override
    public WebDriver getBrowserDriver() {
        driver = WebDriverManager.firefoxdriver().create();
        return driver;
    }
}
