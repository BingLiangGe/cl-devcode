/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户service实现
 * 
 * @author Henry.liu
 */
@Service("userService")
public class UserServiceImpl implements IUserService {
	@Autowired
	private IUserDao userDao;

	@Override
	public User findByUserCode(Integer tenantId, String userCode) {
		return userDao.findByUserCode(tenantId, userCode);
	}

	@Override
	public User findByUserName(Integer tenantId, String userName) {
		return userDao.findByUserName(tenantId, userName);
	}

	@Override
	public boolean modifyPasswordByUserId(User user) {
		return userDao.modifyPasswordByUserId(user);
	}

	@Override
	public boolean exists(Integer tenantId, String branchCode, Integer userId, String userCode, String userName) {
		int count = userDao.findUserCount(tenantId, branchCode, userId, userCode, userName);
		return count == 0 ? false : true;
	}

	@Override
	public boolean exists(Integer tenantId, String branchCode, Integer userId, Integer staffId) {
		int count = userDao.findUserByStaffId(tenantId, branchCode, userId, staffId);
		return count == 0 ? false : true;
	}

	@Override
	public List<User> findUserList(Integer tenantId) {
		return userDao.findUserList(tenantId);
	}

	@Override
	public List<User> findByBranch(Integer tenantId, String branchCode) {
		return userDao.findByBranch(tenantId, branchCode);
	}

	@Override
	public List<User> findInBranchs(Integer tenantId, List<String> branchCodes) {
		return userDao.findInBranchs(tenantId, branchCodes);
	}

	@Override
	public List<User> findForBoss(Integer tenantId, Integer isAdmin) {
		return userDao.findForBoss(tenantId, isAdmin);
	}

	@Override
	public List<User> getAllUserInfo() {
		return userDao.getAllUserInfo();
	}

}
