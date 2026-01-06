/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockup.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 上架清单表
 *
 * @author abin.ge
 */
public class Stockup extends AbstractStaticEntity {

	private Integer stockupId;

	private Integer tenantId;

	private String branchCode;

	private String stockupCode;

	private Date stockupDate;

	private Integer operatorId;

	private Date operateTime;

	private String customerCode;

	private String customerName;

	private Integer totalQuantity;

	/**
	 * 获取总数量
	 *
	 * @return totalQuantity [totalQuantity]
	 */
	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 设置总数量
	 *
	 * @param totalQuantity [totalQuantity]
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 获取上架清单id
	 *
	 * @return stockupId /#上架清单id
	 */
	public Integer getStockupId() {
		return stockupId;
	}

	/**
	 * 设置上架清单id
	 *
	 * @param stockupId /#上架清单id
	 */
	public void setStockupId(Integer stockupId) {
		this.stockupId = stockupId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId #租户id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId #租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取所属仓库
	 *
	 * @return branchCode #所属仓库
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置所属仓库
	 *
	 * @param branchCode #所属仓库
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取上架清单编号
	 *
	 * @return stockupCode #上架清单编号
	 */
	public String getStockupCode() {
		return stockupCode;
	}

	/**
	 * 设置上架清单编号
	 *
	 * @param stockupCode #上架清单编号
	 */
	public void setStockupCode(String stockupCode) {
		this.stockupCode = stockupCode;
	}

	/**
	 * 获取下单日期
	 *
	 * @return stockupDate #下单日期
	 */
	public Date getStockupDate() {
		return stockupDate;
	}

	/**
	 * 设置下单日期
	 *
	 * @param stockupDate #下单日期
	 */
	public void setStockupDate(Date stockupDate) {
		this.stockupDate = stockupDate;
	}

	/**
	 * 获取操作员编号
	 *
	 * @return operatorId #操作员编号
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 设置操作员编号
	 *
	 * @param operatorId #操作员编号
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
	}

	/**
	 * 获取操作时间
	 *
	 * @return operateTime #操作时间
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置操作时间
	 *
	 * @param operateTime #操作时间
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 获取客户编码
	 *
	 * @return customerCode [customerCode]
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * 设置客户编码
	 *
	 * @param customerCode [customerCode]
	 */
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	/**
	 * 获取客户名称
	 *
	 * @return customerName [customerName]
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * 设置客户名称
	 *
	 * @param customerName [customerName]
	 */
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

}
