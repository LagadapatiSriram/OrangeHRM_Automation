@Login
Feature: Login Module

  Scenario: Login with valid username and password
    Given User launches OrangeHRM application
    When User enters valid username and password
    Then User should be logged in successfully

  Scenario: Login with invalid username
    Given User launches OrangeHRM application
    When User enters invalid username and valid password
    Then Error message should be displayed

  Scenario: Login with invalid password
    Given User launches OrangeHRM application
    When User enters valid username and invalid password
    Then Error message should be displayed

  Scenario: Login with blank credentials
    Given User launches OrangeHRM application
    When User enters blank username and blank password
    Then User should remain on login page

  Scenario: Verify all UI elements on Login page
    Given User launches OrangeHRM application
    Then Login page UI elements should be visible

  Scenario: Verify error message for invalid login
    Given User launches OrangeHRM application
    When User enters invalid username and invalid password
    Then Error message should be displayed
