package com.baseclass;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseClass
    {
        RequestSpecification req;
        public Response response;
        //Creation of header method
        public void header(String key,String value)
        {
            req= RestAssured.given().header(key,value);
        }
        //Creation of body method
        public void body(String json, String country, String destination, String url)
        {
            req=req.body(json);
        }

        public void body(Object json)
        {
            req = req.body(json);
        }
        //Selection of Http Request
        public Response getRequestType(String requestType, String endPoint)
        {
            switch (requestType) {
                case "GET":
                    response = req.get(endPoint);
                    break;
                case "POST":
                    response = req.post(endPoint);
                    break;
                case "PUT":
                    response = req.put(endPoint);
                    break;
                case "PATCH":
                    response = req.patch(endPoint);
                    break;
                case "DELETE":
                    response = req.delete(endPoint);
                    break;
            }
            return response;
        }

        //Get the Status code
        public int getStatusCode(Response response)
        {
          return response.getStatusCode();
        }
        public int intStatusCode(Response response)
        {
            return response.getStatusCode();
        }
        //Creation of responce body
        public void getResponceBody()
        {
            String responseBody = response.asPrettyString();
            System.out.println(responseBody);
        }
    }