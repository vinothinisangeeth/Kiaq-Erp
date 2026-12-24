package pages;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {
	 private WebDriver driver;
	    private WebDriverWait wait;
	    
	    // Constructor
	    public DashboardPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }
	        
	       
	   // Locators 
	        private By welcomeHeading=By.xpath("//h2[contains(text(),'Quick Analyze with AI')]/preceding::h1");
	        private By aiHeading=By.xpath("//div/h2[contains(text(),'Quick Analyze with AI')]");
	        private By startinsightbtn=By.xpath("//button[contains(.,'Start Insight')]");
	        private By dateRange=By.xpath("//button[contains(.,'Select Date Range')]");
	        private By fromDate = By.name("datefrom");
	        private By toDate = By.xpath("//label[normalize-space()='To']/following::input[@type='text'][1]");
	        private By doneBtn = By.xpath("//button[normalize-space()='Done']");
	        private By aiOcrHeader= By.xpath("//main//div[text()='AiOcr']");
	        private By totalRevenueCard=By.xpath("//div//h2[text()='Total Revenue']");
	        private By receivablesCard=By.xpath("//div//h2[text()='Receivables']");
	        private By paymentReceivedCard=By.xpath("//div//h2[text()='Payment Received']");
	        private By netProfitCard=By.xpath("//div//h2[text()='Net Profit']");
	        private By earningStatistic=By.xpath("//div//h3[text()='Earning Statistic']");
	        private By yearlyDropdown=By.xpath("//h3[text()='Earning Statistic']/parent::div/following-sibling::select");
	        private By ledgerHeading=By.xpath("//div//h3[text()='Ledger']");
	        private By revenueModuleHeading=By.xpath("//div//h3[text()='Revenue By Module']");
	        private By aiInsight=By.xpath("//h3[contains(.,'AI Insights')]");
	        private By viewAll=By.xpath("//h3[contains(.,'AI Insights')]/following::button[text()='View All'][1]");
	        private By recentTransaction=By.xpath("//div//h2[text()='Recent Transactions']");
	        private By transactionViewAll=By.xpath("//*[text()='Recent Transactions']/following::*[self::button]");
            private By transactionShowDropdown= By.xpath("//*[normalize-space()='Recent Activity']/preceding::select[1]");
            private By recentActivity=By.xpath("//div//h2[text()='Recent Transactions']");
            private By quickAccess=By.xpath("//div//h2[text()='Quick Access']");
            private By createUserBtn = By.xpath("//button[contains(.,'Create User')]");
            private By createInvoiceBtn = By.xpath("//button[contains(.,'Create Invoice')]");
            private By uploadOcrBtn = By.xpath("//button[contains(.,'Upload (OCR)')]");
            private By recordPaymentBtn = By.xpath("//button[contains(.,'Record Payment')]");
            
	        /*   public void handleAlert() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
				wait.until(ExpectedConditions.alertIsPresent());
				driver.switchTo().alert().accept();
	    }*/
	        
	        
	    //Actions-checking Headings
	        public boolean isHeadingsDisplayed() {
	        	try
	        	{
	        		boolean welcomeVisible=wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeHeading)).isDisplayed();
	        		boolean aiheadingVisible=wait.until(ExpectedConditions.visibilityOfElementLocated(aiHeading)).isDisplayed();
	        		return welcomeVisible && aiheadingVisible;
	        	}
	        	catch(Exception e) {
	        		return false;
	        	}
	                	
         }
	        
	        //date range
	    
	        public void enterDateRangeAndDone(String fromDateValue, String toDateValue) {

	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	            JavascriptExecutor js=(JavascriptExecutor) driver;

	            WebElement fromField = wait.until(ExpectedConditions.elementToBeClickable(fromDate));
	            fromField.clear();
	            fromField.sendKeys(fromDateValue);  
	            fromField.sendKeys(Keys.TAB);
	            System.out.println("From date: " + fromField.getAttribute("value"));
	            WebElement toField = wait.until(ExpectedConditions.elementToBeClickable(toDate));
	            js.executeScript("arguments[0].value=arguments[1];", toField,toDateValue);
	           // toField.sendKeys(toDateValue);       
	            System.out.println("To date: " + toField.getAttribute("value"));
	            wait.until(ExpectedConditions.elementToBeClickable(doneBtn)).click();
	        }
	            

	        public void clickDateRange()
	        {
	        	wait.until(ExpectedConditions.elementToBeClickable(dateRange)).click();
	        }
	        
	       //start insight
	        public void clickInsight()
	        {
	        	WebElement btn=driver.findElement(startinsightbtn);
	        	JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
	        	js.executeScript("arguments[0].click();",btn);
	        }
	        
	        //open AiOcrPage
	        public boolean isAiOcrPageDisplayed() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
				return wait.until(ExpectedConditions.visibilityOfElementLocated(aiOcrHeader)).isDisplayed() && driver.getCurrentUrl().contains("/ai_and_ocr");
	        	
	        }
	        
	        //Back to dashboard page
	        public void navigateBackToDashboard() {
	        	driver.navigate().back();
	        }
	        
	       //Financial card visible
	        public boolean areFinancialCardVisible() {
				boolean isTotalRevenue=wait.until(ExpectedConditions.visibilityOfElementLocated(totalRevenueCard)).isDisplayed();
				boolean isReceivaable=wait.until(ExpectedConditions.visibilityOfElementLocated(receivablesCard)).isDisplayed();
				boolean isPaymentReceived=wait.until(ExpectedConditions.visibilityOfElementLocated(paymentReceivedCard)).isDisplayed();
				boolean isNetProfit=wait.until(ExpectedConditions.visibilityOfElementLocated(netProfitCard)).isDisplayed();
				return isTotalRevenue && isReceivaable && isPaymentReceived && isNetProfit;
	        	
	        }
	        
	        public boolean isEarningStatisticVisible() {
	        	WebElement chartHeading=wait.until(ExpectedConditions.visibilityOfElementLocated(earningStatistic));
	        	JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", chartHeading);
	        	return chartHeading.isDisplayed() && driver.findElement(yearlyDropdown).isDisplayed();
	        }
	        

	        public void selectEariningsPeriod(String period) {
	        	WebElement dropdown=wait.until(ExpectedConditions.visibilityOfElementLocated(yearlyDropdown));
	        	JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", dropdown);
	        	Select select =new Select(dropdown);
	        	select.selectByVisibleText(period);
	        	        	
	        }
	        
	        
	        public String getSelectedEarningsPeriod() {
	        	Select select=new Select(driver.findElement(yearlyDropdown));
	        	return select.getFirstSelectedOption().getText();
	        }
	        
	        public boolean isMiddleWidgetsVisible() {
	        	WebElement ledger=wait.until(ExpectedConditions.visibilityOfElementLocated(ledgerHeading));
	        	JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", ledger);
	        	
	        	boolean isLedgerVisible=ledger.isDisplayed();
	        	boolean isRevenueVisible=driver.findElement(revenueModuleHeading).isDisplayed();
	        	boolean isAiInsightsVisible=driver.findElement(aiInsight).isDisplayed();
				return isLedgerVisible && isRevenueVisible && isAiInsightsVisible ;
	        }
	        public void clickInsightViewAll()
	        {
	        	WebElement btn=driver.findElement(viewAll);
	        	JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
	        	js.executeScript("arguments[0].click();",btn);
	        }
	        public boolean isRecentTransaction() {
	        	WebElement recentTrans=wait.until(ExpectedConditions.visibilityOfElementLocated(recentTransaction));
	        	JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", recentTrans);
	        	return recentTrans.isDisplayed();
	        }
	        public void clickTransactionViewAll()
	        {
	        	WebElement btn=driver.findElement(transactionViewAll);
	        	JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
	        	js.executeScript("arguments[0].click();",btn);
	        }
	        
	      //open payment page
	        public boolean isPaymentPageDisplayed() {
	        	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
				return wait.until(ExpectedConditions.urlContains("payment"));
	        }
	        
	        public void selectTransactionPage(String showOption) {
	        	WebElement dropdown=wait.until(ExpectedConditions.visibilityOfElementLocated(transactionShowDropdown));
	        	JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", dropdown);
	        	Select select =new Select(dropdown);
	        	select.selectByVisibleText(showOption);
	        }
	        
	        
	        public String getSelectedTransactionPage() {
	        	Select select=new Select(driver.findElement(transactionShowDropdown));
	        	return select.getFirstSelectedOption().getText();
	        } 
	        
	       	 public boolean isTransactionPaginationDisplayed() {
	       		 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	       		 WebElement dropdown=wait.until(ExpectedConditions.visibilityOfElementLocated(transactionShowDropdown));
	       		JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", dropdown);
	       		 return dropdown.isDisplayed();
	       	 }
	       	 
	       	 public boolean isRecentActivityVisible() {
	       		 WebElement heading=wait.until(ExpectedConditions.visibilityOfElementLocated(recentActivity));
	       		JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", heading);
	        	boolean isHeadingShown=heading.isDisplayed();
	        	return isHeadingShown; 
	       	 }
	       	 
	       	 public boolean isQuickAccessvisible() {
	       		 WebElement heading=wait.until(ExpectedConditions.visibilityOfElementLocated(quickAccess));
	       		JavascriptExecutor js=(JavascriptExecutor) driver;
	        	js.executeScript("arguments[0].scrollIntoView({block:'center'});", heading);
	        	return heading.isDisplayed();
	       	 }	
	       	 
	       	 public boolean verifyAllQuickAccessCards() {
	             By[] buttons = {createUserBtn, createInvoiceBtn, uploadOcrBtn, recordPaymentBtn};
	             JavascriptExecutor js = (JavascriptExecutor) driver;

	             for (By locator : buttons) {
	                 WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	                 js.executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
	                 js.executeScript("arguments[0].click();", btn);

	                 boolean redirected = wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/dashboard")));
	                 System.out.println("Redirected to:"+ driver.getCurrentUrl());
	                 if (!redirected) {
	                     return false;
	                 }
	                 navigateBackToDashboard();
	             }
	             return true;
	         }
	       	 
	       	 
	        
	        
	        
	        
	        
	       
}
