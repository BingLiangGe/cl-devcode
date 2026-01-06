/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.log.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.log.dao.ILoginLogDao;
import com.chenlai.cloud.paas.log.entity.LoginLog;

/**
 * 登录日志
 * 
 * @author lmiky.lin
 */
@Service("loginLogService")
public class LoginLogServiceImpl implements ILoginLogService {

	@Autowired
	private ILoginLogDao loginLogDao;

	@Override
	public LoginLog save(LoginLog loginLog) {
		loginLogDao.save(loginLog);
		return loginLog;
	}

	@Override
	public LoginLog update(LoginLog loginLog) {
		loginLogDao.update(loginLog);
		return loginLog;
	}

	@Override
	public void update(List<LoginLog> loginLogs) {
		for (LoginLog loginLog : loginLogs) {
			loginLogDao.update(loginLog);
		}
	}

	@Override
	public int logout(Map<String, Object> params) {
		return loginLogDao.logout(params);
	}

	@Override
	public List<LoginLog> find(Map<String, Object> params) {
		return loginLogDao.find(params);
	}

	@Override
	public List<LoginLog> findCheckOnlineLogs(Map<String, Object> params) {
		return loginLogDao.findCheckOnlineLogs(params);
	}

	@Override
	public void updateByToken(Map<String, Object> params) {
		loginLogDao.updateByToken(params);
	}

	@Override
	public List<LoginLog> getSysLoginLog(Map<String, Object> params) {
		return loginLogDao.getSysLoginLog(params);
	}
}
