/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 单号规则明细项表
 * 
 * @author jerry.chen
 */
public class SequenceRuleItem extends AbstractStaticEntity {

	/**
	 * 单号规则项id
	 */
	private Integer ruleItemId;

	/**
	 * 租户id
	 */
	private Integer tenantId;

	/**
	 * 单号规则id
	 */
	private Integer ruleId;

	/**
	 * 规则名称： constant-常量；prefix-连接符；field-字段；sequence-流水号；checkcode-校验码
	 */
	private String ruleItem;

	/**
	 * 规则项参数
	 */
	private String itemArg;

	/**
	 * 规则项排序号
	 */
	private Integer itemOrder;

	/**
	 * 字段名
	 */
	private String ruleFieldName;

	/**
	 * 日期格式
	 */
	private String ruleDateFormat;

	/**
	 * 字段类型，分日期字段和普通字段
	 */
	private Integer ruleFieldType;

	/**
	 * 业务对象
	 */
	private String boCode;

	/**
	 * 字段编码
	 */
	private String fieldCode;

	private String boName;

	private String fieldName;

	/**
	 * 获取业务对象名称
	 *
	 * @return boName 业务对象名称
	 */
	public String getBoName() {
		return boName;
	}

	/**
	 * 设置业务对象名称
	 *
	 * @param boName 业务对象名称
	 */
	public void setBoName(String boName) {
		this.boName = boName;
	}

	/**
	 * 获取字段属性名称
	 *
	 * @return fieldName 字段属性名称
	 */
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * 设置字段属性名称
	 *
	 * @param fieldName 字段属性名称
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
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

	public Integer getRuleFieldType() {
		return ruleFieldType;
	}

	public void setRuleFieldType(Integer ruleFieldType) {
		this.ruleFieldType = ruleFieldType;
	}

	public String getRuleFieldName() {
		return ruleFieldName;
	}

	public void setRuleFieldName(String ruleFieldName) {
		this.ruleFieldName = ruleFieldName;
	}

	public String getRuleDateFormat() {
		return ruleDateFormat;
	}

	public void setRuleDateFormat(String ruleDateFormat) {
		this.ruleDateFormat = ruleDateFormat;
	}

	public Integer getRuleItemId() {
		return ruleItemId;
	}

	public void setRuleItemId(Integer ruleItemId) {
		this.ruleItemId = ruleItemId;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public Integer getRuleId() {
		return ruleId;
	}

	public void setRuleId(Integer ruleId) {
		this.ruleId = ruleId;
	}

	public String getRuleItem() {
		return ruleItem;
	}

	public void setRuleItem(String ruleItem) {
		this.ruleItem = ruleItem;
	}

	public String getItemArg() {
		return itemArg;
	}

	public void setItemArg(String itemArg) {
		this.itemArg = itemArg;
	}

	public Integer getItemOrder() {
		return itemOrder;
	}

	public void setItemOrder(Integer itemOrder) {
		this.itemOrder = itemOrder;
	}

}
