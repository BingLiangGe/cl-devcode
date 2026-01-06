/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.role;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.entity.ChangedEntitySplitter;
import com.chenlai.cloud.ems.roleprivilege.IRolePrivilegeService;

/**
 * 角色权限Service实现类
 * 
 * @author swing.luo
 */
@Service("roleService")
public class RoleServiceImpl implements IRoleService {

	@Autowired
	private IRoleDao roleDao;

	@Autowired
	private IRolePrivilegeService rolePrivilegeService;

	public List<Role> findByTenant(Integer tenantId, boolean isAppendPrivilege) {
		List<Role> roles = roleDao.findByTenant(tenantId);
		if (roles == null || roles.isEmpty()) {
			return roles;
		}
		if (isAppendPrivilege) {
			for (Role role : roles) {
				appendPrivilege(role);
			}
		}
		return roles;
	}

	public void save(List<Role> roles) {
		List<Role> insertRows = ChangedEntitySplitter.getInsertedEntity(roles);
		List<Role> updateRows = ChangedEntitySplitter.getUpdatedEntity(roles);
		List<Role> deleteRows = ChangedEntitySplitter.getDeletedEntity(roles);
		// 新增角色
		if (insertRows != null && !insertRows.isEmpty()) {
			for (Role role : insertRows) {
				roleDao.insert(role);
				rolePrivilegeService.save(role.getRoleId(), role.getPrivilegeIds());
			}
		}
		// 修改角色
		if (updateRows != null && !updateRows.isEmpty()) {
			for (Role role : updateRows) {
				roleDao.update(role);
				rolePrivilegeService.save(role.getRoleId(), role.getPrivilegeIds());
			}
		}
		// 删除角色
		if (deleteRows != null && !deleteRows.isEmpty()) {
			for (Role role : deleteRows) {
				// 删除角色与权限的关联关系
				rolePrivilegeService.deleteByRole(role.getRoleId());
				// 删除角色
				roleDao.delete(role.getRoleId());
			}
		}
	}

	/**
	 * 
	 * 设置角色附加信息
	 *
	 * @param role
	 */
	private void appendPrivilege(Role role) {
		if (role == null) {
			return;
		}
		List<Integer> privilegeIds = null;
		privilegeIds = rolePrivilegeService.findByRole(role.getRoleId());
		if (privilegeIds != null && !privilegeIds.isEmpty()) {
			Integer[] ids = new Integer[privilegeIds.size()];
			role.setPrivilegeIds(privilegeIds.toArray(ids));
		}
	}

	public Role findByName(Integer tenantId, String roleName) {
		Role role = roleDao.findByName(tenantId, roleName);
		// 附加权限信息
		appendPrivilege(role);
		return role;
	}
}
