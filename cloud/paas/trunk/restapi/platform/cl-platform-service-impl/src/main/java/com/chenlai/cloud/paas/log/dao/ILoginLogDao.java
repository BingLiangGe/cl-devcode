/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.log.dao;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.log.entity.LoginLog;

/**
 * 登录日志
 * 
 * @author lmiky.lin
 */
public interface ILoginLogDao extends IPaasMarker {
	/**
	 * 保存日志
	 *
	 * @param loginLog
	 * @return
	 */
	public void save(LoginLog loginLog);

	/**
	 * 修改日志
	 *
	 * @param loginLog
	 * @return
	 */
	public void update(LoginLog loginLog);

	/**
	 * 退出登录，修改退出时间
	 *
	 * @param params
	 */
	public int logout(Map<String, Object> params);

	/**
	 * 获取列表
	 *
	 * @param tenantId
	 * @param params
	 * @return
	 */
	public List<LoginLog> find(Map<String, Object> params);

	/**
	 * 
	 * 获取各个系统登录日志列表
	 *
	 * @param params
	 * @return
	 */
	public List<LoginLog> getSysLoginLog(Map<String, Object> params);

	/**
	 * 查询需要检查在线状态的记录
	 *
	 * @param params
	 * @return
	 */
	public List<LoginLog> findCheckOnlineLogs(Map<String, Object> params);

	/**
	 * 根据token修改
	 *
	 * @param params 参数，如果要同时修改token，则新的token参数为“newToken”
	 */
	public void updateByToken(Map<String, Object> params);
}
