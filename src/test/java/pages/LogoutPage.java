package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {
	 private WebDriver driver;
	    private WebDriverWait wait;

	    // Constructor
	    public LogoutPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        
	    }
	        //Locators
	    private By sidebarLogout = By.xpath("//aside//button[contains(.,'Logout')]");
	    
	        
	        //Action
	        
	    public void clickLogout() {
	        
	        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(sidebarLogout));
	        btn.click();

	       
	    }
	        
	        public boolean isLoginPageDisplayed() {
	        	return wait.until(ExpectedConditions.urlContains("/login"));
	        }
}

