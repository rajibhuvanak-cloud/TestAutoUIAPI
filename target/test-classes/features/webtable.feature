Feature: Web Table Automation on demoqa.com
  As a user
  I want to interact with the web table on demoqa.com
  So that I can verify table data and perform actions

  Scenario: Verify a row exists in the web table
    Given I am on the web tables page "https://demoqa.com/webtables"
    When I search for a person with first name "Cierra"
    Then I should see a row with last name "Vega" and age "39"
