package javaException;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

public class HandleException {
    FirefoxDriver driver;
    @Test
    public void TC_01() {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        sleepInSecond(5);
        driver.get("https://live.techpanda.org/");
        driver.findElement(By.xpath("//a[text()='Automation Testing']")).click();
    }

    private void sleepInSecond(long number) {
        try {
            Thread.sleep(number * 1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }
}
