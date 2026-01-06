/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.test;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.authentication.annotation.DisableAuth;

/**
 * PDA 测试Controller
 *
 * @author Bill XU
 */
@RestController
@RequestMapping("/pda")
public class PdaTestController {

	@Value("#{properties['push.api.key']}")
	private String PUSH_SECRET_KEY;

	@DisableAuth
	@RequestMapping(value = "/pdatest", method = RequestMethod.POST)
	public Map<String, Object> test(HttpServletRequest request) {
		Map<String, Object> resultMap = new HashMap<String, Object>();

		resultMap.put("status", "1");

		resultMap.put("secretKey", PUSH_SECRET_KEY);
		return resultMap;

	}
}
