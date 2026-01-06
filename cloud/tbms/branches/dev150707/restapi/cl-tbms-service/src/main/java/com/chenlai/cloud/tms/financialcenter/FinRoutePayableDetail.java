/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 干线费应付确认明细实体类定义
 * 
 * @author arvin.yang
 */
public class FinRoutePayableDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = -1418125677478046186L;

	private Integer detailId;

	private Integer confirmId;

	private Integer tenantId;

	private String stowageNo;

	private Double needPayAmount;

	private Date createTime;

	/**
	 * 获取确认明细ID
	 *
	 * @return detailId 确认明细ID
	 */
	public Integer getDetailId() {
		return detailId;
	}

	/**
	 * 设置确认明细ID
	 *
	 * @param detailId 确认明细ID
	 */
	public void setDetailId(Integer detailId) {
		this.detailId = detailId;
	}

	/**
	 * 获取 确认ID
	 *
	 * @return confirmId 确认ID
	 */
	public Integer getConfirmId() {
		return confirmId;
	}

	/**
	 * 设置 确认ID
	 *
	 * @param confirmId 确认ID
	 */
	public void setConfirmId(Integer confirmId) {
		this.confirmId = confirmId;
	}

	/**
	 * 获取 租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取配载单号
	 *
	 * @return stowageNo 配载单号
	 */
	public String getStowageNo() {
		return stowageNo;
	}

	/**
	 * 设置配载单号
	 *
	 * @param stowageNo 配载单号
	 */
	public void setStowageNo(String stowageNo) {
		this.stowageNo = stowageNo;
	}

	/**
	 * 获取 需支付金额
	 *
	 * @return needPayAmount 需支付金额
	 */
	public Double getNeedPayAmount() {
		return needPayAmount;
	}

	/**
	 * 设置 需支付金额
	 *
	 * @param needPayAmount 需支付金额
	 */
	public void setNeedPayAmount(Double needPayAmount) {
		this.needPayAmount = needPayAmount;
	}

	/**
	 * 获取费用产生时间
	 *
	 * @return createTime 费用产生时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置费用产生时间
	 *
	 * @param createTime 费用产生时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}
}
