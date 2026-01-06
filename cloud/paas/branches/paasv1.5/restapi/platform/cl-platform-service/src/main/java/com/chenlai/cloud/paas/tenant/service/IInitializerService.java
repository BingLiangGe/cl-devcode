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
	 * 初始化租户的系统数据（创建租户时初始化）
	 *
	 * @param tenant 租户数据
	 * 
	 */
	public int initData(Tenant tenant);

	/**
	 * 初始化租户的系统产品数据（购买产品时初始化）
	 *
	 * @param tenant 租户数据
	 * @param productCode 产品代码
	 */
	public void initData(Tenant tenant, String productCode, Integer userId);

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
	 * 初始化租户的缓存配置变更记录数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initChangeVersionData(Integer tenantId, String productCode);

	/**
	 * 初始化租户的权限数据
	 *
	 * @param tenantId 租户ID
	 * @param owner 用户ID或角色ID或网点编号
	 * @param productCode 产品代码
	 */
	public void initAuthPermissionData(Integer tenantId, String owner, String productCode);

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
	 * @param productCode 产品代码
	 */
	public void initBizConfigData(Integer tenantId, String productCode);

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
	 * @param productCode 产品代码
	 */
	public void initVehicleSupplierData(Integer tenantId, String productCode);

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
	 * @param productCode 产品代码
	 */
	public void initFeeData(Integer tenantId, String productCode);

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
	 * @param productCode 产品代码
	 */
	public void initGoodsTypeData(Integer tenantId, String productCode);

	/**
	 * 初始化租户的车辆类型表数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initVehicleTypeData(Integer tenantId, String productCode);

	/**
	 * 初始化租户的包装类型表数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initPackageTypeData(Integer tenantId, String productCode);

	/**
	 * 初始化租户的收货方式表数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initPickupMethodData(Integer tenantId, String productCode);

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

	/**
	 * 初始化租户的单号规则主表的数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initSequenceRuleData(Integer tenantId, String productCode);

	/**
	 * 初始化租户的单号规则明细表的数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initSequenceRuleItemData(Integer tenantId, String productCode);
}
