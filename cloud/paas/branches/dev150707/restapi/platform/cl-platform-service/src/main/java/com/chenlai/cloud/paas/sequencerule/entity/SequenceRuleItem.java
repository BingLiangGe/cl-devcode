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
	private static final long serialVersionUID = 887554197735863293L;

	private Integer ruleItemId;

	private Integer tenantId;

	private Integer ruleId;

	private String ruleItem;

	private String itemArg;

	private Integer itemOrder;

	private String ruleFieldName;

	private String ruleDateFormat;

	private Integer ruleFieldType;

	private String boCode;

	private String fieldCode;

	private String boName;

	private String fieldName;

	private String productCode;

	/**
	 * 获取单号规则项id
	 *
	 * @return ruleItemId 单号规则项id
	 */
	public Integer getRuleItemId() {
		return ruleItemId;
	}

	/**
	 * 设置单号规则项id
	 *
	 * @param ruleItemId 单号规则项id
	 */
	public void setRuleItemId(Integer ruleItemId) {
		this.ruleItemId = ruleItemId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取单号规则id
	 *
	 * @return ruleId 单号规则id
	 */
	public Integer getRuleId() {
		return ruleId;
	}

	/**
	 * 设置单号规则id
	 *
	 * @param ruleId 单号规则id
	 */
	public void setRuleId(Integer ruleId) {
		this.ruleId = ruleId;
	}

	/**
	 * 获取规则名称： constant-常量；prefix-连接符；field-字段；sequence-流水号；checkcode-校验码
	 *
	 * @return ruleItem 规则名称： constant-常量；prefix-连接符；field-字段；sequence-流水号；checkcode-校验码
	 */
	public String getRuleItem() {
		return ruleItem;
	}

	/**
	 * 设置规则名称： constant-常量；prefix-连接符；field-字段；sequence-流水号；checkcode-校验码
	 *
	 * @param ruleItem 规则名称： constant-常量；prefix-连接符；field-字段；sequence-流水号；checkcode-校验码
	 */
	public void setRuleItem(String ruleItem) {
		this.ruleItem = ruleItem;
	}

	/**
	 * 获取规则项参数
	 *
	 * @return itemArg 规则项参数
	 */
	public String getItemArg() {
		return itemArg;
	}

	/**
	 * 设置规则项参数
	 *
	 * @param itemArg 规则项参数
	 */
	public void setItemArg(String itemArg) {
		this.itemArg = itemArg;
	}

	/**
	 * 获取规则项排序号
	 *
	 * @return itemOrder 规则项排序号
	 */
	public Integer getItemOrder() {
		return itemOrder;
	}

	/**
	 * 设置规则项排序号
	 *
	 * @param itemOrder 规则项排序号
	 */
	public void setItemOrder(Integer itemOrder) {
		this.itemOrder = itemOrder;
	}

	/**
	 * 获取字段名
	 *
	 * @return ruleFieldName 字段名
	 */
	public String getRuleFieldName() {
		return ruleFieldName;
	}

	/**
	 * 设置字段名
	 *
	 * @param ruleFieldName 字段名
	 */
	public void setRuleFieldName(String ruleFieldName) {
		this.ruleFieldName = ruleFieldName;
	}

	/**
	 * 获取日期格式
	 *
	 * @return ruleDateFormat 日期格式
	 */
	public String getRuleDateFormat() {
		return ruleDateFormat;
	}

	/**
	 * 设置日期格式
	 *
	 * @param ruleDateFormat 日期格式
	 */
	public void setRuleDateFormat(String ruleDateFormat) {
		this.ruleDateFormat = ruleDateFormat;
	}

	/**
	 * 获取字段类型，分日期字段和普通字段
	 *
	 * @return ruleFieldType 字段类型，分日期字段和普通字段
	 */
	public Integer getRuleFieldType() {
		return ruleFieldType;
	}

	/**
	 * 设置字段类型，分日期字段和普通字段
	 *
	 * @param ruleFieldType 字段类型，分日期字段和普通字段
	 */
	public void setRuleFieldType(Integer ruleFieldType) {
		this.ruleFieldType = ruleFieldType;
	}

	/**
	 * 获取业务对象
	 *
	 * @return boCode 业务对象
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置业务对象
	 *
	 * @param boCode 业务对象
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
	 * 获取业务名称
	 *
	 * @return boName 业务名称
	 */
	public String getBoName() {
		return boName;
	}

	/**
	 * 设置业务名称
	 *
	 * @param boName 业务名称
	 */
	public void setBoName(String boName) {
		this.boName = boName;
	}

	/**
	 * 获取字段名称
	 *
	 * @return fieldName 字段名称
	 */
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * 设置字段名称
	 *
	 * @param fieldName 字段名称
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	/**
	 * 获取产品编码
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
}
