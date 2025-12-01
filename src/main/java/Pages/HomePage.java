package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Specific Module Links (Most Used)
    private By loginLink = By.linkText("Form Authentication");
    private By forgotPasswordLink = By.linkText("Forgot Password");

    // ------- Page Actions -------

    public LoginPage openLoginPage() {
        driver.findElement(loginLink).click();
        return new LoginPage(driver);
    }

    public ForgotPasswordPage openForgotPassword() {
        driver.findElement(forgotPasswordLink).click();
        return new ForgotPasswordPage(driver);
    }

}
