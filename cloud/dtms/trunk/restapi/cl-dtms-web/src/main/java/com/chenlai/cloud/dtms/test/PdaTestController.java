/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.dtms.test;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.authentication.annotation.DisableAuth;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.tenant.entity.Tenant;
import com.chenlai.cloud.paas.tenant.service.ITenantService;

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
	@Value("#{properties['push.imageurl']}")
	private String IMAGE_URL;

	
	
	@Autowired
	private ITenantService tenantService;
	
	
	@DisableAuth
	@RequestMapping(value = "/pdatest", method = RequestMethod.POST)
	public Map<String, Object> test(HttpServletRequest request) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("status", "1");
		resultMap.put("secretKey", PUSH_SECRET_KEY);
		resultMap.put("imageserverurl", IMAGE_URL);
		return resultMap;

	}
	
	@DisableAuth
	@RequestMapping(value = "/loginlogo", method = RequestMethod.POST)
	public Map<String, Object> queryLogoImage(String tenantId) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		Tenant tenant = tenantService.findById(Integer.parseInt(tenantId));
		resultMap.put("loginLogo", tenant.getLoginLogo());
		resultMap.put("statusBarLogo", tenant.getStatusBarLogo());
		return resultMap;
	}
}
