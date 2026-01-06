/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.permission.function.entity.Permission;

/**
 * 权限的Dao接口
 *
 * @author swing.luo
 */
public interface IPermissionDao extends IPaasMarker {

	/**
	 *
	 * 新增用户或者角色权限
	 *
	 * @param permission
	 */
	public void insert(Permission permission);

	/**
	 *
	 * 根据用户或角色删除权限
	 *
	 * @param tenantId 租户ID
	 * @param ownerType 所属对象类型:1=user或2=role，3=网点
	 * @param owner 用户ID或角色ID或网点编号
	 */
	public void deleteByOwner(@Param("tenantId") Integer tenantId, @Param("ownerType") int ownerType, @Param("owner") String owner);

	/**
	 * 根据owner查询权限
	 *
	 * @param tenantId 租户ID
	 * @param ownerType 所属对象类型:1=user或2=role,3=网点
	 * @param owner 用户ID,角色ID,网点编号
	 * @return 返回满足条件的记录
	 */
	public List<Permission> findByOwner(@Param("tenantId") Integer tenantId, @Param("ownerType") int ownerType, @Param("owner") String owner);

	/**
	 * 根据用户ID查询用户所有的权限，包括用户权限、角色权限及网点权限
	 *
	 * @param tenantId 租户ID
	 * @param owner 用户ID
	 * @return 返回满足条件的记录
	 */
	public List<Permission> findAllPermissionByUserId(@Param("tenantId") Integer tenantId, @Param("owner") String owner);

	/**
	 * 根据用户ID查询用户所属角色的权限
	 *
	 * @param tenantId 租户ID
	 * @param owner 用户ID
	 * @return 返回满足条件的记录
	 */
	public List<Permission> findRolePermissionByUserId(@Param("tenantId") Integer tenantId, @Param("owner") String owner);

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
	 * 删除所属对象中部分业务对象
	 *
	 * @param tenantId 租户ID
	 * @param ownerType 所属对象类型:1=user或2=role，3=网点
	 * @param owner 用户ID或角色ID或网点编号
	 * @param actioncodes 业务动作编号
	 */
	public void deleteActions(@Param("tenantId") Integer tenantId, @Param("ownerType") int ownerType, @Param("owner") String owner,
			@Param("actionCodes") String[] actionCodes);

	/**
	 *
	 * 获取多个用户权限，指定权限+角色权限结合
	 *
	 * @param tenantId
	 * @param userIds
	 * @return 返回满足条件的记录
	 */
	public List<Permission> findInUser(@Param("tenantId") Integer tenantId, @Param("userIds") List<Integer> userIds);

	/**
	 *
	 * 根据用户和业务编号查询
	 *
	 * @param tenantId
	 * @param userIds 多个用户，当前用户加上+指派权限的用户权限
	 * @param boCode
	 * @return 返回满足条件的记录
	 */
	public List<Permission> findByUsersAndBocode(@Param("tenantId") Integer tenantId, @Param("userIds") List<Integer> userIds,
			@Param("boCode") String boCode);

}
