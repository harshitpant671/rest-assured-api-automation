package com.api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.base.AuthService;
import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;

import io.restassured.response.Response;

public class LoginApiTest1 {

    @Test(description = "Verify if the login is working fine")
    public void loginTest() {

        LoginRequest loginRequest =new LoginRequest("admin@example.com", "admin123", "android");
        AuthService authService = new AuthService();

        Response response = authService.login(loginRequest);
        LoginResponse loginResponse = response.as(LoginResponse.class); 
        
//        System.out.println("Status Code: " + response.getStatusCode());
//        System.out.println("Response:");
        System.out.println(response.asPrettyString());

//        Assert.assertEquals(response.statusCode(), 422);
        
        System.out.println(loginResponse.getMessage());
        System.out.println("Email Error: " +
                loginResponse.getErrors().get("email").get(0));
        Assert.assertEquals(loginResponse.getMessage(), "The provided credentials are incorrect.");
        
    }
}
