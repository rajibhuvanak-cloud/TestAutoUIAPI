Feature: UI Automation for the demo site
  As a user
  I want to log in to the-internet.herokuapp.com
  So that I can access the secure area

  Scenario Outline: Successful login with valid credentials
    Given I am on the login page "<url>"
    When I enter username "<username>" and password "<password>"
    And I click the login button
    Then I should see a success message

    Examples:
      | url                                      | username | password             |
      | https://the-internet.herokuapp.com/login | tomsmith | SuperSecretPassword! |
