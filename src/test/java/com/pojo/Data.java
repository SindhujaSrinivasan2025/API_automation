package com.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

@lombok.Data
public class Data
{
    public int id;
    public String flightName;
    @JsonProperty("Country")
    public String country;
    @JsonProperty("Destinations")
    public String destinations;
    @JsonProperty("URL")
    public String uRL;
    @JsonProperty("Created_date")
    public String created_date;
}
