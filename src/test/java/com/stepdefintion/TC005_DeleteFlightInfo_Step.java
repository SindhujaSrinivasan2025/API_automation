package com.stepdefintion;
import com.baseclass.BaseClass;
import com.endpoints.EndPoints;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

public class TC005_DeleteFlightInfo_Step extends BaseClass
{
    Response httpResponse;
    @Given("User pass header")
    public void user_pass_header()
    {
        header("Content-Type","application/json");
    }
    @When("User adds request type {string} and passes the end point")
    public void user_adds_request_type_and_passes_the_end_point(String requestType)
    {
        httpResponse = getRequestType("GET", EndPoints.DELETE_FLIGHT+TC001_CreateFlight_Step.globalDatas.getFlightId());
    }
    @Then("Verify the status code {int}")
    public void verify_the_status_code(int expectedStatusCode)
    {
        Assert.assertEquals(expectedStatusCode, getStatusCode(response));
        System.out.println("Flight Deleted Successfully");
    }
}
