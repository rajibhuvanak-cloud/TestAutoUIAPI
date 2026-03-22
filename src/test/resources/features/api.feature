Feature: REST API Testing with reqres.in
  As a user
  I want to verify the REST API responses from reqres.in
  So that I can ensure the API works as expected

  Scenario: Get a single user
    Given the API base URL is "https://reqres.in/api"
    When I send a GET request to "/users/2"
    Then the response status should be 200
    And the response should contain "janet.weaver@reqres.in"
