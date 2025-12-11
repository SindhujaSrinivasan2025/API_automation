package com.stepdefintion;
import com.baseclass.BaseClass;
import com.endpoints.EndPoints;
import com.globaldatas.GlobalDatas;
import com.pojo.Create_Flight_Input;
import com.pojo.Create_Flight_Output;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.Assert;

public class TC001_CreateFlight_Step extends BaseClass
{
    int flightId;
    static  GlobalDatas globalDatas = new GlobalDatas();
    Response response;
    @Given("User add header")
    public void user_add_header()
    {
        header("Content-Type","application/json");
    }
    @When("User add request body for create flight {string},{string},{string} and {string}")
    public void user_add_request_body_for_create_flight_and(String flightName, String country, String destination, String url) {
        body(new Create_Flight_Input(flightName,country,destination,url));
    }
    @When("User send {string} request for create flight")
    public void user_send_request_for_create_flight(String requestType)
    {
        response = getRequestType(requestType, EndPoints.CREATE_FLIGHT);
        System.out.println(response.asPrettyString());
        Create_Flight_Output as=response.as(Create_Flight_Output.class);
        flightId=as.getData().getId();
        System.out.println("Flight ID is:" +flightId);
        String s = String.valueOf(flightId);
        globalDatas.setFlightId(s);
    }
    @Then("User should verify the status code is {int}")
    public void user_should_verify_the_status_code_is(Integer expectedStatuscode)
    {
        Integer actualStatusCode = getStatusCode(response);
        Assert.assertEquals("Verify the status code",actualStatusCode,expectedStatuscode);

    }
    @Then("User should verify the response message for create flight matches {string} and save the flight id")
    public void user_should_verify_the_response_message_for_create_flight_matchs_and_save_the_flight_id(String expectedMessage)
    {
        String actualMessage = response.jsonPath().getString("message");
        Assert.assertEquals(expectedMessage, actualMessage);
    }

}
