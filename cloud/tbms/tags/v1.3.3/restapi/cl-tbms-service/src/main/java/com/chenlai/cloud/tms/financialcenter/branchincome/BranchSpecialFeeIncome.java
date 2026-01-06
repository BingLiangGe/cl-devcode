/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.branchincome;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 网点营业收入统计功能模块的实体类，该类主要映射客户自己定义的一些运单费用类型（除开系统自带的通用费用类的其他所有费用）
 * 
 * @author arvin.yang
 */
public class BranchSpecialFeeIncome extends AbstractStaticEntity {
	private static final long serialVersionUID = -5444082907354045281L;

	private Integer tenantId;// 租户ID

	private String branchCode;// 网点编号

	private Integer feeId; // 费用类型

	private Double total; // 该费用的总和

	private String feeName;// 费用名称

	private String waybillNo;

	/**
	 * 获取运单号
	 *
	 * @return waybillNo 运单号
	 */
	public String getWaybillNo() {
		return waybillNo;
	}

	/**
	 * 设置运单号
	 *
	 * @param waybillNo 运单号
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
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
	 * 获取 网点编号
	 *
	 * @return branchCode 网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 网点编号
	 *
	 * @param branchCode 网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取/ 费用类型
	 *
	 * @return feeId / 费用类型
	 */
	public Integer getFeeId() {
		return feeId;
	}

	/**
	 * 设置/ 费用类型
	 *
	 * @param feeId / 费用类型
	 */
	public void setFeeId(Integer feeId) {
		this.feeId = feeId;
	}

	/**
	 * 获取/ 该费用的总和
	 *
	 * @return total / 该费用的总和
	 */
	public Double getTotal() {
		return total;
	}

	/**
	 * 设置/ 该费用的总和
	 *
	 * @param total / 该费用的总和
	 */
	public void setTotal(Double total) {
		this.total = total;
	}

	/**
	 * 获取费用名称
	 *
	 * @return feeName 费用名称
	 */
	public String getFeeName() {
		return feeName;
	}

	/**
	 * 设置费用名称
	 *
	 * @param feeName 费用名称
	 */
	public void setFeeName(String feeName) {
		this.feeName = feeName;
	}
}
