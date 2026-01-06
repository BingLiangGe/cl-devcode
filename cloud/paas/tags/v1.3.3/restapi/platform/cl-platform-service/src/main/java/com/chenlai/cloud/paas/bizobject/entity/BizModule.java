/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 业务模块对象
 * 
 * @auther Terry.Zhong
 */
public class BizModule extends AbstractStaticEntity {
	private static final long serialVersionUID = 8995587390517525280L;

	private Integer tenantId;

	private Integer moduleId;

	private String moduleCode;

	private String moduleName;

	private Integer parentModuleId;

	private String productCode;

	private String remark;

	public BizModule() {
		super();
	}

	public BizModule(Integer tenantId) {
		super();
		this.tenantId = tenantId;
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
	 * 获取模块ID
	 *
	 * @return moduleId 模块ID
	 */
	public Integer getModuleId() {
		return moduleId;
	}

	/**
	 * 设置模块ID
	 * 
	 * @param moduleId 模块ID
	 */
	public void setModuleId(Integer moduleId) {
		this.moduleId = moduleId;
	}

	/**
	 * 获取模块编码
	 *
	 * @return moduleCode 模块编码
	 */
	public String getModuleCode() {
		return moduleCode;
	}

	/**
	 * 设置模块编码
	 * 
	 * @param moduleCode 模块编码
	 */
	public void setModuleCode(String moduleCode) {
		this.moduleCode = moduleCode;
	}

	/**
	 * 获取业务模块名称
	 *
	 * @return moduleName 业务模块名称
	 */
	public String getModuleName() {
		return moduleName;
	}

	/**
	 * 设置业务模块名称
	 * 
	 * @param moduleName 业务模块名称
	 */
	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}

	/**
	 * 获取父级业务模块
	 *
	 * @return parentModuleId 父级业务模块
	 */
	public Integer getParentModuleId() {
		return parentModuleId;
	}

	/**
	 * 设置父级业务模块
	 * 
	 * @param parentModuleId 父级业务模块
	 */
	public void setParentModuleId(Integer parentModuleId) {
		this.parentModuleId = parentModuleId;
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

	/**
	 * 获取备注信息
	 *
	 * @return remark 备注信息
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注信息
	 * 
	 * @param remark 备注信息
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Override
	public String toString() {
		return "BizModule [tenantId=" + tenantId + ", moduleId=" + moduleId + ", moduleCode=" + moduleCode + ", moduleName=" + moduleName
				+ ", parentModuleId=" + parentModuleId + ", productCode=" + productCode + ", remark=" + remark + "]";
	}
}
