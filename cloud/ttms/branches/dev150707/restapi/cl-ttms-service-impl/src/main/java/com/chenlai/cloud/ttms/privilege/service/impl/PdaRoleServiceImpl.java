/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.ttms.privilege.dao.IPdaRoleDao;
import com.chenlai.cloud.ttms.privilege.entity.PdaRole;
import com.chenlai.cloud.ttms.privilege.service.IPdaRolePrivilegeService;
import com.chenlai.cloud.ttms.privilege.service.IPdaRoleService;

/**
 * 角色权限Service实现类
 * 
 * @author swing.luo
 */
@Service("pdaRoleService")
public class PdaRoleServiceImpl implements IPdaRoleService {

	@Autowired
	private IPdaRoleDao roleDao;

	@Autowired
	private IPdaRolePrivilegeService rolePrivilegeService;

	@Override
	public List<PdaRole> findByTenant(Integer tenantId, boolean isAppendPrivilege) {
		List<PdaRole> roles = roleDao.findByTenant(tenantId);
		if (roles == null || roles.isEmpty()) {
			return roles;
		}
		if (isAppendPrivilege) {
			for (PdaRole role : roles) {
				appendPrivilege(role);
			}
		}
		return roles;
	}

	@Override
	public void save(List<PdaRole> roles) {
		List<PdaRole> insertRows = ChangedEntitySplitter.getInsertedEntity(roles);
		List<PdaRole> updateRows = ChangedEntitySplitter.getUpdatedEntity(roles);
		List<PdaRole> deleteRows = ChangedEntitySplitter.getDeletedEntity(roles);
		// 新增角色
		if (insertRows != null && !insertRows.isEmpty()) {
			for (PdaRole role : insertRows) {
				roleDao.insert(role);
				rolePrivilegeService.save(role.getRoleId(), role.getPrivilegeIds());
			}
		}
		// 修改角色
		if (updateRows != null && !updateRows.isEmpty()) {
			for (PdaRole role : updateRows) {
				roleDao.update(role);
				rolePrivilegeService.save(role.getRoleId(), role.getPrivilegeIds());
			}
		}
		// 删除角色
		if (deleteRows != null && !deleteRows.isEmpty()) {
			for (PdaRole role : deleteRows) {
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
	private void appendPrivilege(PdaRole role) {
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

	@Override
	public PdaRole findByName(Integer tenantId, String roleName) {
		PdaRole role = roleDao.findByName(tenantId, roleName);
		// 附加权限信息
		appendPrivilege(role);
		return role;
	}
}
