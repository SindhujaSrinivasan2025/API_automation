Feature: Create flight API
@Sample
  Scenario: Create a flight and get the flight id
    Given User add header
    When User add request body for create flight "AirIndia","India","97" and "https://en.wikipedia.org/wiki/Air_India"
    And User send "POST" request for create flight
    Then User should verify the status code is 201
    And User should verify the response message for create flight matches "Flight Created Successfully" and save the flight id
