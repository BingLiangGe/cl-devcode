/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.runtime.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.permission.delegation.service.IDelegationService;
import com.chenlai.cloud.paas.permission.function.entity.Permission;
import com.chenlai.cloud.paas.permission.function.service.IPermissionService;
import com.chenlai.cloud.paas.permission.runtime.IPermissionCallService;

/**
 * 权限计算service实现类
 * 
 * @author swing.luo
 */
@Service("permissionCallService")
public class PermissionCallServiceImpl implements IPermissionCallService {

	@Autowired
	private IPermissionService permissionService;

	@Autowired
	private IDelegationService delegationService;

	@Override
	public List<Permission> findAllByUser(Integer tenantId, Integer userId) {
		// 组装用户id
		List<Integer> userIds = getDelationUserIds(userId);
		userIds.add(userId);
		return permissionService.findInUser(tenantId, userIds);
	}

	/**
	 * 
	 * 根据用户和业务编号查询
	 *
	 * @param tenantId
	 * @param userId
	 * @param boCode
	 * @return
	 */
	@Override
	public List<Permission> findByUserAndBocode(Integer tenantId, Integer userId, String boCode) {
		List<Integer> userIds = getDelationUserIds(userId);
		userIds.add(userId);
		return permissionService.findByUsersAndBocode(tenantId, userIds, boCode);
	}

	/**
	 * 
	 * 获取指派权限给当前用户的用户
	 *
	 * @param userId 当前用户
	 * @return 指派的用户加上自己
	 */
	private List<Integer> getDelationUserIds(Integer userId) {
		List<Integer> userIds = new ArrayList<Integer>();
		return userIds;
	}
}
