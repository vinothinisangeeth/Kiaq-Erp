
package stepdefinitions;

import org.testng.Assert;

import driverFactory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.OrganizationPage;
import utils.FileReader;

public class OrganizationStepDefinition {

    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    OrganizationPage orgPage = new OrganizationPage(DriverFactory.getDriver());

    // background

    @Given("user clicks on Organization menu")
    public void user_clicks_on_organization_menu() {
        orgPage.clickOrganizationMenu();
    }

    @Then("user should be navigated to the Organization page")
    public void user_should_be_navigated_to_the_organization_page() {
        Assert.assertTrue(orgPage.isOrganizationPageDisplayed(), 
            "User is not navigated to Organization page!");
    }

    // cards
    @Then("Total Branch, Total Employees, and Total Departments cards should be visible")
    public void summary_cards_should_be_visible() {
        Assert.assertTrue(orgPage.isSummaryCardDisplayed(), 
            "One or more summary cards are not visible!");
    }

    @Then("active branch count should not exceed total branch count")
    public void verify_branch_counts() {
        int totalBranch = orgPage.getTotalBranchCount();
        int activeBranch = orgPage.getActiveBranchCount();
        System.out.println("Total Branch: " + totalBranch + ", Active Branch: " + activeBranch);
        Assert.assertTrue(activeBranch <= totalBranch, 
            "Active branch count exceeds total branch count!");
    }

    @Then("active employee count should not exceed total employee count")
    public void verify_employee_counts() {
        int totalEmp = orgPage.getTotalEmpCount();
        int activeEmp = orgPage.getActiveEmpCount();
        System.out.println("Total Employees: " + totalEmp + ", Active Employees: " + activeEmp);
        Assert.assertTrue(activeEmp <= totalEmp, 
            "Active employee count exceeds total employee count!");
    }

    @Then("total departments count should be displayed with Separate Monitoring text")
    public void verify_department_card() {
        int totalDept = orgPage.getTotalDepCount();
        System.out.println("Total Departments: " + totalDept);
        Assert.assertTrue(totalDept >= 0 && orgPage.isSeparateMonitoringDisplay(), 
            "Department count or Separate Monitoring text is missing!");
    }

    // company profile
    @When("user clicks on Company Profile Edit button")
    public void user_clicks_on_company_profile_edit_button() {
        orgPage.clickEditIcon();
    }

    @Then("Edit Company Profile page should be displayed")
    public void edit_company_profile_page_should_be_displayed() {
        Assert.assertTrue(orgPage.isEditCompanyProfile(), 
            "Edit Company Profile page is not displayed!");
    }

    @When("user clicks on back arrow button")
    public void user_clicks_on_back_arrow_button() {
        orgPage.backOrganization();
    }

    @Then("user should be navigated back to the Organization page")
    public void user_should_be_navigated_back_to_the_organization_page() {
        Assert.assertTrue(orgPage.isOrganizationPageDisplayed(), 
            "Did not navigate back to Organization page!");
    }

    //tab
    @When("user clicks on Overview tab")
    public void user_clicks_on_overview_tab() {
        orgPage.clickOverviewTab();
    }

    @Then("Company Profile section should be displayed")
    public void company_profile_section_should_be_displayed() {
        Assert.assertTrue(orgPage.isCompanyProfile(), 
            "Company Profile section is not displayed!");
    }

    @When("user clicks on Branch List tab")
    public void user_clicks_on_branch_list_tab() {
        orgPage.clickBranchListTab();
    }

    @Then("Branch List table should be displayed")
    public void branch_list_table_should_be_displayed() {
        Assert.assertTrue(orgPage.getTableRowCount() > 0, 
            "Branch List table rows are not displayed!");
    }

    // search branch
    @When("user searches for branch {string}")
    public void user_searches_for_branch(String branchName) {
        orgPage.searchBranch(branchName);
    }

    @Then("first row status should be displayed")
    public void first_row_status_should_be_displayed() {
        String statusText = orgPage.getFirstRowStatus();
        Assert.assertFalse(statusText.isEmpty(), "Branch status is empty!");
    }

    @Then("edit and delete action icons should be visible for the row")
    public void edit_and_delete_action_icons_should_be_visible() {
        Assert.assertTrue(orgPage.areActionIconsDisplayed(), 
            "Edit or Delete action icons are missing!");
    }

    // table
    @When("user selects {string} from the rows per page dropdown")
    public void user_selects_from_the_rows_per_page_dropdown(String rowOption) {
        orgPage.selectRowPerPage(rowOption);
    }

    @Then("{string} should be selected in the dropdown")
    public void should_be_selected_in_the_dropdown(String expectedOption) {
        Assert.assertEquals(orgPage.getSelectedRowsOption(), expectedOption);
    }

    @Then("page indicator text should be displayed")
    public void page_indicator_text_should_be_displayed() {
        String indicator = orgPage.getPageIndicator();
        Assert.assertTrue(indicator.contains("Page") && indicator.contains("of"), 
            "Page indicator text is invalid: " + indicator);
    }
}