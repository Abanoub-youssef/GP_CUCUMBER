package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;

    // Constructor with PageFactory
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    // Locators
    @FindBy(css = "a[href='/contact_us']")
    public WebElement contactUSButton;

    @FindBy(css = "a[href='/login']")
    public WebElement signupLoginButton;

    // ------- Page Actions -------

    public ContactUsPage openContactUS() {
        contactUSButton.click();
        return new ContactUsPage(driver);
    }

    public SignupPage openSignup() {
        signupLoginButton.click();
        return new SignupPage(driver);
    }
}
