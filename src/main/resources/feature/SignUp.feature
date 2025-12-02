Feature: User Signup

  Scenario: Register User successfully
    Given I navigate to the Signup page
    When I enter a valid name and email address
    And I click the Signup button
    And I fill in the account details
    And I click the Create Account button
    Then I should see the account created message
