package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import driverFactory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.FileReader;

public class Loginstepdefinition {

    private WebDriver driver;
    private LoginPage loginPage;

    @Given("User is on the login page")
    public void user_is_on_the_login_page() {
    	driver = DriverFactory.getDriver();
    	loginPage = new LoginPage(driver);
        driver.get(FileReader.get("url"));
    }

    @When("User enters email {string}")
    public void user_enters_email(String email) {
        loginPage.enterEmail(email);
    }

    @And("User enters password {string}")
    public void user_enters_password(String password) {
        loginPage.enterPassword(password);
    }

    @And("User clicks on the login button")
    public void user_clicks_on_the_login_button() {
        loginPage.clicklogin();
    }

    @Then("User should be navigated to the dashboard page")
    public void user_should_be_navigated_to_the_dashboard_page() {
        Assert.assertTrue(loginPage.isNavigatedToDashboard(), "User was not navigated to the dashboard page!");
    }

    @Then("User should see an invalid credential error message")
    public void user_should_see_an_invalid_credential_error_message() {
    	boolean errorShown=loginPage.isErrorDisplayed()|| loginPage.isEmptyFieldErrorDisplayed();
        Assert.assertTrue(errorShown, "Error message was not displayed!");
    }
}


