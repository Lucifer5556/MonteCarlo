Feature: Forgot Password

  Scenario: User attempts to reset password
    Given User launch the application
    And User clicks on login icon
    And User clicks on Forgot Password link
    When User enters registered email "jaysurwase5556@gmail.com"
    And User clicks on submit button
    Then Password reset confirmation message should be displayed
