/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.singleton;

import com.chenlai.cloud.tdzh.wsdl.SniceWinformWebService;
import com.chenlai.cloud.tdzh.wsdl.SniceWinformWebServiceSoap;

/**
 * 天地纵横webserivce单例类
 * 
 * @author infi.wang
 */
public class WebServiceSingleton {
	private static SniceWinformWebService instance = new SniceWinformWebService();

	private WebServiceSingleton() {

	}

	public static synchronized SniceWinformWebServiceSoap getInstance() {
		if (instance == null) {
			instance = new SniceWinformWebService();
		}
		return instance.getSniceWinformWebServiceSoap();
	}
}
