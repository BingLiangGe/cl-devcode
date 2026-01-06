/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.ttms.privilege.dao.IPdaPrivilegeDao;
import com.chenlai.cloud.ttms.privilege.entity.PdaPrivilege;
import com.chenlai.cloud.ttms.privilege.service.IPdaPrivilegeService;
import com.chenlai.cloud.ttms.privilege.service.IPdaRolePrivilegeService;

/**
 * PAD权限(菜单)实现类
 * 
 * @author swing.luo
 */
@Service("pdaPrivilegeService")
public class PdaPrivilegeServiceImpl implements IPdaPrivilegeService {

	@Autowired
	private IPdaPrivilegeDao pdaPrivilegeDao;

	// @Autowired
	// private ITenantPrivilegeService tenantPrivilegeService;

	@Autowired
	private IPdaRolePrivilegeService rolePrivilegeService;

	@Override
	public void save(List<PdaPrivilege> privileges) {
		List<PdaPrivilege> insertRows = ChangedEntitySplitter.getInsertedEntity(privileges);
		List<PdaPrivilege> updateRows = ChangedEntitySplitter.getUpdatedEntity(privileges);
		List<PdaPrivilege> deleteRows = ChangedEntitySplitter.getDeletedEntity(privileges);
		// 新增权限
		if (insertRows != null && !insertRows.isEmpty()) {
			for (PdaPrivilege privilege : insertRows) {
				pdaPrivilegeDao.insert(privilege);
			}
		}
		// 修改权限
		if (updateRows != null && !updateRows.isEmpty()) {
			for (PdaPrivilege privilege : updateRows) {
				pdaPrivilegeDao.update(privilege);
			}
		}
		// 删除权限
		if (deleteRows != null && !deleteRows.isEmpty()) {
			Integer privilegeId = null;
			for (PdaPrivilege privilege : deleteRows) {
				privilegeId = privilege.getPrivilegeId();
				// 清除角色关联的权限关系
				rolePrivilegeService.deleteByPrivilege(privilegeId);
				// 清楚租户关联的权限关系
				// tenantPrivilegeService.deleteByPrivilegeId(privilegeId);
				// 删除权限
				pdaPrivilegeDao.delete(privilegeId);
			}
		}
	}

	@Override
	public List<PdaPrivilege> findList() {
		return pdaPrivilegeDao.findList();
	}

	@Override
	public List<PdaPrivilege> findByTenant(Integer tenantId) {
		return pdaPrivilegeDao.findByTenant(tenantId);
	}

}
