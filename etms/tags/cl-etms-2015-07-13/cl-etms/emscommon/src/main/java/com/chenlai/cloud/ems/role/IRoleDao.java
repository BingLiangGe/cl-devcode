/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.role;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 角色权限Dao
 * 
 * @author swing.luo
 */
public interface IRoleDao extends IMybatisDao {

	/**
	 * 
	 * 新增角色
	 *
	 * @param role
	 */
	public void insert(Role role);

	/**
	 * 
	 * 修改角色
	 *
	 * @param role
	 */
	public void update(Role role);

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
	public List<Role> findByTenant(Integer tenantId);

	/**
	 * 
	 * 根据角色名称查询
	 *
	 * @param roleId
	 * @return
	 */
	public Role findByName(@Param("tenantId") Integer tenantId, @Param("roleName") String roleName);

}
