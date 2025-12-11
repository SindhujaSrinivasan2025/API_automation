Feature: Get the flight API by ID
@Sample
  Scenario: Create a flight and get the flight info
    Given User adds header
    When User adds "GET" request with end point
    Then User verifies the status code is 200
