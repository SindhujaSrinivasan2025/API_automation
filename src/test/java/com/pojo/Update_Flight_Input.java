package com.pojo;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.restassured.response.Response;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Update_Flight_Input
{
    public String flightName;
    @JsonProperty("Country")
    public String country;
    @JsonProperty("Destinations")
    public String destinations;
    @JsonProperty("URL")
    public String uRL;

}
