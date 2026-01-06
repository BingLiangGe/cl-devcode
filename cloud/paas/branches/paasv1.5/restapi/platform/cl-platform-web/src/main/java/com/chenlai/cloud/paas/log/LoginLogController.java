/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.log;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.log.entity.LoginLog;
import com.chenlai.cloud.paas.log.service.ILoginLogService;

/**
 * 登录日志controller
 *
 * @author lmiky.lin
 */

@RestController
@RequestMapping("/loginlog")
public class LoginLogController {

	@Autowired
	private ILoginLogService loginLogService;

	/**
	 * 查找
	 *
	 * @param condition
	 * @param request
	 * @return
	 * @throws InvocationTargetException
	 * @throws IllegalAccessException
	 * @throws NoSuchMethodException
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<LoginLog> query(@RequestBody StaticExchangeEntity<LoginLog> condition) throws IllegalAccessException,
			InvocationTargetException, NoSuchMethodException {
		StaticExchangeEntity<LoginLog> result = new StaticExchangeEntity<LoginLog>();
		List<LoginLog> logs = null;
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		// 设置条件
		Map<String, Object> params = new HashMap<>();
		if (condition.getSimpleCriteria() != null) {
			params.putAll(condition.getSimpleCriteria());
		}
		// 租户
		params.put("tenantId", userSession.getTenantId());
		// 登录时间范围
		Object loginTimeObj = params.get("loginTime");
		if (loginTimeObj != null) {
			List<String> loginTimes = (List<String>) loginTimeObj;
			int loginTimesSize = loginTimes.size();
			if (loginTimesSize > 0) {
				params.put("beginTime", DateUtil.parseISODate(loginTimes.get(0)));
			}
			if (loginTimesSize > 1) {
				params.put("endTime", DateUtil.parseISODate(loginTimes.get(1)));
			}
		}
		// 查询
		logs = loginLogService.find(params);
		result.setMain(logs);
		return result;
	}
}
