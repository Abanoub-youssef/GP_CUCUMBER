Feature: Forgot Password functionality

  Scenario: Retrieve password with valid email
    Given I am on the forgot password page
    When I enter email "test@example.com"
    And I click retrieve password button
    Then I should see confirmation message
