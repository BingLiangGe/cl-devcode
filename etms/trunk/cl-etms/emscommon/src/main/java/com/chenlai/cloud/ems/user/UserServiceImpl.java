/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.user;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.exception.ChenLaiException;

/**
 * 用户管理接口实现
 * 
 * @auther infi.wang
 */
@Service("userService")
public class UserServiceImpl implements IUserService {

	@Autowired
	private IUserDao userDao;

	public User getUserByIdAndCode(Integer tenantId, String userCode) {
		User user = null;
		try {
			user = userDao.getUserByIdAndCode(tenantId, userCode);
		} catch (ChenLaiException e) {
			throw new ChenLaiException("100007");
		}
		return user;
	}

	/**
	 * 
	 * 根据用户编号查询用户信息
	 *
	 * @param userCode 用户编号
	 * @return 用户信息
	 */
	public User getUserById(String userCode, int tenantId) {
		return userDao.getUserById(userCode, tenantId);
	}

	/**
	 * 
	 * 根据用户名称查询用户信息
	 *
	 * @param userName 用户名称
	 * @return 用户信息
	 */
	public User getUserByName(String userName) {
		return userDao.getUserByName(userName);
	}

	/**
	 * 
	 * 添加用户
	 *
	 * @param user 用户对象
	 */

	public void addUser(User user) {
		userDao.addUser(user);
	}

	/**
	 * 
	 * 更新用户信息
	 *
	 * @param user 用户对象
	 */

	public void updateUserById(User user) {
		userDao.updateUserById(user);
	}

	public void updateUserPushAccount(User user) {
		userDao.updatePushAccount(user);
		userDao.updatePushAccountByUserCode(user);
	}

	public void updateRoleAndUpdated(List<User> users) {
		if (users == null || users.isEmpty()) {
			return;
		}
		for (User user : users) {
			userDao.updateRoleAndUpdated(user);
		}
	}

	public List<User> getUserUpdateRecords(Integer tenantId, Date startTime, String siteCode) {
		return userDao.getUserUpdateRecords(tenantId, startTime, siteCode);
	}
}
