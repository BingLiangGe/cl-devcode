/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.support.mybatis.IMybatisMarker;

/**
 * 角色权限Dao
 * 
 * @author swing.luo
 */
public interface IPdaRolePrivilegeDao extends IMybatisMarker {

	/**
	 * 
	 * 根据角色id查询权限编号
	 *
	 * @param roleId
	 * @return privilegeIds 权限id集合
	 */
	public List<Integer> findByRole(Integer roleId);

	/**
	 * 
	 * 根据角色id删除
	 *
	 * @param roleId
	 */
	public void deleteByRole(Integer roleId);

	/**
	 * 
	 * 根据权限id删除
	 *
	 * @param privilegeId
	 * @return
	 */
	public void deleteByPrivilege(Integer privilegeId);

	/**
	 * 
	 * 新增角色权限
	 *
	 * @param roleId
	 * @param privilegeId
	 */
	public void insert(@Param("roleId") Integer roleId, @Param("privilegeId") Integer privilegeId);

	/**
	 * 
	 * 删除角色指定权限
	 *
	 * @param roleId
	 * @param privilegeId
	 */
	public void delete(@Param("roleId") Integer roleId, @Param("privilegeId") Integer privilegeId);

	/**
	 * 
	 * 删除租户下指定的权限
	 *
	 * @param tenantId
	 * @param privilegeId
	 */
	public void deleteTenantPrivilege(@Param("tenantId") Integer tenantId, @Param("privilegeId") Integer privilegeId);
}
