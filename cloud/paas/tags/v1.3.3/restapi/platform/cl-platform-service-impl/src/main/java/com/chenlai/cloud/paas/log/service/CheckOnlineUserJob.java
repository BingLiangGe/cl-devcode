/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.log.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.chenlai.cloud.paas.common.cache.SessionCacheWrapper;
import com.chenlai.cloud.paas.log.entity.LoginLog;

/**
 * 检查用户在线状态
 *
 * @author cl-java
 */
public class CheckOnlineUserJob {
	private static Logger log = LoggerFactory.getLogger(CheckOnlineUserJob.class);

	private ILoginLogService loginLogService;

	// 过期分钟，即登录时间在指定分钟以内的不检查
	private int overdueMinute;

	/**
	 * 执行
	 *
	 */
	public void excute() {
		try {
			// 获取需要检查的列表
			Map<String, Object> params = new HashMap<>();
			params.put("overdueMinute", overdueMinute);
			List<LoginLog> loginLogs = loginLogService.findCheckOnlineLogs(params);
			// 当前检查的时间
			Date checkTime = new Date();
			// 最后的租户ID
			Integer lastTenantId = null;
			// 最后的产品编码
			String lastProductCode = null;
			// 提交修改的日志列表
			List<LoginLog> updateLoginLogs = new ArrayList<>();

			for (LoginLog loginLog : loginLogs) {
				// 根据租户和产品来批量提交，减少事务
				if ((lastTenantId != null && lastProductCode != null)
						&& (lastTenantId.intValue() != loginLog.getTenantId().intValue() || !lastProductCode.equals(loginLog.getProductCode()))
						&& !updateLoginLogs.isEmpty()) {
					loginLogService.update(updateLoginLogs);
					updateLoginLogs.clear();
				}
				lastTenantId = loginLog.getTenantId();
				lastProductCode = loginLog.getProductCode();
				// 由于Redis也被当做内存缓存，所以不必再在方法内做缓存，每次都查redis即可
				// 已经退出登录
				if (SessionCacheWrapper.getWithoutTouch(loginLog.getToken()) == null) {
					loginLog.setLogoutTime(checkTime);
					updateLoginLogs.add(loginLog);
				}
			}
			// 修改未提交的
			if (!updateLoginLogs.isEmpty()) {
				loginLogService.update(updateLoginLogs);
			}
		} catch (Exception e) {
			log.error(String.format("检查用户在线状态任务错误：%s", e.getMessage()));
		}
	}

	/**
	 * 获取[loginLogService]
	 *
	 * @return loginLogService [loginLogService]
	 */
	public ILoginLogService getLoginLogService() {
		return loginLogService;
	}

	/**
	 * 设置[loginLogService]
	 *
	 * @param loginLogService [loginLogService]
	 */
	public void setLoginLogService(ILoginLogService loginLogService) {
		this.loginLogService = loginLogService;
	}

	/**
	 * 获取过期分钟
	 *
	 * @return overdueMinute 过期分钟
	 */
	public int getOverdueMinute() {
		return overdueMinute;
	}

	/**
	 * 设置过期分钟
	 *
	 * @param overdueMinute 过期分钟
	 */
	public void setOverdueMinute(int overdueMinute) {
		this.overdueMinute = overdueMinute;
	}
}
