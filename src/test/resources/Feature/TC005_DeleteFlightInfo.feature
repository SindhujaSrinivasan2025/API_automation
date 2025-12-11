Feature: Delete the Flight API
  @Sample
  Scenario: Delete the flight ID
    Given User pass header
    When User adds request type "DELETE" and passes the end point
    Then Verify the status code 200
