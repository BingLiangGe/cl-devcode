/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stock;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 库存异动实体类
 * 
 * @author jerry.chen
 */
public class StockChange extends AbstractStaticEntity {

	private static final long serialVersionUID = -5639057663029409544L;

	private Integer changeId;

	private Integer tenantId;

	private String branchCode;

	private String waybillNo;

	private Integer billDetailId;

	private String orderNo;

	private Integer changeType;

	private Integer quantity;

	private Date updateTime;

	/**
	 * 获取异动ID#自增长
	 *
	 * @return changeId 异动ID#自增长
	 */
	public Integer getChangeId() {
		return changeId;
	}

	/**
	 * 设置异动ID#自增长
	 *
	 * @param changeId 异动ID#自增长
	 */
	public void setChangeId(Integer changeId) {
		this.changeId = changeId;
	}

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
	 * 获取所在网点编号
	 *
	 * @return branchCode 所在网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置所在网点编号
	 *
	 * @param branchCode 所在网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取运单编号
	 *
	 * @return waybillNo 运单编号
	 */
	public String getWaybillNo() {
		return waybillNo;
	}

	/**
	 * 设置运单编号
	 *
	 * @param waybillNo 运单编号
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
	}

	/**
	 * 获取运单明细ID
	 *
	 * @return billDetailId 运单明细ID
	 */
	public Integer getBillDetailId() {
		return billDetailId;
	}

	/**
	 * 设置运单明细ID
	 *
	 * @param billDetailId 运单明细ID
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.billDetailId = billDetailId;
	}

	/**
	 * 获取业务单据编号
	 *
	 * @return orderNo 业务单据编号
	 */
	public String getOrderNo() {
		return orderNo;
	}

	/**
	 * 设置业务单据编号
	 *
	 * @param orderNo 业务单据编号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取changeType#异动类型#可选值——11：收货库存增加；12：收货变更库存减少；21：配载变更库存增加；22：配载库存减少；31：到货库存增加；32：到货变更库存减少；41：送货变更库存增加；42：送货库存减少
	 *
	 * @return changeType
	 */
	public Integer getChangeType() {
		return changeType;
	}

	/**
	 * 设置changeType#异动类型#可选值——11：收货库存增加；12：收货变更库存减少；21：配载变更库存增加；22：配载库存减少；31：到货库存增加；32：到货变更库存减少；41：送货变更库存增加；42：送货库存减少
	 *
	 * @param changeType
	 */
	public void setChangeType(Integer changeType) {
		this.changeType = changeType;
	}

	/**
	 * 获取异动数量
	 *
	 * @return quantity 异动数量
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置异动数量
	 *
	 * @param quantity 异动数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取更新时间
	 *
	 * @return updateTime 更新时间
	 */
	public Date getUpdateTime() {
		return updateTime;
	}

	/**
	 * 设置更新时间
	 *
	 * @param updateTime 更新时间
	 */
	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}
}
