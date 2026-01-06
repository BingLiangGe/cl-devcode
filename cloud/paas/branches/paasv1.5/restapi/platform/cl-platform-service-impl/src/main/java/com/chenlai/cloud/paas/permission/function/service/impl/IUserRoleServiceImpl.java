/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.permission.function.dao.IUserRoleDao;
import com.chenlai.cloud.paas.permission.function.service.IUserRoleService;

/**
 * 用户角色关联实现类
 * 
 * @author swing.luo
 */
@Service("userRoleService")
public class IUserRoleServiceImpl implements IUserRoleService {

	@Autowired
	private IUserRoleDao userRoleDao;

	@Override
	public void saveUserRoles(Integer roleId, Integer[] userIds) {
		// 先清除角色的关联关系
		this.deleteByRoleId(roleId);
		// 角色为空则返回
		if (userIds == null || userIds.length < 1) {
			return;
		}
		for (int i = 0; i < userIds.length; i++) {
			userRoleDao.insert(userIds[i], roleId);
		}
	}

	@Override
	public void deleteByUserId(Integer userId) {
		userRoleDao.deleteByUserId(userId);
	}

	@Override
	public void deleteByRoleId(Integer roleId) {
		userRoleDao.deleteByRoleId(roleId);
	}

	@Override
	public List<Integer> findRoleByUserId(Integer userId) {
		return userRoleDao.findRoleByUserId(userId);
	}

	@Override
	public List<Integer> findUserByRoleId(Integer roleId) {
		return userRoleDao.findUserByRoleId(roleId);
	}

}
