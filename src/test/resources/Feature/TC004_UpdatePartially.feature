Feature: Update flight API partially
@Sample
  Scenario: Update the flight info partially
    Given User gives Header
    When User gives request body for update flight "AirIndia"
    And User request "PATCH" request
    Then User verification of the status code is 200
    And User should verify the response message for update flight partially matches "Flight Updated Successfully"
