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

	private String boCode;

	private String fieldCode;

	private Integer tenantId;

	private Integer maxSequence;

	private String prefixStr;

	/**
	 * 获取 业务对象
	 *
	 * @return boCode 业务对象
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置 业务对象
	 *
	 * @param boCode 业务对象
	 */
	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	/**
	 * 获取 字段名
	 *
	 * @return fieldCode 字段名
	 */
	public String getFieldCode() {
		return fieldCode;
	}

	/**
	 * 设置 字段名
	 *
	 * @param fieldCode 字段名
	 */
	public void setFieldCode(String fieldCode) {
		this.fieldCode = fieldCode;
	}

	/**
	 * 获取 租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取 最新的流水号
	 *
	 * @return maxSequence 最新的流水号
	 */
	public Integer getMaxSequence() {
		return maxSequence;
	}

	/**
	 * 设置 最新的流水号
	 *
	 * @param maxSequence 最新的流水号
	 */
	public void setMaxSequence(Integer maxSequence) {
		this.maxSequence = maxSequence;
	}

	/**
	 * 获取 流水号前缀
	 *
	 * @return prefixStr 流水号前缀
	 */
	public String getPrefixStr() {
		return prefixStr;
	}

	/**
	 * 设置 流水号前缀
	 *
	 * @param prefixStr 流水号前缀
	 */
	public void setPrefixStr(String prefixStr) {
		this.prefixStr = prefixStr;
	}

}
