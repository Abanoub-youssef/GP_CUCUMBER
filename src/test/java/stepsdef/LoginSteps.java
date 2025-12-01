package stepsdef;

import Pages.HomePage;
import Pages.LoginPage;
import Pages.SecureAreaPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {
    WebDriver driver = Hooks.getDriver();
    HomePage homePage = new HomePage(driver);
    LoginPage loginPage ;
    SecureAreaPage secureAreaPage;

    @Given("user open home page and click on forum authentication")
    public void user_open_home_page_and_click_on_forum_authentication() {
        loginPage = homePage.openLoginPage();
    }

    @When("user enter valid username and password press on login button")
    public void userEnterValidUsernameAndPasswordPressOnLoginButton() {
        loginPage.enterUsername("tomsmith");
        loginPage.enterPassword("SuperSecretPassword!");
        secureAreaPage = loginPage.clickLogin();
    }


    @Then("secure area page opens successfully and success message appears")
    public void secureAreaPageOpensSuccessfullyAndSuccessMessageAppears() {
       String actualResult = secureAreaPage.getSuccessMessage();
       String expectedResult = "you logged into a secure area!";
        Assert.assertTrue(actualResult.contains(expectedResult));
    }
}
