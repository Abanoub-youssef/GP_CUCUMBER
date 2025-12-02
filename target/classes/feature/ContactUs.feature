Feature: Contact Us Form

  Scenario: Submit contact form successfully
    Given I navigate to the Contact Us page
    When I fill the contact form with:
      | name          | email                     | subject       | message               |
      | Abanoub Youssef | abanoub@example.com       | Test Subject  | This is a test message. |
    And I submit the form
    Then I should see a success message

  Scenario: Submit contact form with invalid email
    Given I navigate to the Contact Us page
    When I fill the contact form with:
      | name          | email         | subject       | message               |
      | Abanoub Youssef | abanoub      | Test Subject  | This is a test message. |
    And I submit the form
    Then I should see an email validation error
