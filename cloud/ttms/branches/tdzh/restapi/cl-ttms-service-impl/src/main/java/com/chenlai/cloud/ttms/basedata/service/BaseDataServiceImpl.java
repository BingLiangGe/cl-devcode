/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.basedata.service;

import org.springframework.stereotype.Service;

import com.chenlai.cloud.ttms.singleton.WebServiceSingleton;

/**
 * 基础数据接口业务层
 * 
 * @author infi.wang
 */
@Service("baseDataService")
public class BaseDataServiceImpl implements IBaseDataService {

	@Override
	public String loginVerify(String tranNodeNO, String userID, String userPassword, String keys) {
		return WebServiceSingleton.getInstance().loginVerify(tranNodeNO, userID, userPassword, keys);
	}

	@Override
	public String sniceTranNodeAreaInfo(String provinces, String city, String keyWords, String token) {
		return WebServiceSingleton.getInstance().sniceTranNodeAreaInfo(provinces, city, keyWords, token);
	}

	@Override
	public String sniceTranNodeCustomers(String tranNodeNO, String lastUpdateDate, String token) {
		return WebServiceSingleton.getInstance().sniceTranNodeCustomers(tranNodeNO, lastUpdateDate, token);
	}

	@Override
	public String sniceBasicCode(String codeNO, String token) {
		return WebServiceSingleton.getInstance().sniceBasicCode(codeNO, token);
	}

	@Override
	public String sniceCityBaseInfo(String provinceNO, String token) {
		return WebServiceSingleton.getInstance().sniceCityBaseInfo(provinceNO, token);
	}

	@Override
	public String sniceTranNodeInfo(String lastUpdateDate, String token) {
		return WebServiceSingleton.getInstance().sniceTranNodeInfo(lastUpdateDate, token);
	}

	@Override
	public String sniceProvincesBaseInfo(String Token) {
		return WebServiceSingleton.getInstance().sniceProvincesBaseInfo(Token);
	}

	@Override
	public String sniceTranNodeUsers(String tranNodeNO, String lastUpdateDate, String token) {
		return WebServiceSingleton.getInstance().sniceTranNodeUsers(tranNodeNO, lastUpdateDate, token);
	}
}
