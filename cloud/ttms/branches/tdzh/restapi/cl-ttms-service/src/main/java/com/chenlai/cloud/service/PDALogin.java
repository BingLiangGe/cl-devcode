package com.chenlai.cloud.service;

import com.chenlai.cloud.tdzh.wsdl.LoginVerifyResponse;

public interface PDALogin {

	public LoginVerifyResponse login(String tranNodeNo, String userId, String passWord,String imeiNo);
}
