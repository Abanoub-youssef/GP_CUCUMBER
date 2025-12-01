package stepsdef;

import Pages.HomePage;
import Pages.ForgotPasswordPage;
import Pages.SecureAreaPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ForgotPasswordSteps {

    WebDriver driver = Hooks.getDriver();
    HomePage homePage = new HomePage(driver);
    SecureAreaPage secureAreaPage;
    ForgotPasswordPage forgotPasswordPage;

    @Given("I am on the forgot password page")
    public void i_am_on_forgot_password_page() {
        forgotPasswordPage = homePage.openForgotPassword();
    }

    @When("I enter email {string}")
    public void i_enter_email(String email) {
        forgotPasswordPage.enterEmail(email);
    }

    @When("I click retrieve password button")
    public void i_click_retrieve_password_button() {
        forgotPasswordPage.clickRetrievePassword();
    }

    @Then("I should see confirmation message")
    public void i_should_see_confirmation_message() {
        Assert.assertTrue(
                forgotPasswordPage.getConfirmationMessage().contains("Internal Server Error")
        );
    }
}
