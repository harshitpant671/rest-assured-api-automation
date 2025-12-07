package com.api.base;
import com.api.models.request.LoginRequest;

import io.restassured.response.Response;

public class AuthService extends BaseService{
	private static final String BASE_PATH = "/bagisto-api-demo-common/api/v1/admin";
	
	public Response login(LoginRequest payload) {
		return postRequest(payload, BASE_PATH + "/login");
	}
}
