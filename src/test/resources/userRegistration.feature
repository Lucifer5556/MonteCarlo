Feature: User Registration

  Scenario: Register with valid details
    Given user launches the application
    When user clicks on login icon
    And user navigates to Sign Up
    And user enters valid registration details
    Then account should be created successfully
