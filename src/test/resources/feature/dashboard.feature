Feature: Kiaq ERP Dashboard

  Background:
    Given User is on the login page
    When User enters email "partlytech@gmail.com"
    And User enters password "Partly@123"
    And User clicks on the login button
    Then User should be navigated to the dashboard page
    
    Scenario:Verify welcome card,select date range and start Insight button
    Then User should see the welcome greeting quick Analyze with AI card
    When User click on select date range button
    And User selects from date "2026-12-01" and to date "2026-12-10" and clicks done
    And User clicks on start insight button
    Then User should be navigated to the AiOcr page
    When User should be navigates back to the dashboard page
    Then User should see the welcome greeting quick Analyze with AI card
    Then User should see all four financial summary cards
    And User should see the Earning Statistic summary cards
    When  User selects "Monthly" from the Earning Statistic dropdown
    Then the Earning Statistic filter should show "Monthly"
    And User should see Ledger,Revenue by module and AI Insights sections
    When User clicks on view all in AI Insights 
    Then User should be navigated to the AiOcr page
    When User should be navigates back to the dashboard page 
    Then User should see Recent Transactions section 
    When User clicks on view all in Recent Transactions section 
    Then User should be navigated to the payment page 
    When User should be navigates back to the dashboard page
    And User should see Recent Transactions section pagination controls 
    When User selects "Show 50" from Recent Transactions section pagination dropdown 
    Then the Recent Transactions pagination dropdown should show "Show 50"
    Then User should see Recent activity section 
    Then User should see all four Quick Access cards and navigate to their respective pages
    


    