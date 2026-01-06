/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.export;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 导出模板实体类
 * 
 * @author arvin.yang
 */
public class ExportTemplate extends AbstractStaticEntity {

	private static final long serialVersionUID = 1799244220356988261L;

	private Integer exportId;

	private Integer tenantId;

	private Integer ownerType;

	private String owner;

	private String boCode;

	private String fieldCode;

	private String templateName;

	private String fieldCodes;

	private Integer tabIndex;

	private String productCode;

	/**
	 * 获取模板字段排序号
	 *
	 * @return tabIndex 模板字段排序号
	 */
	public Integer getTabIndex() {
		return tabIndex;
	}

	/**
	 * 设置模板字段排序号
	 *
	 * @param tabIndex 模板字段排序号
	 */
	public void setTabIndex(Integer tabIndex) {
		this.tabIndex = tabIndex;
	}

	/**
	 * 获取字段组（逗号隔开）
	 *
	 * @return fieldCodes 字段组（逗号隔开）
	 */
	public String getFieldCodes() {
		return fieldCodes;
	}

	/**
	 * 设置字段组（逗号隔开）
	 *
	 * @param fieldCodes 字段组（逗号隔开）
	 */
	public void setFieldCodes(String fieldCodes) {
		this.fieldCodes = fieldCodes;
	}

	/**
	 * 获取导出列ID
	 *
	 * @return exportId 导出列ID
	 */
	public Integer getExportId() {
		return exportId;
	}

	/**
	 * 设置导出列ID
	 *
	 * @param exportId 导出列ID
	 */
	public void setExportId(Integer exportId) {
		this.exportId = exportId;
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取所属对象
	 *
	 * @return ownerType 所属对象
	 */
	public Integer getOwnerType() {
		return ownerType;
	}

	/**
	 * 设置所属对象
	 *
	 * @param ownerType 所属对象
	 */
	public void setOwnerType(Integer ownerType) {
		this.ownerType = ownerType;
	}

	/**
	 * 获取用户ID或网点编号
	 *
	 * @return owner 用户ID或网点编号
	 */
	public String getOwner() {
		return owner;
	}

	/**
	 * 设置用户ID或网点编号
	 *
	 * @param owner 用户ID或网点编号
	 */
	public void setOwner(String owner) {
		this.owner = owner;
	}

	/**
	 * 获取业务对象编码
	 *
	 * @return boCode 业务对象编码
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置业务对象编码
	 *
	 * @param boCode 业务对象编码
	 */
	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	/**
	 * 获取字段编码
	 *
	 * @return fieldCode 字段编码
	 */
	public String getFieldCode() {
		return fieldCode;
	}

	/**
	 * 设置字段编码
	 *
	 * @param fieldCode 字段编码
	 */
	public void setFieldCode(String fieldCode) {
		this.fieldCode = fieldCode;
	}

	/**
	 * 获取模板名称
	 *
	 * @return templateName 模板名称
	 */
	public String getTemplateName() {
		return templateName;
	}

	/**
	 * 设置模板名称
	 *
	 * @param templateName 模板名称
	 */
	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}

	/**
	 * 获取产品代码
	 *
	 * @return productCode 产品代码
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * 设置产品代码
	 * 
	 * @param productCode 产品代码
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
}
