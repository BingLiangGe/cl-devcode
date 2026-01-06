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

	/**
	 * 规则定义ID，自增长
	 */
	private Integer ruleId;

	/**
	 * 租户ID
	 */
	private Integer tenantId;

	/**
	 * 业务编号
	 */
	private String boCode;

	/**
	 * 字段名称
	 */
	private String fieldCode;

	/**
	 * 规则描述
	 */
	private String remark;

	public Integer getRuleId() {
		return ruleId;
	}

	public void setRuleId(Integer ruleId) {
		this.ruleId = ruleId;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getBoCode() {
		return boCode;
	}

	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	public String getFieldCode() {
		return fieldCode;
	}

	public void setFieldCode(String fieldCode) {
		this.fieldCode = fieldCode;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

}
