/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.tenant.entity.CustomTenantAndUser;
import com.chenlai.cloud.paas.tenant.entity.Tenant;

/**
 * 租户DAO
 *
 * @author Lance.Lin
 *
 */
public interface ITenantDao extends IPaasMarker {

	/**
	 * 添加租户信息
	 *
	 * @param tenant 租户
	 */
	public void insert(Tenant tenant);

	/**
	 * 更新租户表单
	 *
	 * @param tenant 租户
	 * @return
	 */
	public boolean update(Tenant tenant);

	/**
	 * 根据ID修改租户的图标路径
	 *
	 * @param tenant 租户图标地址
	 * @return true:成功 false:失败
	 */
	public boolean updateTenantLogoById(Tenant tenant);

	/**
	 * 查询租户表单结果集
	 *
	 * @param tenant 租户
	 * @return
	 */
	public List<Tenant> findByTenant(Tenant tenant);

	/**
	 * 根据租户ID删除
	 *
	 * @param tenantId 租户ID
	 * @return
	 */
	public boolean delete(Integer tenantId);

	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID，新增时填-1
	 * @param tenantCode 租户编码
	 * @param tenantName 租户代号
	 * @param tenantName 租户名称
	 * @param tenantShortName 租户简称
	 * @return 满足条件的记录数
	 */
	public Integer findTenantCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "tenantCode") String tenantCode,
			@Param(value = "tenantShortCode") String tenantShortCode, @Param(value = "tenantName") String tenantName,
			@Param(value = "shortName") String shortName);

	/**
	 *
	 * 根据租户编码查询租户信息
	 *
	 * @param tenantCode 租户编号
	 * @return
	 */
	public Tenant findByCode(String tenantCode);

	/**
	 *
	 * 根据租户代号查询租户信息
	 *
	 * @param tenantShortCode 租户代号
	 * @return
	 */
	public Tenant findByTenantShortCode(String tenantShortCode);

	/**
	 *
	 * 根据租户Id查询租户信息
	 *
	 * @param tenantCode 租户编码
	 * @return
	 */
	public Tenant findById(Integer tenantId);

	/**
	 * 
	 * 查找用户下的所有用户
	 * 
	 * @param receiverIds 消息接收者列表集合
	 * @return
	 */
	public List<CustomTenantAndUser> findUserByTenant(@Param("receiverIdsList") List<Integer> receiverIdsList);

	/**
	 * 查找用户下的管理员
	 *
	 * @param receiverIds
	 * @return
	 */
	public List<CustomTenantAndUser> findAdminByTenant(@Param("receiverIdsList") List<Integer> receiverIdsList);
}
