Feature: Kiaq ERP Logout

  

  Scenario: Verify user can logout successfully from kiaq ERP
    Given  User is on the login page 
    When User enters email "partlytech@gmail.com"
    And User enters password "Partly@123"
    And User clicks on the login button
    Then User should be navigated to the dashboard page
    When User clicks on the logout button 
    Then User should be redirected to the login page