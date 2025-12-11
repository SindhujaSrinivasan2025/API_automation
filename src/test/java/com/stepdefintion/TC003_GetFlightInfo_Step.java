package com.stepdefintion;
import com.baseclass.BaseClass;
import com.endpoints.EndPoints;
import com.pojo.Create_Flight_Output;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

public class TC003_GetFlightInfo_Step extends BaseClass
{
    Response httpResponse;
    @Given("User adds header")
    public void user_adds_header()
    {
        header("Content-Type","application/json");
    }
    @When("User adds {string} request with end point")
    public void user_adds_request_with_end_point(String requestType)
    {
        httpResponse = getRequestType("GET", EndPoints.GET_FLIGHTS+TC001_CreateFlight_Step.globalDatas.getFlightId());
        getResponceBody();
    }
    @Then("User verifies the status code is {int}")
    public void user_verifies_the_status_code_is(int expectedStatusCode)
    {
        Assert.assertEquals(expectedStatusCode, getStatusCode(response));
    }
}
