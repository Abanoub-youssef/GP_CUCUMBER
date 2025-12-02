package stepsdef;

import Pages.ContactUsPage;
import Pages.HomePage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class ContactUsSteps {
//
    WebDriver driver;
    HomePage homePage;
    ContactUsPage contactUsPage;

    @Given("I navigate to the Contact Us page")
    public void i_am_on_the_homepage_and_i_will_navigate_to_the_contact_us_page() {
        driver = Hooks.getDriver();
        homePage = new HomePage(driver);
        contactUsPage = homePage.openContactUS();
    }

    @When("I fill the contact form with:")
    public void i_fill_the_contact_form_with(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

        String name = data.get(0).get("name");
        String email = data.get(0).get("email");
        String subject = data.get(0).get("subject");
        String message = data.get(0).get("message");

        contactUsPage.fillContactForm(name, email, subject, message);
    }

    @When("I submit the form")
    public void i_submit_the_form() {
        contactUsPage.submitForm();
    }

    @Then("I should see a success message")
    public void i_should_see_a_success_message() {
        Assert.assertTrue(contactUsPage.getSuccessMessage().contains("Success"),
                "Success message not shown!");
    }

    @Then("I should see an email validation error")
    public void i_should_see_an_email_validation_error() {
        String alertText = contactUsPage.captureAlertText();
        if (alertText.isEmpty()) {
            alertText = contactUsPage.getEmailValidationMessage();
        }
        Assert.assertTrue(
                alertText.toLowerCase().contains("valid") || alertText.toLowerCase().contains("part")
                        || alertText.toLowerCase().contains("@") ||
                        alertText.toLowerCase().contains("enter an email"),
                "Expected email validation error, but got: " + alertText);
    }
}
