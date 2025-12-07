package com.api.models.request;

public class LoginRequest {
	private String email;
	private String password;
	private String device_name;
	
	public LoginRequest(String email, String password, String device_name) {
		super();
		this.email = email;
		this.password = password;
		this.device_name= device_name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getDevice_name() {
		return device_name;
	}
	public void setDevice_name(String device_name) {
		this.device_name = device_name;
	}
	
	@Override
	public String toString() {
        return "LoginRequest [email=" + email +
                ", password=" + password +
                ", device_name=" + device_name + "]";
    }	
}
