/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.rule;

import com.chenlai.cloud.ems.entity.AbstractStaticEntity;

/**
 * 单号规则实体类
 * 
 * @auther piano.pi
 */
public class Rule extends AbstractStaticEntity {
	/**
	 * 主键
	 */
	private Integer ruleId;

	/**
	 * 租户ID
	 */
	private Integer tenantId;

	/**
	 * 单号类型
	 */
	private Integer ruleType;

	/**
	 * 最大长度
	 */
	private Integer maxLen;

	/**
	 * 最小长度
	 */
	private Integer minLen;

	/**
	 * 前缀
	 */
	private String prefix;

	/**
	 * 后缀
	 */
	private String surfix;

	/**
	 * 校验位
	 */
	private Integer checkSum;

	/**
	 * 表达式
	 */
	private String expression;

	/**
	 * 租户名称
	 */
	private String tenantName;

	/**
	 * 信丰字段： 14位长的单号截成12位标识；0：不截断，1：要载断
	 */
	private Integer truncFlag;

	/**
	 * 正则表达式
	 */
	private String regex;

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

	public Integer getRuleType() {
		return ruleType;
	}

	public void setRuleType(Integer ruleType) {
		this.ruleType = ruleType;
	}

	public Integer getMaxLen() {
		return maxLen;
	}

	public void setMaxLen(Integer maxLen) {
		this.maxLen = maxLen;
	}

	public Integer getMinLen() {
		return minLen;
	}

	public void setMinLen(Integer minLen) {
		this.minLen = minLen;
	}

	public String getPrefix() {
		return prefix;
	}

	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}

	public String getSurfix() {
		return surfix;
	}

	public void setSurfix(String surfix) {
		this.surfix = surfix;
	}

	public Integer getCheckSum() {
		return checkSum;
	}

	public void setCheckSum(Integer checkSum) {
		this.checkSum = checkSum;
	}

	public String getExpression() {
		return expression;
	}

	public void setExpression(String expression) {
		this.expression = expression;
	}

	public String getTenantName() {
		return tenantName;
	}

	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

	public Integer getTruncFlag() {
		return truncFlag;
	}

	public void setTruncFlag(Integer truncFlag) {
		this.truncFlag = truncFlag;
	}

	@Override
	public String toString() {
		return "Rule [tenantId=" + tenantId + ", ruleType=" + ruleType + ", maxLen=" + maxLen + ", minLen=" + minLen + ", prefix=" + prefix
				+ ", surfix=" + surfix + ", checkSum=" + checkSum + ", expression=" + expression + ", tenantName=" + tenantName + ", regex=" + regex
				+ "]";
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
