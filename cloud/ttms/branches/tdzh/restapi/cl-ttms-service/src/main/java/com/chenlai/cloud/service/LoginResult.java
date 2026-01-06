package com.chenlai.cloud.service;

import java.io.Serializable;

public class LoginResult implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5475990848763537833L;

	private String success;
	
	private String error;
	
	private String token;

	public String getSuccess() {
		return success;
	}

	public void setSuccess(String success) {
		this.success = success;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
	
	
}
