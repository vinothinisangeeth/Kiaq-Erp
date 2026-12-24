Feature: Organization Module Verification

  Background:
   
    Given  user clicks on Organization menu
    Then user should be navigated to the Organization page

   Scenario: Verify Organization summary cards counts and active details
    Then Total Branch, Total Employees, and Total Departments cards should be visible
    And active branch count should not exceed total branch count
    And active employee count should not exceed total employee count
    And total departments count should be displayed with Separate Monitoring text

    Scenario: Verify Company Profile Edit and navigation back to Organization page
    When user clicks on Company Profile Edit button
    Then Edit Company Profile page should be displayed
    When user clicks on back arrow button
    Then user should be navigated back to the Organization page

   Scenario: Verify Overview and Branch List tabs navigation
    When user clicks on Overview tab
    Then Company Profile section should be displayed
    When user clicks on Branch List tab
    Then Branch List table should be displayed

  
  Scenario: Verify Branch search and row action icons in Branch List
    When user clicks on Branch List tab
    And user searches for branch "chennai"
    Then first row status should be displayed
    And edit and delete action icons should be visible for the row

  Scenario Outline: Verify pagination rows per page dropdown selection
    When user clicks on Branch List tab
    And user selects "<rowOption>" from the rows per page dropdown
    Then "<rowOption>" should be selected in the dropdown
    And  page indicator text should be displayed

    Examples:
      | rowOption |
      | Show 5 |
      | Show 10 |
      | Show 20 |
      | Show 50 |

   
   



