package com.stepdefintion;
import com.baseclass.BaseClass;
import com.endpoints.EndPoints;
import com.pojo.Update_Flight_Input;
import com.pojo.Update_Flight_Partially;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

public class TC004_UpdatePartially_Step extends BaseClass
{
    @Given("User gives Header")
    public void userGivesHeader()
    {
        header("Content-type","application/json");
    }
    @When("User gives request body for update flight {string}")
    public void user_gives_request_body_for_update_flight(String flightName)
    {
        body(new Update_Flight_Partially(flightName));
    }
    @When("User request {string} request")
    public void user_request_request(String requestType)
    {
        response = getRequestType("PATCH", EndPoints.UPDATE_PARTIALLY+TC001_CreateFlight_Step.globalDatas.getFlightId());
        getResponceBody();
    }
    @Then("User verification of the status code is {int}")
    public void user_verification_of_the_status_code_is(int expectedStatusCode)
    {
        Assert.assertEquals(expectedStatusCode, getStatusCode(response));
    }
    @Then("User should verify the response message for update flight partially matches {string}")
    public void user_should_verify_the_response_message_for_update_flight_partially_matches(String expectedMessage)
    {
        String actualMessage = response.jsonPath().getString("message");
        Assert.assertEquals(expectedMessage, actualMessage);

    }

}
