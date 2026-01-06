/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.entity;

/**
 * 规则定义实体类
 *
 * @author jerry.chen
 */
public class SequenceRule {

	private Integer ruleId;

	private Integer tenantId;

	private String boCode;

	private String fieldCode;

	private String remark;

	private String productCode;

	/**
	 * 获取 产品编码
	 *
	 * @return productCode 产品编码
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * 设置产品编码
	 * 
	 * @param productCode 产品编码
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	/**
	 * 获取规则定义ID，自增长
	 *
	 * @return ruleId 规则定义ID，自增长
	 */
	public Integer getRuleId() {
		return ruleId;
	}

	/**
	 * 设置规则定义ID，自增长
	 *
	 * @param ruleId 规则定义ID，自增长
	 */
	public void setRuleId(Integer ruleId) {
		this.ruleId = ruleId;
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
	 * 获取业务编号
	 *
	 * @return boCode 业务编号
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置业务编号
	 *
	 * @param boCode 业务编号
	 */
	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	/**
	 * 获取字段名称
	 *
	 * @return fieldCode 字段名称
	 */
	public String getFieldCode() {
		return fieldCode;
	}

	/**
	 * 设置字段名称
	 *
	 * @param fieldCode 字段名称
	 */
	public void setFieldCode(String fieldCode) {
		this.fieldCode = fieldCode;
	}

	/**
	 * 获取规则描述
	 *
	 * @return remark 规则描述
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置规则描述
	 *
	 * @param remark 规则描述
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

}
