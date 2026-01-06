/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.solution.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * SAAS提供的解决方案定义
 * 
 * @auther Terry.Zhong
 */
public class Solution extends AbstractStaticEntity {
	private static final long serialVersionUID = 7917013588117212839L;

	private String solutionCode;

	private String solutionName;

	private String products;

	private String logo;

	private String remark;

	/**
	 * 获取方案编码#推荐大写英文字母
	 *
	 * @return solutionCode 方案编码#推荐大写英文字母
	 */
	public String getSolutionCode() {
		return solutionCode;
	}

	/**
	 * 设置方案编码#推荐大写英文字母
	 * 
	 * @param solutionCode 方案编码#推荐大写英文字母
	 */
	public void setSolutionCode(String solutionCode) {
		this.solutionCode = solutionCode;
	}

	/**
	 * 获取方案名称
	 *
	 * @return solutionName 方案名称
	 */
	public String getSolutionName() {
		return solutionName;
	}

	/**
	 * 设置方案名称
	 * 
	 * @param solutionName 方案名称
	 */
	public void setSolutionName(String solutionName) {
		this.solutionName = solutionName;
	}

	/**
	 * 获取包含的产品列表#产品列表之间用逗号（,）分隔
	 *
	 * @return products 包含的产品列表#产品列表之间用逗号（,）分隔
	 */
	public String getProducts() {
		return products;
	}

	/**
	 * 设置包含的产品列表#产品列表之间用逗号（,）分隔
	 * 
	 * @param products 包含的产品列表#产品列表之间用逗号（,）分隔
	 */
	public void setProducts(String products) {
		this.products = products;
	}

	/**
	 * 获取图标
	 *
	 * @return logo 图标
	 */
	public String getLogo() {
		return logo;
	}

	/**
	 * 设置图标
	 * 
	 * @param logo 图标
	 */
	public void setLogo(String logo) {
		this.logo = logo;
	}

	/**
	 * 获取说明
	 *
	 * @return remark 说明
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置说明
	 * 
	 * @param remark 说明
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}
}
