/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.department.Department;
import com.chenlai.cloud.paas.user.User;

/**
 * 租户数据初始化DAO层接口
 *
 * @author Terry.Zhong
 *
 */
public interface IInitializerDao extends IPaasMarker {

	/**
	 * 初始化租户的网点数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initBranchData(Branch branch);

	/**
	 * 初始化租户的用户数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initUserData(User user);

	/**
	 * 初始化租户的业务对象数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 * 
	 */
	public void initObjectMetaData(@Param(value = "tenantId") Integer tenantId, @Param(value = "productCode") String productCode);

	/**
	 * 初始化租户的业务对象属性数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initFieldMetaData(@Param(value = "tenantId") Integer tenantId, @Param(value = "productCode") String productCode);

	/**
	 * 初始化租户的缓存配置变更记录数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initChangeVersionData(@Param(value = "tenantId") Integer tenantId, @Param(value = "productCode") String productCode);

	/**
	 * 初始化租户的权限数据
	 *
	 * @param tenantId 租户ID
	 * @param owner 用户ID或角色ID或网点编号
	 * @param productCode 产品代码
	 */
	public void initAuthPermissionData(@Param(value = "tenantId") Integer tenantId, @Param(value = "owner") String owner,
			@Param(value = "productCode") String productCode);

	/**
	 * 初始化租户的角色数据
	 *
	 * @param params 参数键值对
	 */
	public void initAuthRoleData(Map<String, Object> params);

	/**
	 * 初始化租户的权限数据
	 *
	 * @param roleId 角色ID
	 * @param userId 用户ID
	 */
	public void initAuthUserRoleData(@Param(value = "roleId") Integer roleId, @Param(value = "userId") Integer userId);

	/**
	 * 初始化租户的业务场景配置数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initBizConfigData(@Param(value = "tenantId") Integer tenantId, @Param(value = "productCode") String productCode);

	/**
	 * 初始化租户的报表模板主表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initReportTemplateData(@Param(value = "tenantId") Integer tenantId);

	/**
	 * 查询租户的报表模板主表数据
	 *
	 * @param tenantId 租户ID
	 */
	public List<Map<String, Object>> findReportTemplateData(@Param(value = "tenantId") Integer tenantId);

	/**
	 * 初始化租户的打印模板相关表的数据
	 *
	 * @param reportTemplateId 模板ID
	 * @param reportTemplateName 模板名称
	 */
	public void initReportTemplateTableData(@Param(value = "reportTemplateId") Integer reportTemplateId,
			@Param(value = "reportTemplateName") String reportTemplateName);

	/**
	 * 初始化租户的报表子表的数据
	 *
	 * @param reportTemplateId 模板ID
	 * @param reportTemplateName 模板名称
	 */
	public void initReportUserDefinedFieldData(@Param(value = "reportTemplateId") Integer reportTemplateId,
			@Param(value = "reportTemplateName") String reportTemplateName);

	/**
	 * 初始化租户的公司区域表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initCompanyAreaData(@Param(value = "tenantId") Integer tenantId);

	/**
	 * 初始化租户的问题件类型表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initTroubleTypeData(@Param(value = "tenantId") Integer tenantId);

	/**
	 * 初始化租户的币种表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initCurrencyData(@Param(value = "tenantId") Integer tenantId);

	/**
	 * 初始化租户的部门表数据
	 *
	 * @param department 部门
	 */
	public void initDepartmentData(Department department);

	/**
	 * 初始化租户的职位表数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param deptId 部门ID
	 */
	public void initPositionData(@Param(value = "tenantId") Integer tenantId, @Param(value = "branchCode") String branchCode,
			@Param(value = "deptId") Integer deptId);

	/**
	 * 初始化租户的员工类型表数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 */
	public void initStaffTypeData(@Param(value = "tenantId") Integer tenantId, @Param(value = "branchCode") String branchCode);

	/**
	 * 初始化租户的客户类型表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initCustomerTypeData(@Param(value = "tenantId") Integer tenantId);

	/**
	 * 初始化租户的送货方式表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initShippingMethodData(@Param(value = "tenantId") Integer tenantId);

	/**
	 * 初始化租户的运输类型表数据
	 *
	 * @param tenantId 租户ID
	 */
	public void initTransportTypeData(@Param(value = "tenantId") Integer tenantId);

	/**
	 * 查询租户的单号规则主表数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public List<Map<String, Object>> findSequenceRuleData(@Param(value = "tenantId") Integer tenantId,
			@Param(value = "productCode") String productCode);

	/**
	 * 初始化租户的单号规则主表的数据
	 *
	 * @param tenantId 租户ID
	 * @param productCode 产品代码
	 */
	public void initSequenceRuleData(@Param(value = "tenantId") Integer tenantId, @Param(value = "productCode") String productCode);

	/**
	 * 初始化租户的单号规则明细表的数据
	 *
	 * @param tenantId 租户ID
	 * @param ruleId 单号规则ID
	 * @param oldRuleId 旧单号规则ID
	 */
	public void initSequenceRuleItemData(@Param(value = "tenantId") Integer tenantId, @Param(value = "ruleId") Integer ruleId,
			@Param(value = "oldRuleId") Integer oldRuleId);
}
