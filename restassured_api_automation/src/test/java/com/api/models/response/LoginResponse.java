package com.api.models.response;

import java.util.List;
import java.util.Map;


public class LoginResponse {
	private String message;
//	private String token;
//	private List<String> data;
	private Map<String, List<String>> errors;
	
	public LoginResponse() {
		//Default Constructor
	}
	
	public LoginResponse(String message, Map<String, List<String>> errors) {
		super();
		this.message = message;
//		this.token = token;
//		this.data = data;
		this.errors = errors;
	}
		
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
//	public String getToken() {
//		return token;
//	}
//	public void setToken(String token) {
//		this.token = token;
//	}

//	public List<String> getData() {
//		return data;
//	}
//
//	public void setData(List<String> data) {
//		this.data = data;
//	}

    public Map<String, List<String>> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, List<String>> errors) {
        this.errors = errors;
    }
	
	@Override
	public String toString() {
		return "LoginResponse [message=" + message + ",  errors=" + errors + "]";
	}

	
}
