
package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators 
    private By emailField = By.xpath("//*[@aria-hidden='false']//input[@name='email']");
    private By passwordField = By.xpath("//*[@aria-hidden='false']//input[@name='password']");
    private By loginButton = By.xpath("//*[@aria-hidden='false']//button[@type='submit']");
    private By errormsg = By.xpath("//*[contains(text(),'user not found') or contains(text(),'Invalid')]");
    private By emptyErrormsg = By.xpath("//*[contains(text(),'cannot be empty')]");

    //  Enter Email
    public void enterEmail(String email) {
        WebElement emailBox = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        emailBox.clear();
        emailBox.sendKeys(email);
    }

    //  Enter Password
    public void enterPassword(String password) {
        WebElement passBox = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passBox.clear();
        passBox.sendKeys(password);
    }

    //  Click Login Button
    public void clicklogin() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        button.click();
    }

    //Valid login
    public boolean isNavigatedToDashboard() {
        WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            return longWait.until(ExpectedConditions.urlContains("/dashboard"));
        } catch (Exception e) {
            return false;
        }
    }

    // Invalid login 
    public boolean isErrorDisplayed() {
        try {
            wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(errormsg),
            		ExpectedConditions.visibilityOfElementLocated(emptyErrormsg)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    //  Empty fields 
    public boolean isEmptyFieldErrorDisplayed() {
        try {
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(emptyErrormsg));
            return error.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

