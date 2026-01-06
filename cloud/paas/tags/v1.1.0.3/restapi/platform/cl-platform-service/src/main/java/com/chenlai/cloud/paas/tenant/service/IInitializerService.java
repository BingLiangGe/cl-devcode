/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.service;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.tenant.entity.Tenant;

/**
 * 租户数据初始化服务层接口
 *
 * @author Terry.Zhong
 *
 */
public interface IInitializerService {

	/**
	 * 初始化租户的系统数据
	 *
	 * @param tenant 租户数据
	 */
	public void initData(Tenant tenant);

	/**
	 * 初始化租户的网点数据
	 *
	 * @param tenant 租户数据
	 */
	public void initBranchData(Tenant tenant);

	/**
	 * 初始化租户的用户数据
	 *
	 * @param tenant 租户数据
	 * @return 返回用户ID
	 */
	public Integer initUserData(Tenant tenant);

	/**
	 * 初始化租户的业务对象数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initObjectMetaData(Integer tenantId);

	/**
	 * 初始化租户的业务对象属性数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initFieldMetaData(Integer tenantId);

	/**
	 * 初始化租户的业务动作数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initBizActionData(Integer tenantId);

	/**
	 * 初始化租户的缓存配置数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initCacheConfigData(Integer tenantId);

	/**
	 * 初始化租户的缓存配置变更记录数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initChangeVersionData(Integer tenantId);

	/**
	 * 初始化租户的权限数据
	 *
	 * @param tenantId 租户ID
	 * @param owner 用户ID或角色ID或网点编号
	 */
	public void initAuthPermissionData(Integer tenantId, String owner);

	/**
	 * 初始化租户的角色数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编码
	 * @param userId 操作用户ID
	 * @return 返回角色ID
	 */
	public Integer initAuthRoleData(Integer tenantId, String branchCode, Integer userId);

	/**
	 * 初始化租户的用户角色数据
	 *
	 * @param roleId 角色ID
	 * @param userId 用户ID
	 */
	public void initAuthUserRoleData(Integer roleId, Integer userId);

	/**
	 * 初始化租户的业务场景配置数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initBizConfigData(Integer tenantId);

	/**
	 * 初始化租户的报表模板主表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initReportTemplateData(Integer tenantId);

	/**
	 * 初始化租户的打印模板相关表的数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initReportTemplateTableData(Integer tenantId);

	/**
	 * 初始化租户的报表子表的数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initReportUserDefinedFieldData(Integer tenantId);

	/**
	 * 初始化租户的公司区域表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initCompanyAreaData(Integer tenantId);

	/**
	 * 初始化租户的问题件类型表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initTroubleTypeData(@Param(value = "tenantId") Integer tenantId);
}
