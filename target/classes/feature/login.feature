Feature: Login Feature
  Scenario: Login with valid credentials
    Given user open home page and click on forum authentication
    When user enter valid username and password press on login button
    Then secure area page opens successfully and success message appears
