/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.support.mybatis.IMybatisMarker;
import com.chenlai.cloud.ttms.privilege.entity.PdaRole;

/**
 * 角色权限Dao
 * 
 * @author swing.luo
 */
public interface IPdaRoleDao extends IMybatisMarker {

	/**
	 * 
	 * 新增角色
	 *
	 * @param role
	 */
	public void insert(PdaRole role);

	/**
	 * 
	 * 修改角色
	 *
	 * @param role
	 */
	public void update(PdaRole role);

	/**
	 * 
	 * 根据角色id删除
	 *
	 * @param roleid
	 */
	public void delete(Integer roleId);

	/**
	 * 
	 * 查询租户角色列表
	 *
	 * @param roleId
	 * @return
	 */
	public List<PdaRole> findByTenant(Integer tenantId);

	/**
	 * 
	 * 根据角色名称查询
	 *
	 * @param roleId
	 * @return
	 */
	public PdaRole findByName(@Param("tenantId") Integer tenantId, @Param("roleName") String roleName);

}
