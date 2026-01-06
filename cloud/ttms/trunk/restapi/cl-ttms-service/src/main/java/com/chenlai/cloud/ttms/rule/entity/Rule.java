/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.rule.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 单号规则实体类
 * 
 * @auther swing.luo
 */
public class Rule extends AbstractStaticEntity {
	private static final long serialVersionUID = 6770368330560906703L;

	private Integer ruleId;

	private Integer tenantId;

	private Integer ruleType;

	private Integer maxLen;

	private Integer minLen;

	private String prefix;

	private String surfix;

	private Integer checksum;

	private String expression;

	/**
	 * 正则表达式
	 */
	private String regex;

	/**
	 * 获取主键
	 *
	 * @return ruleId 主键
	 */
	public Integer getRuleId() {
		return ruleId;
	}

	/**
	 * 设置主键
	 *
	 * @param ruleId 主键
	 */
	public void setRuleId(Integer ruleId) {
		this.ruleId = ruleId;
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
	 * 获取0:运单 1:子单 2:袋号 3:操作员 4:目的地 5:网点 6:客户 7:回单
	 *
	 * @return ruleType 0:运单 1:子单 2:袋号 3:操作员 4:目的地 5:网点 6:客户 7:回单
	 */
	public Integer getRuleType() {
		return ruleType;
	}

	/**
	 * 设置0:运单 1:子单 2:袋号 3:操作员 4:目的地 5:网点 6:客户 7:回单
	 *
	 * @param ruleType 0:运单 1:子单 2:袋号 3:操作员 4:目的地 5:网点 6:客户 7:回单
	 */
	public void setRuleType(Integer ruleType) {
		this.ruleType = ruleType;
	}

	/**
	 * 获取最大长度
	 *
	 * @return maxLen 最大长度
	 */
	public Integer getMaxLen() {
		return maxLen;
	}

	/**
	 * 设置最大长度
	 *
	 * @param maxLen 最大长度
	 */
	public void setMaxLen(Integer maxLen) {
		this.maxLen = maxLen;
	}

	/**
	 * 获取最小长度
	 *
	 * @return minLen 最小长度
	 */
	public Integer getMinLen() {
		return minLen;
	}

	/**
	 * 设置最小长度
	 *
	 * @param minLen 最小长度
	 */
	public void setMinLen(Integer minLen) {
		this.minLen = minLen;
	}

	/**
	 * 获取前缀
	 *
	 * @return prefix 前缀
	 */
	public String getPrefix() {
		return prefix;
	}

	/**
	 * 设置前缀
	 *
	 * @param prefix 前缀
	 */
	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	/**
	 * 获取后缀
	 *
	 * @return surfix 后缀
	 */
	public String getSurfix() {
		return surfix;
	}

	/**
	 * 设置后缀
	 *
	 * @param surfix 后缀
	 */
	public void setSurfix(String surfix) {
		this.surfix = surfix;
	}

	/**
	 * 获取校验位
	 *
	 * @return checksum 校验位
	 */
	public Integer getChecksum() {
		return checksum;
	}

	/**
	 * 设置校验位
	 *
	 * @param checksum 校验位
	 */
	public void setChecksum(Integer checksum) {
		this.checksum = checksum;
	}

	/**
	 * 获取表达式
	 *
	 * @return expression 表达式
	 */
	public String getExpression() {
		return expression;
	}

	/**
	 * 设置表达式
	 *
	 * @param expression 表达式
	 */
	public void setExpression(String expression) {
		this.expression = expression;
	}

	public String getRegex() {
		StringBuffer reg = new StringBuffer();
		int prefixLen = this.prefix == null ? 0 : this.prefix.length();
		int surfixLen = this.surfix == null ? 0 : this.surfix.length();

		int max = (this.maxLen - prefixLen - surfixLen);
		int min = (this.minLen - prefixLen - surfixLen);

		reg.append("^(" + (this.prefix == null ? "" : this.prefix));
		reg.append("\\d");
		reg.append("{" + (min) + "," + max + "}");
		reg.append((this.surfix == null ? "" : this.surfix));

		reg.append(")$");
		regex = reg.toString();
		return regex;
	}

	public void setRegex(String regex) {
		this.regex = regex;
	}
}
