@RequiresLogin
Feature: My Info Module
Validate My Info functionalities in OrangeHRM

Scenario: Verify My Info page access
    When User clicks on My Info menu
    Then My Info page should be displayed

  Scenario: Update personal details
    When User clicks on My Info menu
    And User updates personal details
    Then Personal details should be updated successfully

  Scenario: Update contact details
    When User clicks on My Info menu
    And User updates contact details
    Then Contact details should be updated successfully

  Scenario: Save and verify updated information
    When User clicks on My Info menu
    And User updates personal details
    And User updates contact details
    Then Updated information should be saved successfully