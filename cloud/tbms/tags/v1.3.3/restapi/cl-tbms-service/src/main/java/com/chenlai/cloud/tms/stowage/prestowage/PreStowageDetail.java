/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 预配载明细静态实体类
 * 
 * @author Summer.Wu
 */
public class PreStowageDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = -1323727880763893629L;

	private Integer tenantId;

	private String preStowageNo;

	private String wayBillNo;

	private Integer subTotalQuantity;

	private Double subTotalVolume;

	private Double subTotalWeight;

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
	 * 获取配载单号
	 *
	 * @return preStowageNo 配载单号
	 */
	public String getPreStowageNo() {
		return preStowageNo;
	}

	/**
	 * 设置配载单号
	 *
	 * @param preStowageNo 配载单号
	 */
	public void setPreStowageNo(String preStowageNo) {
		this.preStowageNo = preStowageNo;
	}

	/**
	 * 获取运单编号
	 *
	 * @return wayBillNo 运单编号
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置运单编号
	 * 
	 * @param wayBillNo 运单编号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取
	 *
	 * @return subTotalQuantity 拆件数
	 */
	public Integer getSubTotalQuantity() {
		return subTotalQuantity;
	}

	/**
	 * 设置拆件数
	 * 
	 * @param subTotalQuantity 拆件数
	 */
	public void setSubTotalQuantity(Integer subTotalQuantity) {
		this.subTotalQuantity = subTotalQuantity;
	}

	/**
	 * 获取拆件体积
	 *
	 * @return subTotalVolume 拆件体积
	 */
	public Double getSubTotalVolume() {
		return subTotalVolume;
	}

	/**
	 * 设置拆件体积
	 * 
	 * @param subTotalVolume 拆件体积
	 */
	public void setSubTotalVolume(Double subTotalVolume) {
		this.subTotalVolume = subTotalVolume;
	}

	/**
	 * 获取拆件重量
	 *
	 * @return subTotalWeight 拆件重量
	 */
	public Double getSubTotalWeight() {
		return subTotalWeight;
	}

	/**
	 * 设置拆件重量
	 * 
	 * @param subTotalWeight 拆件重量
	 */
	public void setSubTotalWeight(Double subTotalWeight) {
		this.subTotalWeight = subTotalWeight;
	}

}
