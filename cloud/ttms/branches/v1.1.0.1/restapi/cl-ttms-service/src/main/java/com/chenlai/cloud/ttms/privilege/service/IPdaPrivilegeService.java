/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.service;

import java.util.List;

import com.chenlai.cloud.ttms.base.ITTMSBaseService;
import com.chenlai.cloud.ttms.privilege.entity.PdaPrivilege;

/**
 * PAD权限(菜单)Service接口
 * 
 * @author swing.luo
 */
public interface IPdaPrivilegeService extends ITTMSBaseService {

	/**
	 * 
	 * PAD权限保存操作
	 *
	 * @param privileges
	 */
	public void save(List<PdaPrivilege> privileges);

	/**
	 * 
	 * 查询权限列表
	 *
	 * @return
	 */
	public List<PdaPrivilege> findList();

	/**
	 * 
	 * 查询租户权限
	 *
	 * @param tenantId
	 * @return
	 */
	public List<PdaPrivilege> findByTenant(Integer tenantId);

}
