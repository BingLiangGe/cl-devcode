/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.service;

import java.io.Serializable;

/**
 * 上下文数据
 *
 * @author Terry.Zhong
 */
public class CLServiceContext implements Serializable {

	private static final long serialVersionUID = 2034562297323745700L;

	private Integer tenantId;

	private String branchCode;

	private Integer userId;

	private Integer clientType;

	private String productName;

	private String productCode;

	private String languageCode;

	private String actionCode;

	private String bocode;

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
	 * 获取网点编码
	 *
	 * @return branchCode 网点编码
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点编码
	 *
	 * @param branchCode 网点编码
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取用户ID
	 *
	 * @return userId 用户ID
	 */
	public Integer getUserId() {
		return userId;
	}

	/**
	 * 设置用户ID
	 *
	 * @param userId 用户ID
	 */
	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	/**
	 * 获取客户端类型。可选值为：0-Server 1-Browser， 2-Mobile
	 *
	 * @return clientType 客户端类型
	 */
	public final Integer getClientType() {
		return clientType;
	}

	/**
	 * 设置客户端类型。可选值为：0-Server 1-Browser， 2-Mobile
	 *
	 * @param clientType 客户端类型
	 */
	public final void setClientType(Integer clientType) {
		this.clientType = clientType;
	}

	/**
	 * 获取产品名称
	 *
	 * @return productName 产品名称
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * 设置产品名称
	 *
	 * @param productName 产品名称
	 */
	public void setProductName(String productName) {
		this.productName = productName;
	}

	/**
	 * 获取语言编码
	 *
	 * @return languageCode 语言编码
	 */
	public String getLanguageCode() {
		return languageCode;
	}

	/**
	 * 设置语言编码
	 *
	 * @param languageCode 语言编码
	 */
	public void setLanguageCode(String languageCode) {
		this.languageCode = languageCode;
	}

	/**
	 * 获取动作编码
	 *
	 * @return actionCode 动作编码
	 */
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * 设置动作编码
	 *
	 * @param actionCode 动作编码
	 */
	public void setActionCode(String actionCode) {
		this.actionCode = actionCode;
	}

	/**
	 * 获取业务对象编码
	 *
	 * @return bocode 业务对象编码
	 */
	public String getBocode() {
		return bocode;
	}

	/**
	 * 设置业务对象编码
	 *
	 * @param bocode 业务对象编码
	 */
	public void setBocode(String bocode) {
		this.bocode = bocode;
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
}
