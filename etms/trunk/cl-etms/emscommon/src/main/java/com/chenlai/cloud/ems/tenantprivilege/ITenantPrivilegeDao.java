/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.tenantprivilege;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 租户权限Dao
 * 
 * @author swing.luo
 */
public interface ITenantPrivilegeDao extends IMybatisDao {

	/**
	 * 
	 * 新增租户权限
	 *
	 * @param tenantId
	 * @param privilegeId
	 */
	public void insert(@Param("tenantId") Integer tenantId, @Param("privilegeId") Integer privilegeId);

	/**
	 * 
	 * 删除租户权限指定的权限
	 *
	 * @param tenantId
	 * @param privilegeId
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("privilegeId") Integer privilegeId);

	/**
	 * 
	 * 根据租户查询已有的权限id
	 *
	 * @param tenantId
	 * @return 权限ID
	 */
	public List<Integer> findByTenant(Integer tenantId);

	/**
	 * 
	 * 根据权限id删除关联关系
	 *
	 * @param privilegeId
	 */
	public void deleteByPrivilege(Integer privilegeId);

	/**
	 * 
	 * 根据权限id删除关联关系
	 *
	 * @param privilegeId
	 */
	public void deleteByTenant(Integer tenantId);
}
