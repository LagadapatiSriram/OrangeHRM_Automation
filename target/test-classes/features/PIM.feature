@RequiresLogin
Feature: PIM Module

  @RequiresLogin
  Scenario: Add a new employee with profile picture
    When User navigates to PIM page
    And User clicks on Add Employee
    And User enters employee first name "Rajesh" and last name "Sharma"
    And User uploads employee profile picture
    And User saves the employee details
    Then Employee should be added successfully

  @RequiresLogin
  Scenario: Search for an employee
    When User navigates to PIM page
    And User searches employee by employee ID
    Then Employee record should be displayed

  @RequiresLogin
  Scenario: Edit employee details
    When User navigates to PIM page
    And User searches employee by employee ID
    And User edits employee personal details
    Then Employee details should be updated successfully

  @RequiresLogin
  Scenario: Delete an employee
    When User navigates to PIM page
    And User searches employee by employee ID
    And User deletes the employee record
    Then Employee record should be deleted successfully