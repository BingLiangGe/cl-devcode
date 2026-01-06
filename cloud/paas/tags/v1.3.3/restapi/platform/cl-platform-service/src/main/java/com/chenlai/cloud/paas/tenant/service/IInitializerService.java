/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.service;

import com.chenlai.cloud.paas.tenant.entity.Tenant;

/**
 * 租户数据初始化服务层接口
 *
 * @author Terry.Zhong
 *
 */
// @@check 初始化数据需考虑配置化 - Tony
public interface IInitializerService {

	/**
	 * 初始化租户的系统数据
	 *
	 * @param tenant 租户数据
	 * @param productCode 产品代码
	 */
	public void initData(Tenant tenant, String productCode);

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
	 * @param productCode 产品代码
	 */
	public void initObjectMetaData(Integer tenantId, String productCode);

	/**
	 * 初始化租户的业务对象属性数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initFieldMetaData(Integer tenantId, String productCode);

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
	public void initTroubleTypeData(Integer tenantId);

	/**
	 * 初始化租户的车辆供应商表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initVehicleSupplierData(Integer tenantId);

	/**
	 * 初始化租户的币种表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initCurrencyData(Integer tenantId);

	/**
	 * 初始化租户的费用表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initFeeData(Integer tenantId);

	/**
	 * 初始化租户的部门表数据
	 *
	 * @param tenantId 租户ID
	 * @return 部门ID
	 */
	public Integer initDepartmentData(Integer tenantId);

	/**
	 * 初始化租户的职位表数据
	 *
	 * @param tenantId 租户ID
	 * @param deptId 部门ID
	 */
	public void initPositionData(Integer tenantId, Integer deptId);

	/**
	 * 初始化租户的员工类型表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initStaffTypeData(Integer tenantId);

	/**
	 * 初始化租户的客户类型表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initCustomerTypeData(Integer tenantId);

	/**
	 * 初始化租户的货物类型表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initGoodsTypeData(Integer tenantId);

	/**
	 * 初始化租户的车辆类型表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initVehicleTypeData(Integer tenantId);

	/**
	 * 初始化租户的包装类型表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initPackageTypeData(Integer tenantId);

	/**
	 * 初始化租户的收货方式表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initPickupMethodData(Integer tenantId);

	/**
	 * 初始化租户的送货方式表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initShippingMethodData(Integer tenantId);

	/**
	 * 初始化租户的运输类型表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initTransportTypeData(Integer tenantId);

	/**
	 * 初始化租户的参数配置表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initTenantSettingData(Integer tenantId);
}
