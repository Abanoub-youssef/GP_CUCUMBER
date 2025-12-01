package stepsdef;

import io.cucumber.java.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Hooks {

    public static  WebDriver webDriver;
    @Before
    public void Setup() {
        webDriver = new FirefoxDriver();
        webDriver.manage().window().maximize();
        webDriver.get("https://the-internet.herokuapp.com/");
    }

    @After

    public void closeBrowser() {
        webDriver.quit();
    }

    public static WebDriver getDriver() {
        return webDriver;
    }
}
