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
	 * 查询用户,角色,网点所拥有的权限
	 *
	 * @param tenantId 租户id
	 * @param ownerType 所属对象类型:1=user或2=role,3=网点
	 * @param owner 用户ID,角色ID,网点编号
	 * @param productCodes 产品编码列表
	 * @return
	 */
	public List<BizAction> findByOwner(@Param("tenantId") Integer tenantId, @Param("ownerType") Integer ownerType, @Param("owner") String owner,
			@Param("productCodes") List<String> productCodes);

	/**
	 *
	 * 根据用户ID查询用户在某一产品的权限
	 *
	 * @param tenantId 租户ID
	 * @param sysUserId 用户ID
	 * @param productCode 产品代码
	 * @return
	 */
	public List<BizAction> findUserMenuByUserId(@Param("tenantId") Integer tenantId, @Param("sysUserId") Integer sysUserId,
			@Param("productCodes") List<String> productCodes);

	/**
	 *
	 * 根据产品代码和业务编号查询
	 *
	 * @param boCode 业务对象编码
	 * @param productCodes 产品编码列表
	 * @return
	 */
	public List<BizAction> findByBoCode(@Param("boCode") String boCode, @Param("productCodes") List<String> productCodes);
}
