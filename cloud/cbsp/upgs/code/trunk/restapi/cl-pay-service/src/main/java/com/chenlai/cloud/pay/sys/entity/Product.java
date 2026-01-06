/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.sys.entity;

/**
 * 产品
 * 
 * @author swing.luo
 */
public class Product {
	private String productCode;

	private String productName;

	private String productKey;

	private String remark;

	/**
	 * 设置产品编号
	 *
	 * @param productCode 产品编号
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	/**
	 * 获取产品编号
	 *
	 * @return productCode 产品编号
	 */
	public String getProductCode() {
		return this.productCode;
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
	 * 获取产品名称
	 *
	 * @return productName 产品名称
	 */
	public String getProductName() {
		return this.productName;
	}

	/**
	 * 设置产品密钥
	 *
	 * @param productKey 产品密钥
	 */
	public void setProductKey(String productKey) {
		this.productKey = productKey;
	}

	/**
	 * 获取产品密钥
	 *
	 * @return productKey 产品密钥
	 */
	public String getProductKey() {
		return this.productKey;
	}

	/**
	 * 设置备注
	 *
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return this.remark;
	}

}
