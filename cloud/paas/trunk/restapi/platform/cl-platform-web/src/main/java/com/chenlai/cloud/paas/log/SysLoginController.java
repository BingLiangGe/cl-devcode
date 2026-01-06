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
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.log.entity.LoginLog;
import com.chenlai.cloud.paas.log.service.ILoginLogService;

/**
 * 
 * 辰来用户系统登录日志控制层
 * 
 * @author abin.ge
 */
@RestController
@RequestMapping("/sysloginlog")
public class SysLoginController {

	@Autowired
	private ILoginLogService loginLogService;

	/**
	 * 查找
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<LoginLog> query(@RequestBody StaticExchangeEntity<LoginLog> condition) throws IllegalAccessException,
			InvocationTargetException, NoSuchMethodException {
		StaticExchangeEntity<LoginLog> result = new StaticExchangeEntity<LoginLog>();
		List<LoginLog> logs = null;
		// 设置条件
		Map<String, Object> params = new HashMap<>();
		if (condition.getSimpleCriteria() != null) {
			params.putAll(condition.getSimpleCriteria());
		}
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
		logs = loginLogService.getSysLoginLog(params);
		result.setMain(logs);
		return result;
	}
}
