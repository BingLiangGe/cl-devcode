/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.permission.function.dao.IRoleDao;
import com.chenlai.cloud.paas.permission.function.entity.OwnerType;
import com.chenlai.cloud.paas.permission.function.entity.Permission;
import com.chenlai.cloud.paas.permission.function.entity.Role;
import com.chenlai.cloud.paas.permission.function.service.IPermissionService;
import com.chenlai.cloud.paas.permission.function.service.IRoleService;
import com.chenlai.cloud.paas.permission.function.service.IUserRoleService;

/**
 * 角色service实现类
 * 
 * @author swing.luo
 */
@Service("roleService")
public class RoleServiceImpl implements IRoleService {

	@Autowired
	private IRoleDao roleDao;

	@Autowired
	private IPermissionService permissionService;

	@Autowired
	private IUserRoleService userRoleService;

	private static String FIX_SPLIT = "S-";

	@Override
	public List<Role> findRoleByBranch(Integer tenantId, String branchCode) {
		return roleDao.findRoleByBranch(tenantId, branchCode);
	}

	@Override
	public void save(List<Role> roles) {
		List<Role> insertRows = ChangedEntitySplitter.getInsertedEntity(roles);
		List<Role> updateRows = ChangedEntitySplitter.getUpdatedEntity(roles);
		List<Role> deleleRows = ChangedEntitySplitter.getDeletedEntity(roles);

		// 调用新增方法
		if (insertRows != null) {
			for (Role role : insertRows) {
				role.setDelFlag(0);
				role.setState(1);
				roleDao.insert(role);
			}
		}

		// 调用更新方法
		if (updateRows != null) {
			for (Role role : updateRows) {
				roleDao.update(role);
			}
		}

		// 调用删除方法
		if (deleleRows != null) {
			for (Role role : deleleRows) {
				// 删除角色
				roleDao.delete(role.getTenantId(), role.getRoleId());

				// 删除角色与用户的关联关系
				userRoleService.deleteByRoleId(role.getRoleId());

				// 删除角色的权限数据
				permissionService.deleteByOwner(role.getTenantId(), OwnerType.ROLE.getValue(), String.valueOf(role.getRoleId()));
			}
		}
	}

	@Override
	public List<Role> findByRoleIds(Integer tenantId, List<Integer> roleIds) {
		return roleDao.findByRoleIds(tenantId, roleIds);
	}

	@Override
	public void saveRoleData(Integer tenantId, Integer roleId, String[] bocodes, String[] actioncodes, Integer[] userIds) {
		// 保存角色权限
		savePermission(tenantId, OwnerType.ROLE.getValue(), roleId.toString(), bocodes, actioncodes);

		// 保存角色用户关联关系
		userRoleService.saveUserRoles(roleId, userIds);
	}

	/**
	 * 
	 * 保存权限信息
	 *
	 * @param tenantId
	 * @param ownerType
	 * @param owner
	 * @param bocodes
	 * @param actioncodes
	 */
	private void savePermission(Integer tenantId, Integer ownerType, String owner, String[] bocodes, String[] actioncodes) {
		if (actioncodes == null || actioncodes.length < 1) {
			return;
		}

		permissionService.deleteByOwner(tenantId, ownerType, owner);
		List<Permission> permissions = new ArrayList<Permission>();
		Permission permission = null;
		for (int i = 0; i < actioncodes.length; i++) {
			permission = new Permission();
			permission.setTenantId(tenantId);
			permission.setOwnerType(ownerType);
			permission.setOwner(owner);
			permission.setState(1);
			permission.setBoCode(bocodes[i].split(FIX_SPLIT)[0]);
			permission.setProductCode(bocodes[i].split(FIX_SPLIT)[1]);
			permission.setActionCode(actioncodes[i]);
			permissions.add(permission);
		}
		permissionService.insert(permissions);
	}
}
