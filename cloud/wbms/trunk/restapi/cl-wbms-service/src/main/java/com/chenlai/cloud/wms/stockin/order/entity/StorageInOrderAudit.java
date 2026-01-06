/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 入库订单审核实体类
 *
 * @author abin.ge
 */
public class StorageInOrderAudit extends AbstractStaticEntity {

	private String orderCode;

	private String branchCode;

	private Integer customerId;

	private Integer totalQuantity;

	private Integer totalVolume;

	private Integer state;

	private String pickupAddress;

	private Date orderDate;

	private String contactor;

	private Integer contactTel;

	private String remark;

	/**
	 * 
	 * 订单编码
	 *
	 * @return
	 */
	public String getOrderCode() {
		return orderCode;
	}

	/**
	 * 
	 * 订单编码
	 *
	 * @param orderCode
	 */
	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	/**
	 * 
	 * 所属网点
	 *
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 
	 * 所属网点
	 *
	 * @param branchCode
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 
	 * 客户ID
	 *
	 * @return
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 
	 * 客户ID
	 *
	 * @param customerId
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 
	 * 总件数
	 *
	 * @return
	 */
	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 总件数
	 *
	 * @param totalQuantity
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 
	 * 总体积
	 *
	 * @return
	 */
	public Integer getTotalVolume() {
		return totalVolume;
	}

	/**
	 * 
	 * 总体积
	 *
	 * @param totalVolume
	 */
	public void setTotalVolume(Integer totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 
	 * 状态
	 *
	 * @return
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 
	 * 状态
	 *
	 * @param state
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 
	 * 取货地址
	 *
	 * @return
	 */
	public String getPickupAddress() {
		return pickupAddress;
	}

	/**
	 * 
	 * 取货地址
	 *
	 * @param pickupAddress
	 */
	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	/**
	 * 
	 * 订单日期
	 *
	 * @return
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * 
	 * 订单日期
	 *
	 * @param orderDate
	 */
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	/**
	 * 
	 * 联系人
	 *
	 * @return
	 */
	public String getContactor() {
		return contactor;
	}

	/**
	 * 
	 * 联系人
	 *
	 * @param contactor
	 */
	public void setContactor(String contactor) {
		this.contactor = contactor;
	}

	/**
	 * 
	 * 联系电话
	 *
	 * @return
	 */
	public Integer getContactTel() {
		return contactTel;
	}

	/**
	 * 
	 * 联系电话
	 *
	 * @param contactTel
	 */
	public void setContactTel(Integer contactTel) {
		this.contactTel = contactTel;
	}

	/**
	 * 
	 * 备注
	 *
	 * @return
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 
	 * 备注
	 *
	 * @param remark
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

}
