package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class OrganizationPage extends BaseClass {
	 private WebDriver driver;
	    private WebDriverWait wait;
	    
	    // Constructor
	    public OrganizationPage(WebDriver driver) {
	       super(driver);
	    }
	    
	    //Locators
	    
	    private By organizationMenu=By.xpath("//a[@href='/organization']");
	    private By organizationHeading=By.xpath("//h1[contains(text(),'  Organization  ')]");
	    //summary card
	    
	    private By totalBranch=By.xpath("//div//span[contains(text(),'Total Branch')]");
	    private By totalBranchCount=By.xpath("//div//span[contains(text(),'Total Branch')]/following-sibling::*[1]");
	    private By activeBranchCount=By.xpath("//div//span[contains(text(),'Total Branch')]/following-sibling::*[2]");
	    private By totalEmployee=By.xpath("//div//span[contains(text(),'Total Employees')]");
	    private By totalEmployeeCount=By.xpath("//div//span[contains(text(),'Total Employees')]/following-sibling::*[1]");
	    private By activeEmployeeCount=By.xpath("//div//span[contains(text(),'Total Employees')]/following-sibling::*[2]");
	    private By totalDepartments=By.xpath("//div//span[contains(text(),'Total Departments')]");
	    private By totalDepartmentsCount=By.xpath("//div//span[contains(text(),'Total Departments')]/following-sibling::*[1]");
	    private By separateMonitoringText=By.xpath("//div//span[contains(text(),'Total Departments')]/following-sibling::*[2]");
	    
		 //company profile  
	    private By editIcon=By.xpath("//button[contains(.,'Edit')]");
	    private By editCompanyProfile=By.xpath("//h2[contains(text(),'Edit Company Profile ')]");
	    private By backArrowBtn=By.xpath("//h2[contains(text(),'Edit Company Profile ')]/preceding-sibling::*[1]");
	    //tabs
	    private By overviewTab=By.xpath("//div[contains(text(),'Overview')]");
	    private By branchList=By.xpath("//div[contains(text(),'Branch List')]");
	    private By companyProfile=By.xpath("//div/h2[contains(text(),' Company Profile ')]");
	    //table
	    private By searchOption=By.xpath("//input[contains(@placeholder,'Search by branch name or city....')]");
	    private By status=By.xpath("//tbody/tr[1]/td[6]");
	    private By rowEditIcon=By.xpath("//tbody/tr[1]/td[7]//*[1]");
	    private By rowDeleteIcon=By.xpath("//tbody/tr[1]/td[7]//*[2]");
	    private By nextPageBtn=By.xpath("//button[contains(text(),'Next')]");
	    private By prevPageBtn=By.xpath("//button[contains(text(),'Prev')]");
	    private By showDropdown=By.xpath("//select[option[@value='5']]");
	    private By tableRows=By.xpath("//tbody/tr");
	    private By pageIndicator=By.xpath("//select/preceding-sibling::div[contains(.,'Page')]");
	    
	    //Action
	    public void clickOrganizationMenu() {
	        click(organizationMenu);
	    }

	    public boolean isOrganizationPageDisplayed() {
	        return waitForUrlContains("/organization") && isDisplayed(organizationHeading);
	    }

	    //cards visiblity
	    public boolean isSummaryCardDisplayed() {
	        return isDisplayed(totalBranch) && isDisplayed(totalEmployee) && isDisplayed(totalDepartments);   
	    }
	    
	    //Branch count
	    public int getTotalBranchCount() {
	    	return Integer.parseInt(getText(totalBranchCount));   	
	    }
	    
	    public int getActiveBranchCount() {
	    	String count=(getText(activeBranchCount));
	    	return Integer.parseInt(count.split(" ")[0]);
	    }
	    
	    //Employee count
	  
	    public int getTotalEmpCount() {
	    	return Integer.parseInt(getText(totalEmployeeCount));   	
	    }
	    
	    public int getActiveEmpCount() {
	    	String count=(getText(activeEmployeeCount));
	    	return Integer.parseInt(count.split(" ")[0]);
	    }
	    
	    //Department count
	    		  
	    public int getTotalDepCount() {
	    	return Integer.parseInt(getText(totalDepartmentsCount));   	
	    }
	    
	    public boolean isSeparateMonitoringDisplay() {
	    	return getText(separateMonitoringText).contains("Separate Monitoring");
	    }
	    
	    
	    
	    
	    public void clickEditIcon() {
	    	click(editIcon);
	    }
	    public boolean isEditCompanyProfile() {
	        return isDisplayed(editCompanyProfile);
	    }
	    
	    public void backOrganization() {
	    	click(backArrowBtn);
	    }
	    
	    public int getTableRowCount() {
	    	return waitForAllElementsVisible(tableRows).size();
	    }

	    public void clickOverviewTab() {
	        click(overviewTab);
	    }
	    public boolean isCompanyProfile() {
	        return isDisplayed(companyProfile);
	    }

	    public void clickBranchListTab() {
	        click(branchList);
	    }

	    public void searchBranch(String branchOrCity) {
	        enterText(searchOption, branchOrCity);
	    }

	    public String getFirstRowStatus() {
	        return getText(status);
	    }

	    public boolean areActionIconsDisplayed() {
	        return isDisplayed(rowEditIcon) && isDisplayed(rowDeleteIcon);
	    }

	    public void clickNextPage() {
	        click(nextPageBtn);
	    }

	    public void clickPrevPage() {
	        click(prevPageBtn);
	    }
	    
	    public void selectRowPerPage(String optionText) {
	    	selectByVisibleText(showDropdown,optionText);
	    }
	    
	    public String getSelectedRowsOption() {
	    	Select select=new Select(waitForVisibility(showDropdown));
	    	return select.getFirstSelectedOption().getText().trim();
	    	
	    }
	    
	    public String getPageIndicator() {
	    	return getText(pageIndicator);
	    }
	}
  