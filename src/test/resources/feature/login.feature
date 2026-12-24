Feature: Kiaq ERP Login

  Background:
    Given User is on the login page

  Scenario: Successful login with valid credentials
    When User enters email "partlytech@gmail.com"
    And User enters password "Partly@123"
    And User clicks on the login button
    Then User should be navigated to the dashboard page

  Scenario: Unsuccessful login with invalid credentials
    When User enters email "test@erp.com"
    And User enters password "Qwerty12@123"
    And User clicks on the login button
    Then User should see an invalid credential error message

  Scenario: Unsuccessful login with empty fields
    When User enters email ""
    And User enters password ""
    And User clicks on the login button
    Then User should see an invalid credential error message