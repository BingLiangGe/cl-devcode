/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.dao;

import java.util.List;

import com.chenlai.cloud.paas.common.support.mybatis.IMybatisMarker;
import com.chenlai.cloud.ttms.privilege.entity.PdaPrivilege;

/**
 * PAD权限(菜单)Dao
 * 
 * @author swing.luo
 */
public interface IPdaPrivilegeDao extends IMybatisMarker {

	/**
	 * 
	 * 新增权限
	 *
	 * @param privilege
	 */
	public void insert(PdaPrivilege privilege);

	/**
	 * 
	 * 修改权限
	 *
	 * @param privilege
	 */
	public void update(PdaPrivilege privilege);

	/**
	 * 
	 * 删除权限
	 *
	 * @param privilegeId
	 */
	public void delete(Integer privilegeId);

	/**
	 * 
	 * 权限列表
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
