/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.solution.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * SAAS提供的解决方案与租户关系定义
 * 
 * @auther Terry.Zhong
 */
public class TenantSolution extends AbstractStaticEntity {
	private static final long serialVersionUID = 7917013588117212839L;

	private Integer tenantId;

	private String solutionCode;

	private Date startDate;

	private Date endDate;

	private Integer state;

	private String remark;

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
	 * 获取开始日期
	 *
	 * @return startDate 开始日期
	 */
	public Date getStartDate() {
		return startDate;
	}

	/**
	 * 设置开始日期
	 * 
	 * @param startDate 开始日期
	 */
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	/**
	 * 获取结束时间
	 *
	 * @return endDate 结束时间
	 */
	public Date getEndDate() {
		return endDate;
	}

	/**
	 * 设置结束时间
	 * 
	 * @param endDate 结束时间
	 */
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	/**
	 * 获取状态，1：有效 0：无效
	 *
	 * @return state 状态，1：有效 0：无效
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置状态，1：有效 0：无效
	 * 
	 * @param state 状态，1：有效 0：无效
	 */
	public void setState(Integer state) {
		this.state = state;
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
