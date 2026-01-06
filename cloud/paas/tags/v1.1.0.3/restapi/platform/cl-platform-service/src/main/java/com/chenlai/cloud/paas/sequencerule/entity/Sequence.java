/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.entity;

/**
 * 单号规则流水号
 * 
 * @author jerry.chen
 */
public class Sequence {

	/**
	 * 业务对象
	 */
	private String boCode;

	/**
	 * 字段名
	 */
	private String fieldCode;

	/**
	 * 租户id
	 */
	private Integer tenantId;

	/**
	 * 最新的流水号
	 */
	private Integer maxSequence;

	/**
	 * 流水号前缀
	 */
	private String prefixStr;

	public String getPrefixStr() {
		return prefixStr;
	}

	public void setPrefixStr(String prefixStr) {
		this.prefixStr = prefixStr;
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

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public Integer getMaxSequence() {
		return maxSequence;
	}

	public void setMaxSequence(Integer maxSequence) {
		this.maxSequence = maxSequence;
	}

}
