Feature: Login functionality

  Scenario: Successful login with valid credentials
    Given User launches the application
    Then user click on login icon
    When User enters valid "jaysurwase5556@gmail.com" and "Test@123"
    And User clicks on the login button
    Then User should be logged in successfully

  Scenario: Login with invalid credentials
    Given User launches the application
    Then user click on login icon
    When User enters valid "wrong@example.com" and "wrongPassword"
    And User clicks on the login button
    Then Error message should be displayed

  