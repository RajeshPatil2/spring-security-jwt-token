package com.securityjwt.token.dto;

public class AuthResponse {

	private String token;

	public AuthResponse() {
		System.out.println("Auth Response Non-arg constructor..!!");
	}

	public AuthResponse(String token) {
		this.token = token;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
}
