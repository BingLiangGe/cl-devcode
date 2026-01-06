/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.ngscan.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

public class NgScan extends AbstractStaticEntity {
	private Integer tenantId;

	private Integer orderId;

	private String branchCode;

	private Integer customerId;

	private String goodsNo;

	private Integer goodsId;

	private Date operateTime;

	private Integer operatorId;

	private String issueCode;

	/**
	 * 获取问题编码
	 *
	 * @return issueCode [问题编码]
	 */
	public String getIssueCode() {
		return issueCode;
	}

	/**
	 * 设置问题编码
	 *
	 * @param issueCode [问题编码]
	 */
	public void setIssueCode(String issueCode) {
		this.issueCode = issueCode;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId [租户ID]
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId [租户ID]
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取入库订单id
	 *
	 * @return orderId [入库订单id]
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置入库订单id
	 *
	 * @param orderId [入库订单id]
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 获取所属仓库
	 *
	 * @return branchCode [所属仓库]
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置所属仓库
	 *
	 * @param branchCode [所属仓库]
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取所属客户
	 *
	 * @return customerId [所属客户]
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置所属客户
	 *
	 * @param customerId [所属客户]
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取货物编号
	 *
	 * @return goodsNo [货物编号]
	 */
	public String getGoodsNo() {
		return goodsNo;
	}

	/**
	 * 设置货物编号
	 *
	 * @param goodsNo [货物编号]
	 */
	public void setGoodsNo(String goodsNo) {
		this.goodsNo = goodsNo;
	}

	/**
	 * 获取货物id
	 *
	 * @return goodsId [货物id]
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置货物id
	 *
	 * @param goodsId [货物id]
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取操作时间
	 *
	 * @return operateTime [操作时间]
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置操作时间
	 *
	 * @param operateTime 操作时间
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 获取[operatorId]
	 *
	 * @return operatorId [operatorId]
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 设置[operatorId]
	 *
	 * @param operatorId [operatorId]
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
	}
}