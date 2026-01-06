/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.stowage.topeerorderdetail;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 转同行运单明细表
 * 
 * @author Summer.Wu
 */

public class ToPeerOrderDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = 5260761284804956980L;

	private Integer tenantId;

	private String toPeerOrderNo;

	private String wayBillNo;

	private String peerBillNo;

	private double freight;

	private String remark;

	public ToPeerOrderDetail() {
		super();
	}

	public ToPeerOrderDetail(Integer tenantId, String toPeerOrderNo, String wayBillNo, String peerBillNo, double freight, String remark) {
		super();
		this.tenantId = tenantId;
		this.toPeerOrderNo = toPeerOrderNo;
		this.wayBillNo = wayBillNo;
		this.peerBillNo = peerBillNo;
		this.freight = freight;
		this.remark = remark;
	}

	/**
	 * 获取公司ID
	 *
	 * @return tenantId 公司ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置公司ID
	 * 
	 * @param tenantId 公司ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取转同行单号
	 *
	 * @return toPeerOrderNo 转同行单号
	 */
	public String getToPeerOrderNo() {
		return toPeerOrderNo;
	}

	/**
	 * 设置转同行单号
	 * 
	 * @param toPeerOrderNo 转同行单号
	 */
	public void setToPeerOrderNo(String toPeerOrderNo) {
		this.toPeerOrderNo = toPeerOrderNo;
	}

	/**
	 * 获取运单编号
	 *
	 * @return waybillNo 运单编号
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置运单编号
	 * 
	 * @param waybillNo 运单编号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取对方单号
	 *
	 * @return peerBillNo 对方单号
	 */
	public String getPeerBillNo() {
		return peerBillNo;
	}

	/**
	 * 设置对方单号
	 * 
	 * @param peerBillNo 对方单号
	 */
	public void setPeerBillNo(String peerBillNo) {
		this.peerBillNo = peerBillNo;
	}

	/**
	 * 获取费用
	 *
	 * @return freight 费用
	 */
	public double getFreight() {
		return freight;
	}

	/**
	 * 设置费用
	 * 
	 * @param freight 费用
	 */
	public void setFreight(double freight) {
		this.freight = freight;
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

	@Override
	public String toString() {
		return "Topeerorderdetail [tenantId=" + tenantId + ", toPeerOrderNo=" + toPeerOrderNo + ", waybillNo=" + wayBillNo + ", peerBillNo="
				+ peerBillNo + ", freight=" + freight + ", remark=" + remark + "]";
	}

}
