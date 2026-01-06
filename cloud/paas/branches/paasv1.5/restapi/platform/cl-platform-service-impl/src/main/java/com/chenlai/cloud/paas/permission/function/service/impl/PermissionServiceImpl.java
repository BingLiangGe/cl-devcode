/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.permission.function.dao.IPermissionDao;
import com.chenlai.cloud.paas.permission.function.entity.Permission;
import com.chenlai.cloud.paas.permission.function.service.IPermissionService;

/**
 * 权限service实现类
 *
 * @author swing.luo
 */
@Service("permissionService")
public class PermissionServiceImpl implements IPermissionService {

	@Autowired
	private IPermissionDao permissionDao;

	/**
	 * 业务对象与产品代码的分隔符
	 */
	public static final String FIX_SPLIT = "S-";

	@Override
	public void insert(List<Permission> permissions) {
		if (permissions != null && permissions.size() > 0) {
			for (Permission permission : permissions) {
				permissionDao.insert(permission);
			}
		}
	}

	@Override
	public void deleteByOwner(Integer tenantId, int ownerType, String owner) {
		permissionDao.deleteByOwner(tenantId, ownerType, owner);
	}

	@Override
	public List<Permission> findByOwner(Integer tenantId, int ownerType, String owner) {
		return permissionDao.findByOwner(tenantId, ownerType, owner);
	}

	@Override
	public List<Permission> findAllPermissionByUserId(Integer tenantId, String owner) {
		return permissionDao.findAllPermissionByUserId(tenantId, owner);
	}

	@Override
	public List<String> findActionMerge(Integer userId) {
		return permissionDao.findActionMerge(userId);
	}

	@Override
	public void save(Integer tenantId, Integer ownerType, String[] owners, String[] bocodes, String[] actioncodes) {
		// 存储用户新权限的数组
		List<Permission> permissions = new ArrayList<Permission>();
		Permission permission = null;

		// 用户的角色权限列表
		List<Permission> rolePermissions = null;
		boolean rolePermission = false;

		for (String owner : owners) {
			// 删除原来权限
			deleteByOwner(tenantId, ownerType, owner);

			// 没有新权限时不用做保存
			if (actioncodes == null || actioncodes.length == 0) {
				continue;
			}

			// 查询用户所关联角色的所有权限
			rolePermissions = permissionDao.findRolePermissionByUserId(tenantId, owner);

			String boCode = null;
			String actionCode = null;

			// 保存用户的新权限
			for (int i = 0; i < actioncodes.length; i++) {
				// 如果该权限是用户的角色权限，不进行保存
				if (rolePermissions != null && rolePermissions.size() > 0) {
					boCode = bocodes[i].split(FIX_SPLIT)[0];
					actionCode = actioncodes[i];
					for (Permission info : rolePermissions) {
						if (info.getBoCode().equals(boCode) && info.getActionCode().equals(actionCode)) {
							rolePermission = true;
							break;
						}
					}
				}

				if (!rolePermission) {
					permission = new Permission();
					permission.setTenantId(tenantId);
					permission.setOwnerType(ownerType);
					permission.setOwner(owner);
					permission.setState(1);
					permission.setBoCode(bocodes[i].split(FIX_SPLIT)[0]);
					permission.setActionCode(actioncodes[i]);
					permission.setProductCode(bocodes[i].split(FIX_SPLIT)[1]);

					permissions.add(permission);
				}

				// 重置标识位
				rolePermission = false;
			}
		}

		insert(permissions);
	}

	@Override
	public List<Permission> findByUsersAndBocode(Integer tenantId, List<Integer> userIds, String boCode) {
		return permissionDao.findByUsersAndBocode(tenantId, userIds, boCode);
	}

	@Override
	public List<Permission> findInUser(Integer tenantId, List<Integer> userIds) {
		return permissionDao.findInUser(tenantId, userIds);
	}
}
