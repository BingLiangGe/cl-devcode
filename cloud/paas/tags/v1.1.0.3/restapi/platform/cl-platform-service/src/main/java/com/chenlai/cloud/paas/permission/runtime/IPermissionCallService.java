/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.runtime;

import java.util.List;

import com.chenlai.cloud.paas.permission.function.entity.Permission;

/**
 * 权限计算获取的service接口
 *
 * @author swing.luo
 */
public interface IPermissionCallService {

	/**
	 *
	 * 获取用户所有的权限，指定权限+角色权限+指派权限集合
	 *
	 * @param tenantId
	 * @param userId
	 * @return
	 */
	public List<Permission> findAllByUser(Integer tenantId, Integer userId);

	/**
	 *
	 * 根据用户和业务编号查询
	 *
	 * @param tenantId
	 * @param userId
	 * @param boCode
	 * @return
	 */
	public List<Permission> findByUserAndBocode(Integer tenantId, Integer userId, String boCode);

}
