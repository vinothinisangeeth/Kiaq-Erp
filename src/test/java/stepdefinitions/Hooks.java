package stepdefinitions;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


import driverFactory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.FileReader;
import pages.LoginPage;
public class Hooks {

	private static boolean isLoggedIn=false;
@Before
public void setUp()
{
	if(DriverFactory.getDriver()==null) {
	DriverFactory.initializeDriver();
	}
	WebDriver driver=DriverFactory.getDriver();
	String currentUrl=driver.getCurrentUrl();
	if(currentUrl==null ||currentUrl.contains("data:,")|| currentUrl.contains("/login")){
	driver.get(FileReader.get("url"));
	 LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    loginPage.enterEmail(FileReader.get("email"));
    loginPage.enterPassword(FileReader.get("password"));
    loginPage.clicklogin();
    isLoggedIn=true;
}
}


@After
public void tearDown(Scenario scenario) {

	WebDriver driver = DriverFactory.getDriver();

	try {
		if (scenario.isFailed() && driver != null) {

			// Capture screenshot
			byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

//				Attach the screenshot to html reprt
			scenario.attach(screenshot, "image/png", "Failure Screenshot");


		}

	} catch (Exception e) {
		System.err.println("Failed to capture or attach screenshot: " + e.getMessage());
	}
}
@AfterAll
public static void before_or_after_all() {
		DriverFactory.quitDriver();
		isLoggedIn=false;
	}
}
