/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.product.entity;

import java.sql.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * SAAS提供的产品定义
 * 
 * @author Tenny.Peng
 */
public class TenantProduct extends AbstractStaticEntity {

	private static final long serialVersionUID = 1474233244857038851L;

	private Integer tenantId;

	private String productCode;

	private String productName;

	private Date startDate;

	private Date endDate;

	private Integer state;

	private Integer selectedState;

	/**
	 * 获取[selectedState]
	 *
	 * @return selectedState [selectedState]
	 */
	public Integer getSelectedState() {
		return selectedState;
	}

	/**
	 * 设置[selectedState]
	 * 
	 * @param selectedState [selectedState]
	 */
	public void setSelectedState(Integer selectedState) {
		this.selectedState = selectedState;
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
	 * 获取开通服务时间
	 *
	 * @return startDate 开通服务时间
	 */
	public Date getStartDate() {
		return startDate;
	}

	/**
	 * 设置开通服务时间
	 *
	 * @param startdate 开通服务时间
	 */
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	/**
	 * 获取结束服务时间
	 *
	 * @return endDate 结束服务时间
	 */
	public Date getEndDate() {
		return endDate;
	}

	/**
	 * 设置结束服务时间
	 *
	 * @param endDate 结束服务时间
	 */
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	/**
	 * 获取状态
	 *
	 * @return state 状态
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置状态
	 *
	 * @param state 状态
	 */
	public void setState(Integer state) {
		this.state = state;
	}

}
