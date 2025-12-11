Feature: Update flight API
@Sample
Scenario: Update the flight info and get the ID
    Given User adds Header
    When User adds request body for update flight "Indigo", "Srilanka", "57", "https:\/\/en.wikipedia.org\/wiki\/Indigo"
    And User passes "PUT" request with flight id
    Then User verify the status code is 200
    And User should verify the response message for update flight matches "Flight Updated Successfully"
