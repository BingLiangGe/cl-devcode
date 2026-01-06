/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ttms.privilege.dao.IPdaTenantPrivilegeDao;
import com.chenlai.cloud.ttms.privilege.service.IPdaRolePrivilegeService;
import com.chenlai.cloud.ttms.privilege.service.IPdaTenantPrivilegeService;

/**
 * 租户权限Service接口实现类
 * 
 * @author swing.luo
 */
@Service("tenantPrivilegeService")
public class PdaTenantPrivilegeServiceImpl implements IPdaTenantPrivilegeService {

	@Autowired
	private IPdaTenantPrivilegeDao tenantPrivilegeDao;

	@Autowired
	private IPdaRolePrivilegeService rolePrivilegeService;

	@Override
	public void save(Integer tenantId, List<Integer> privilegeIds) {
		if (privilegeIds == null || privilegeIds.isEmpty()) {
			tenantPrivilegeDao.deleteByTenant(tenantId);
			// 清楚租户下角色权限
			rolePrivilegeService.deleteTenantPrivilege(tenantId, null);
			return;
		}
		// 获取租户原有的权限id
		List<Integer> oldIds = findByTenant(tenantId);
		// 判断原有
		if (oldIds != null && !oldIds.isEmpty()) {
			// 计算需要删除的记录
			for (Integer id : oldIds) {
				if (!privilegeIds.contains(id)) {
					// 清楚租户下角色权限
					rolePrivilegeService.deleteTenantPrivilege(tenantId, id);
					tenantPrivilegeDao.delete(tenantId, id);
				}
			}
			// 计算需要新增的记录
			for (Integer id : privilegeIds) {
				if (!oldIds.contains(id)) {
					tenantPrivilegeDao.insert(tenantId, id);
				}
			}
		} else {
			for (Integer privilegeId : privilegeIds) {
				tenantPrivilegeDao.insert(tenantId, privilegeId);
			}
		}

	}

	@Override
	public List<Integer> findByTenant(Integer tenantId) {
		return tenantPrivilegeDao.findByTenant(tenantId);
	}

	@Override
	public void deleteByPrivilegeId(Integer privilegeId) {
		tenantPrivilegeDao.deleteByPrivilege(privilegeId);
	}

}
