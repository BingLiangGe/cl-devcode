/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.service;

import java.util.List;

/**
 * 用户角色关联Service接口
 *
 * @author swing.luo
 */
public interface IUserRoleService {

	/**
	 *
	 * 用户与角色关联保存
	 *
	 * @param roleId 角色id
	 * @param userIds 用户id
	 */
	public void saveUserRoles(Integer roleId, Integer[] userIds);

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
