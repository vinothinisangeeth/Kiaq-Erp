package stepdefinitions;

import org.testng.Assert;

import driverFactory.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LogoutPage;

public class Logoutstepdefinition {
	LogoutPage logoutPage=new LogoutPage(DriverFactory.getDriver());
	
	@When("User clicks on the logout button")
	public void user_clicks_on_the_logout_button() {
	    logoutPage.clickLogout();
	}

	@Then("User should be redirected to the login page")
	public void user_should_be_redirected_to_the_login_page() {

    Assert.assertTrue(logoutPage.isLoginPageDisplayed(),"User was not redirect to the login page");
	}


}
