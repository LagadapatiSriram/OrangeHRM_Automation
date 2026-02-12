@ForgotPassword
Feature: Forgot Password Module

Scenario: Verify forgot password link navigation
  Given User launches OrangeHRM application
  When User clicks on forgot password link
  Then Reset password page should be displayed

Scenario: Reset password with valid username
  Given User launches OrangeHRM application
  When User clicks on forgot password link
  And User enters username "Admin" and submits reset request
  Then Reset password success message should be displayed

Scenario: Reset password with invalid username
  Given User launches OrangeHRM application
  When User resets password with username "InvalidUser"
  Then Reset password success message should be displayed

Scenario: Verify success message after reset
  Given User launches OrangeHRM application
  When User resets password with username "Admin"
  Then Reset password success message should be displayed
