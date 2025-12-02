package stepsdef;

import Pages.AccountCreatedPage;
import Pages.AccountInformationPage;
import Pages.HomePage;
import Pages.SignupPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class SignUpSteps {

    WebDriver driver;
    HomePage homePage;
    SignupPage signupPage;
    AccountInformationPage accountInformationPage;
    AccountCreatedPage accountCreatedPage;

    @Given("I navigate to the Signup page")
    public void i_navigate_to_the_signup_page() {
        driver = Hooks.getDriver();
        homePage = new HomePage(driver);
        signupPage = homePage.openSignup();
    }

    @When("I enter a valid name and email address")
    public void i_enter_a_valid_name_and_email_address() {
        // Using a timestamp to ensure unique email for each run
        String timestamp = String.valueOf(System.currentTimeMillis());
        signupPage.fillSignupForm("Test User", "test" + timestamp + "@example.com");
    }

    @When("I click the Signup button")
    public void i_click_the_signup_button() {
        signupPage.clickSignup();
        accountInformationPage = new AccountInformationPage(driver);
    }

    @When("I fill in the account details")
    public void i_fill_in_the_account_details() {
        accountInformationPage.fillAccountInfo();
    }

    @When("I click the Create Account button")
    public void i_click_the_create_account_button() {
        accountInformationPage.clickCreateAccount();
        accountCreatedPage = new AccountCreatedPage(driver);
    }

    @Then("I should see the account created message")
    public void i_should_see_the_account_created_message() {
        String message = accountCreatedPage.getMessage();
        Assert.assertEquals(message, "ACCOUNT CREATED!", "Account created message mismatch");
    }
}
