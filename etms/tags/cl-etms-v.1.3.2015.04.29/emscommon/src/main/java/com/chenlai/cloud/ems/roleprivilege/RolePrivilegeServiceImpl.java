/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.roleprivilege;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 角色权限Service实现类
 * 
 * @author swing.luo
 */
@Service("rolePrivilegeService")
public class RolePrivilegeServiceImpl implements IRolePrivilegeService {

	@Autowired
	private IRolePrivilegeDao rolePrivilegeDao;

	public List<Integer> findByRole(Integer roleId) {
		return rolePrivilegeDao.findByRole(roleId);
	}

	public void deleteByRole(Integer roleId) {
		rolePrivilegeDao.deleteByRole(roleId);
	}

	public void deleteByPrivilege(Integer privilegeId) {
		rolePrivilegeDao.deleteByPrivilege(privilegeId);
	}

	public void save(Integer roleId, Integer[] privilegeIds) {
		// 清空原有的角色权限
		rolePrivilegeDao.deleteByRole(roleId);
		// 新增权限
		if (privilegeIds != null && privilegeIds.length > 0) {
			for (Integer privilegeId : privilegeIds) {
				rolePrivilegeDao.insert(roleId, privilegeId);
			}
		}
	}

	public void deleteTenantPrivilege(Integer tenantId, Integer privilegeId) {
		rolePrivilegeDao.deleteTenantPrivilege(tenantId, privilegeId);
	}
}
