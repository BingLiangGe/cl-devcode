/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 用户角色关联Dao
 *
 * @author swing.luo
 */
public interface IUserRoleDao extends IPaasMarker {

	/**
	 *
	 * 用户与角色关联保存
	 *
	 * @param userId 用户id
	 * @param roleId 角色id
	 */
	public void insert(@Param("userId") Integer userId, @Param("roleId") Integer roleId);

	/**
	 *
	 * 根据用户id删除关联关系
	 *
	 * @param userId 用户id
	 */
	public void deleteByUserId(Integer userId);

	/**
	 *
	 * 根据角色id删除关联关系
	 *
	 * @param roleId 角色id
	 */
	public void deleteByRoleId(Integer roleId);

	/**
	 *
	 * 查询用户拥有的角色编号
	 *
	 * @return 角色Id
	 */
	public List<Integer> findRoleByUserId(Integer userId);

	/**
	 *
	 * 查询角色关联的用户id
	 *
	 * @returnroleId
	 */
	public List<Integer> findUserByRoleId(Integer roleId);
}
