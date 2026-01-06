/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.service;

import java.util.List;

import com.chenlai.cloud.paas.permission.function.entity.Permission;

/**
 * 权限的service接口
 *
 * @author swing.luo
 */
public interface IPermissionService {

	/**
	 *
	 * 新增用户或者角色权限
	 *
	 * @param permission
	 */
	public void insert(List<Permission> permissions);

	/**
	 *
	 * 权限的保存操作，新增和删除权限
	 *
	 * @param tenantId 租户id
	 * @param ownerType 所属对象类型:1=user或2=role,3=网点
	 * @param owner 用户ID,角色ID,网点编号
	 * @param bocodes 新增业务对象编号
	 * @param actioncodes 新增业务动作编号
	 */
	public void save(Integer tenantId, Integer ownerType, String[] owners, String[] bocodes, String[] actioncodes);

	/**
	 *
	 * 根据用户或角色删除权限
	 *
	 * @param ownerType 所属对象类型:1=user或2=role,3=网点
	 * @param owner 用户ID,角色ID,网点编号
	 */
	public void deleteByOwner(Integer tenantId, int ownerType, String owner);

	/**
	 * 根据owner查询权限
	 *
	 * @param ownerType 所属对象类型:1=user或2=role,3=网点
	 * @param owner 用户ID,角色ID,网点编号
	 * @return 返回满足条件的记录
	 */
	public List<Permission> findByOwner(Integer tenantId, int ownerType, String owner);

	/**
	 * 根据用户ID查询用户所有的权限，包括用户权限、角色权限及网点权限
	 *
	 * @param tenantId 租户ID
	 * @param owner 用户ID
	 * @return 返回满足条件的记录
	 */
	public List<Permission> findAllPermissionByUserId(Integer tenantId, String owner);

	/**
	 *
	 * 获取用户所有的权限，用户权限+角色权限合并的结果集
	 *
	 * @param userId 用户id
	 * @return actionCode集合
	 * @return 返回满足条件的记录
	 */
	public List<String> findActionMerge(Integer userId);

	/**
	 *
	 * 获取用户所有的权限，指定权限+角色权限+指派权限集合
	 *
	 * @param tenantId
	 * @param userId
	 * @return 返回满足条件的记录
	 */
	public List<Permission> findInUser(Integer tenantId, List<Integer> userIds);

	/**
	 *
	 * 根据用户和业务编号查询
	 *
	 * @param tenantId
	 * @param userIds 多个用户，当前用户加上+指派权限的用户权限
	 * @param boCode
	 * @return 返回满足条件的记录
	 */
	public List<Permission> findByUsersAndBocode(Integer tenantId, List<Integer> userIds, String boCode);
}
