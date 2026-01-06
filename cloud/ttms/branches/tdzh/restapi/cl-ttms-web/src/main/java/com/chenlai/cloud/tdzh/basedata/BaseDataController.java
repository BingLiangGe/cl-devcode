/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tdzh.basedata;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.ttms.basedata.service.IBaseDataService;

/**
 * 基础数据维护控制层
 * 
 * @author infi.wang
 */
@RestController
@RequestMapping("/basedata")
public class BaseDataController {

	@Autowired
	private IBaseDataService baseDataService;

	/**
	 * 
	 * 登录验证
	 *
	 * @param tranNodeNO 登陆网点
	 * @param userID 登陆用户
	 * @param userPassword 用户密码
	 * @param keys 密钥
	 * @return Token 数据
	 */
	@RequestMapping(value = "/login", method = RequestMethod.POST)
	public String loginVerify(String tranNodeNO, String userID, String userPassword, String keys) {
		return baseDataService.loginVerify(tranNodeNO, userID, userPassword, keys);
	}

	@RequestMapping(value = "/areainfo/query", method = RequestMethod.POST)
	public String sniceTranNodeAreaInfo(String provinces, String city, String keyWords, String token) {
		token = getToken();
		return baseDataService.sniceTranNodeAreaInfo(provinces, city, keyWords, token);
	}

	@RequestMapping(value = "/customer/query", method = RequestMethod.POST)
	public String sniceTranNodeCustomers(String tranNodeNO, String lastUpdateDate, String token) {
		token = getToken();
		return baseDataService.sniceTranNodeCustomers(tranNodeNO, lastUpdateDate, token);
	}

	@SuppressWarnings("unchecked")
	private String getToken() {
		String tokenString = baseDataService.loginVerify("G1", "PDA001", "12345", "1");
		String tokenJson = "[" + tokenString + "]";
		List<Object> tokenobjs = JSONObject.parseArray(tokenJson);
		Map<String, Object> tokenmMap = (Map<String, Object>) tokenobjs.get(0);
		String token = (String) tokenmMap.get("result");
		return token;
	}

	/**
	 * 
	 * 基础资料编号查询
	 *
	 * @param codeNO 查询编号
	 * @param token 令牌(登陆时返回的token)
	 * @return 基础资料编号JSON数据
	 */
	@RequestMapping(value = "/querybasiccode", method = RequestMethod.POST)
	public String sniceBasicCode(String codeNO, String token) {
		String result = baseDataService.sniceBasicCode(codeNO, token);
		return result;
	}

	/**
	 * 
	 * 所属城市查询
	 *
	 * @param provinceNO 所属省份编号
	 * @param token 令牌（登陆时返回的token）
	 * @return 所属城市JSON数据
	 */
	@RequestMapping(value = "/querycitybaseinfo", method = RequestMethod.POST)
	public String sniceCityBaseInfo(String provinceNO, String token) {
		String result = baseDataService.sniceCityBaseInfo(provinceNO, token);
		return result;
	}

	/**
	 * 
	 * 网点资料查询
	 *
	 * @param lastUpdateDate 最后更新日期
	 * @param token 令牌（登陆时返回的token）
	 * @return 网点资料JSON数据
	 */
	@RequestMapping(value = "/querytrannodeinfo", method = RequestMethod.POST)
	public String sniceTranNodeInfo(String lastUpdateDate, String token) {
		String result = baseDataService.sniceTranNodeInfo(lastUpdateDate, token);
		return result;
	}

	/**
	 * 所属省份查询
	 *
	 * @param Token :令牌
	 * @return
	 */
	@RequestMapping(value = "/provinces", method = RequestMethod.POST)
	public String sniceProvincesBaseInfo(String Token) {
		Token = getToken();
		String result = baseDataService.sniceProvincesBaseInfo(Token);
		System.out.println(result);
		return result;
	}
}
