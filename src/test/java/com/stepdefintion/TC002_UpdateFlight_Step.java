package com.stepdefintion;
import com.baseclass.BaseClass;
import com.endpoints.EndPoints;
import com.globaldatas.GlobalDatas;
import com.pojo.Create_Flight_Output;
import com.pojo.Update_Flight_Input;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

public class TC002_UpdateFlight_Step extends BaseClass
{
    Response response;
    @Given("User adds Header")
    public void user_adds_header()
    {
        header("Content-type","application/json");
    }
    @When("User adds request body for update flight {string}, {string}, {string}, {string}")
    public void user_adds_request_body_for_update_flight(String flightName, String country, String destination, String url)
    {
        body(new Update_Flight_Input(flightName,country,destination,url));
    }
    @When("User passes {string} request with flight id")
    public void user_passes_request_with_flight_id(String requestType)
    {
        response = getRequestType("PUT", EndPoints.UPDATE_FLIGHT+TC001_CreateFlight_Step.globalDatas.getFlightId());
        getResponceBody();
    }
    @Then("User verify the status code is {int}")
    public void user_verify_the_status_code_is(int expectedStatusCode)
    {
        Assert.assertEquals(expectedStatusCode, getStatusCode(response));
    }
    @Then("User should verify the response message for update flight matches {string}")
    public void user_should_verify_the_response_message_for_update_flight_matches(String expectedMessage)
    {
        String actualMessage = response.jsonPath().getString("message");
        Assert.assertEquals(expectedMessage, actualMessage);
    }
}
