@RequiresLogin
Feature: Logout Module
  Validate logout functionality of OrangeHRM

  Scenario: Verify logout functionality
    When User clicks on user profile menu
    And User clicks on Logout
    Then User should be logged out successfully

  Scenario: Verify session termination after logout
    When User clicks on user profile menu
    And User clicks on Logout
    Then Login page should be displayed
