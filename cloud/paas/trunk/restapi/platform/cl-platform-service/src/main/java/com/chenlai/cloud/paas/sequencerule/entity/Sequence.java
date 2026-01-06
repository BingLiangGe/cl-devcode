/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.entity;

import java.util.List;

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

	private String productCode;

	private List<String> productCodes;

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

	/**
	 * 获取产品编码列表
	 *
	 * @return productCodes 产品编码列表
	 */
	public List<String> getProductCodes() {
		return productCodes;
	}

	/**
	 * 设置产品编码列表
	 * 
	 * @param productCodes 产品编码列表
	 */
	public void setProductCodes(List<String> productCodes) {
		this.productCodes = productCodes;
	}
}
