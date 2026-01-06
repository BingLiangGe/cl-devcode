/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.branchincome;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 网点营业收入统计功能模块的实体类，该类主要映射网点的通用运单费用，比如：运费、保费、中转费等
 * 
 * @author arvin.yang
 */
public class BranchCommonFeeIncome extends AbstractStaticEntity {

	private static final long serialVersionUID = -812089614616386789L;

	private Integer tenantId;// 租户ID

	private String branchCode;// 网点编号

	private Double freight;// 运费

	private Double insurance;// 保费

	private Double transferFee;// 中转费

	private Double deliveryFee;// 派件费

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
	 * 获取 运费
	 *
	 * @return freight 运费
	 */
	public Double getFreight() {
		return freight;
	}

	/**
	 * 设置 运费
	 *
	 * @param freight 运费
	 */
	public void setFreight(Double freight) {
		this.freight = freight;
	}

	/**
	 * 获取 保费
	 *
	 * @return insurance 保费
	 */
	public Double getInsurance() {
		return insurance;
	}

	/**
	 * 设置 保费
	 *
	 * @param insurance 保费
	 */
	public void setInsurance(Double insurance) {
		this.insurance = insurance;
	}

	/**
	 * 获取 中转费
	 *
	 * @return transferFee 中转费
	 */
	public Double getTransferFee() {
		return transferFee;
	}

	/**
	 * 设置 中转费
	 *
	 * @param transferFee 中转费
	 */
	public void setTransferFee(Double transferFee) {
		this.transferFee = transferFee;
	}

	/**
	 * 获取 派件费
	 *
	 * @return deliveryFee 派件费
	 */
	public Double getDeliveryFee() {
		return deliveryFee;
	}

	/**
	 * 设置 派件费
	 *
	 * @param deliveryFee 派件费
	 */
	public void setDeliveryFee(Double deliveryFee) {
		this.deliveryFee = deliveryFee;
	}

}
