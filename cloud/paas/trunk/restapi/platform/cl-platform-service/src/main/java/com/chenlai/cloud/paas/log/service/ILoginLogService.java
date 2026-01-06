/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.log.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.log.entity.LoginLog;

/**
 * 登录日志
 * 
 * @author lmiky.lin
 */
public interface ILoginLogService {

	/**
	 * 保存日志
	 *
	 * @param loginLog
	 * @return
	 */
	public LoginLog save(LoginLog loginLog);

	/**
	 * 修改日志
	 *
	 * @param loginLog
	 * @return
	 */
	public LoginLog update(LoginLog loginLog);

	/**
	 * 批量修改，减少事务
	 *
	 * @param loginLogs
	 */
	public void update(List<LoginLog> loginLogs);

	/**
	 * 退出登录，修改退出时间
	 *
	 * @param params
	 * @return 被修改的记录数，也就是当前用户所登录的客户端数
	 */
	public int logout(Map<String, Object> params);

	/**
	 * 获取列表
	 *
	 * @param params
	 * @return
	 */
	public List<LoginLog> find(Map<String, Object> params);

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

	/**
	 * 
	 * 获取各个系统登录日志列表
	 *
	 * @param params
	 * @return
	 */
	public List<LoginLog> getSysLoginLog(Map<String, Object> params);

}
