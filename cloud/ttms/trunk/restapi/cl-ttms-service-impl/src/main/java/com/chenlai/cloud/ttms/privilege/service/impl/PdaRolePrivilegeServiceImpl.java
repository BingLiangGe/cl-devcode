/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ttms.privilege.dao.IPdaRolePrivilegeDao;
import com.chenlai.cloud.ttms.privilege.service.IPdaRolePrivilegeService;

/**
 * 角色权限Service实现类
 * 
 * @author swing.luo
 */
@Service("padRolePrivilegeService")
public class PdaRolePrivilegeServiceImpl implements IPdaRolePrivilegeService {

	@Autowired
	private IPdaRolePrivilegeDao rolePrivilegeDao;

	@Override
	public List<Integer> findByRole(Integer roleId) {
		return rolePrivilegeDao.findByRole(roleId);
	}

	@Override
	public void deleteByRole(Integer roleId) {
		rolePrivilegeDao.deleteByRole(roleId);
	}

	@Override
	public void deleteByPrivilege(Integer privilegeId) {
		rolePrivilegeDao.deleteByPrivilege(privilegeId);
	}

	@Override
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

	@Override
	public void deleteTenantPrivilege(Integer tenantId, Integer privilegeId) {
		rolePrivilegeDao.deleteTenantPrivilege(tenantId, privilegeId);
	}
}
