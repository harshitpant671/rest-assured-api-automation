package com.api.base;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseService { // Wrapper for rest assured!
	//Base URI
	private static final String BASE_URI = "https://demo.bagisto.com";
	private RequestSpecification requestSpecification; // Instance variable
	
	//Constructor
	public BaseService() {
		requestSpecification = given().baseUri(BASE_URI).accept(ContentType.JSON)
                .contentType(ContentType.JSON);
	}
	
	protected Response postRequest(Object payload , String endPoint) {
		return requestSpecification.body(payload).post(endPoint);
	}
}
