@RequiresLogin
Feature: Admin Module

  Scenario: Verify Admin page access after login
    Given User logs into OrangeHRM
    When User navigates to Admin module
    Then Admin page should be displayed

  Scenario: Search user by username
    Given User logs into OrangeHRM
    When User navigates to Admin module
    And User initiates search user flow
    Then Admin page should be displayed

  Scenario: Add a new user with valid details
    Given User logs into OrangeHRM
    When User navigates to Admin module
    And User initiates add user flow
    Then Admin page should be displayed

  Scenario: Edit existing user details
    Given User logs into OrangeHRM
    When User navigates to Admin module
    And User initiates edit user flow
    Then Admin page should be displayed

  Scenario: Delete an existing user
    Given User logs into OrangeHRM
    When User navigates to Admin module
    And User initiates delete user flow
    Then Admin page should be displayed