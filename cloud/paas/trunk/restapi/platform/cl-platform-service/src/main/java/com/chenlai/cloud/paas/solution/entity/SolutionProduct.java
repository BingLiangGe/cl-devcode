/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.solution.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * SAAS提供的解决方案与产品关系定义
 * 
 * @auther Terry.Zhong
 */
public class SolutionProduct extends AbstractStaticEntity {

	private static final long serialVersionUID = -1283177123513931792L;

	private String solutionCode;

	private String productCode;

	private Integer menuId;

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
	 * 获取业务菜单ID
	 *
	 * @return menuId 业务菜单ID
	 */
	public Integer getMenuId() {
		return menuId;
	}

	/**
	 * 设置业务菜单ID
	 * 
	 * @param menuId 业务菜单ID
	 */
	public void setMenuId(Integer menuId) {
		this.menuId = menuId;
	}

}
