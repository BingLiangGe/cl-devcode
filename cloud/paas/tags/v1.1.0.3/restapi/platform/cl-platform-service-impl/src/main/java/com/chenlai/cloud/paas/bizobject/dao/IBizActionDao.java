/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.bizobject.entity.BizAction;

/**
 * 业务动作Dao
 *
 * @author swing.luo
 */
public interface IBizActionDao extends IPaasMarker {

	/**
	 *
	 * 根据租户id查询业务动作
	 *
	 * @param tenantId 租户id
	 * @return 业务动作列表
	 */
	public List<BizAction> findByTenantId(Integer tenantId);

	/**
	 *
	 * 查询用户,角色,网点所拥有的权限
	 *
	 * @param tenantId 租户id
	 * @param ownerType 所属对象类型:1=user或2=role,3=网点
	 * @param owner 用户ID,角色ID,网点编号
	 * @return
	 */
	public List<BizAction> findByOwner(@Param("tenantId") Integer tenantId, @Param("ownerType") Integer ownerType, @Param("owner") String owner);

	/**
	 *
	 * 根据code批量查询业务动作信息
	 *
	 * @param tenantId
	 * @param actionCodes
	 * @return
	 */
	public List<BizAction> findUserMenuByUserId(@Param("tenantId") Integer tenantId, @Param("sysUserId") Integer sysUserId);

	/**
	 *
	 * 根据租户id和业务编号查询
	 *
	 * @param tenantId
	 * @param boCode
	 * @return
	 */
	public List<BizAction> findByBoCode(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode);

	/**
	 *
	 * 新增业务动作
	 *
	 * @param action
	 */
	public void insert(BizAction action);
}
