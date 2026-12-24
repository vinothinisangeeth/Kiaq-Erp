package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import driverFactory.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashboardPage;


public class Dashboardstepdefinition {
	private WebDriver driver;
    private DashboardPage dashboardPage=new DashboardPage(DriverFactory.getDriver());
    
    @Then("User should see the welcome greeting quick Analyze with AI card")
    public void user_should_see_the_welcome_greeting_quick_analyze_with_ai_card() {
    	Assert.assertTrue(dashboardPage.isHeadingsDisplayed(), "Welcome heading anf Quick Analyze with AI heading not displayed");
     }
    @When("User click on select date range button")
    public void user_click_on_select_date_range_button() {
        dashboardPage.clickDateRange();
    }


    @When("User selects from date {string} and to date {string} and clicks done")
    public void user_selects_from_date_and_to_date_and_clicks_done(String fromDate, String toDate) {
       dashboardPage.enterDateRangeAndDone(fromDate, toDate);
    }

    @When("User clicks on start insight button")
    public void user_clicks_on_start_insight_button() {
        dashboardPage.clickInsight();
        
    }
    @Then("User should be navigated to the AiOcr page")
    public void user_should_be_navigated_to_the_ai_ocr_page() {
       Assert.assertTrue(dashboardPage.isAiOcrPageDisplayed(),"AiOcr page doesnt open after clicking start insight");
    }

    @When("User should be navigates back to the dashboard page")
    public void user_should_be_navigates_back_to_the_dashboard_page() {
       dashboardPage.navigateBackToDashboard();
    }
    @Then("User should see all four financial summary cards")
    public void user_should_see_all_four_financial_summary_cards() {
        Assert.assertTrue(dashboardPage.areFinancialCardVisible(), "Financial summary cards are missing");
    }

    @Then("User should see the Earning Statistic summary cards")
    public void user_should_see_the_earning_statistic_summary_cards() {
    	Assert.assertTrue(dashboardPage.isEarningStatisticVisible(), "Earining statistic summary cards is missing");
    }

    @When("User selects {string} from the Earning Statistic dropdown")
    public void user_selects_from_the_earning_statistic_dropdown(String period) {
    dashboardPage.selectEariningsPeriod(period);
    }

    @Then("the Earning Statistic filter should show {string}")
    public void the_earning_statistic_filter_should_show(String expectedPeriod) {
       Assert.assertEquals(dashboardPage.getSelectedEarningsPeriod(), expectedPeriod,"Dropdown value did not change to"+expectedPeriod);

    }
    @Then("User should see Ledger,Revenue by module and AI Insights sections")
    public void user_should_see_ledger_revenue_by_module_and_ai_insights_sections() {
    	Assert.assertTrue(dashboardPage.isMiddleWidgetsVisible(), "Ledger,Revenue by module and AI Insights sections are missing");     
    }

    @When("User clicks on view all in AI Insights")
    public void user_clicks_on_view_all_in_ai_insights() {
        dashboardPage.clickInsightViewAll();
        
    }

    @Then("User should see Recent Transactions section")
    public void user_should_see_recent_transactions_section() {
    	Assert.assertTrue(dashboardPage.isRecentTransaction(), "Recent Transactions section is missing");

        
    }

    @When("User clicks on view all in Recent Transactions section")
    public void user_clicks_on_view_all_in_recent_transactions_section() {
        dashboardPage.clickTransactionViewAll();
        
    }

    @Then("User should be navigated to the payment page")
    public void user_should_be_navigated_to_the_payment_page() {
    	Assert.assertTrue(dashboardPage.isPaymentPageDisplayed(), "Earining statistic summary cards is missing"); 
    }
    
    @When("User should see Recent Transactions section pagination controls")
    public void user_should_see_recent_transactions_section_pagination_controls() {
    	Assert.assertTrue(dashboardPage.isTransactionPaginationDisplayed(), "Transactions section pagination information is missing"); 
    }

    @When("User selects {string} from Recent Transactions section pagination dropdown")
    public void user_selects_from_recent_transactions_section_pagination_dropdown(String showOption) {
       dashboardPage.selectTransactionPage(showOption);
    }

    @Then("the Recent Transactions pagination dropdown should show {string}")
    public void the_recent_transactions_pagination_dropdown_should_show(String expectedPage) {
    	Assert.assertEquals(dashboardPage.getSelectedTransactionPage(), expectedPage,"Dropdown value did not change to"+expectedPage);

    }
    @Then("User should see Recent activity section")
    public void user_should_see_recent_activity_section() {
       dashboardPage.isRecentActivityVisible();
    }
    @Then("User should see all four Quick Access cards and navigate to their respective pages")
    public void user_should_see_all_four_quick_access_cards_and_navigate_to_their_respective_pages() {
        Assert.assertTrue(dashboardPage.verifyAllQuickAccessCards(),
            "One or more Quick Access cards did not redirect!");
    }








}
