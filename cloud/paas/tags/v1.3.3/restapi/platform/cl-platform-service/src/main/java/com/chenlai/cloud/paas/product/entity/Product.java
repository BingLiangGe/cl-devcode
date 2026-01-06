/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * SAAS提供的产品定义
 * 
 * @auther Tony.Tong
 */
public class Product extends AbstractStaticEntity {

	private static final long serialVersionUID = 7726634679918351155L;

	private String productCode;

	private String productName;

	private String dbSchema;

	private String mainPage;

	private String remark;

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
	 * 获取数据库schema#产品所对应的数据库schema，bo_bizobjectmeta表如果没有配置，则取该值
	 *
	 * @return dbSchema 数据库schema#产品所对应的数据库schema，bo_bizobjectmeta表如果没有配置，则取该值
	 */
	public String getDbSchema() {
		return dbSchema;
	}

	/**
	 * 设置数据库schema#产品所对应的数据库schema，bo_bizobjectmeta表如果没有配置，则取该值
	 *
	 * @param dbSchema 数据库schema#产品所对应的数据库schema，bo_bizobjectmeta表如果没有配置，则取该值
	 */
	public void setDbSchema(String dbSchema) {
		this.dbSchema = dbSchema;
	}

	/**
	 * 获取产品主页地址
	 *
	 * @return mainPage 产品主页地址
	 */
	public String getMainPage() {
		return mainPage;
	}

	/**
	 * 设置产品主页地址
	 *
	 * @param mainPage 产品主页地址
	 */
	public void setMainPage(String mainPage) {
		this.mainPage = mainPage;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注
	 *
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}
}
