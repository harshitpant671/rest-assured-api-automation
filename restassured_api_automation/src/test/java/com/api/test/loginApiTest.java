package com.api.test;

import org.testng.annotations.Test;
//import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import org.testng.Assert;

public class loginApiTest {

    @Test
    public void loginTest() {

        //Correct Base URI (NO REDIRECT)
//        baseURI = "https://demo.bagisto.com";

        // Request Body
        String requestBody = "{\n" +
                "\"email\":\"admin@example.com\",\n" +
                "\"password\":\"admin123\",\n" +
                "\"device_name\":\"android\"\n" +
                "}";

        // Proper API Call
        Response response = given().baseUri("https://demo.bagisto.com")
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(requestBody)
                .post("/bagisto-api-demo-common/api/v1/admin/login");

        // Print Actual JSON Response
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Response Body:");
        System.out.println(response.getBody().asPrettyString());
        
        Assert.assertEquals(response.statusCode(), 200);
    }
}
