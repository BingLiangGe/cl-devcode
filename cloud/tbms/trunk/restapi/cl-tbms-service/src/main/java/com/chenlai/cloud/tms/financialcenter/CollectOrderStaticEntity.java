/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 中心收款单静态实体对象
 * 
 * @author infi.wang
 */
public class CollectOrderStaticEntity extends AbstractStaticEntity {
	private static final long serialVersionUID = -8944298169434098504L;

	private Integer collectOrderId;

	private Integer tenantId;

	private String collectOrderNo;

	private String center;

	private String branchCode;

	private Integer collectType;

	private String customerName;

	private String billNo;

	private double collectAmount;

	private Integer payMethod;

	private Integer collector;

	private Date collectTime;

	private String remark;

	private Integer rowIndex;

	/**
	 * 获取行序号
	 *
	 * @return rowIndex 行序号
	 */
	public Integer getRowIndex() {
		return rowIndex;
	}

	/**
	 * 设置行序号
	 *
	 * @param rowIndex 行序号
	 */
	public void setRowIndex(Integer rowIndex) {
		this.rowIndex = rowIndex;
	}

	/**
	 * 获取收款ID自增长
	 *
	 * @return collectOrderId 收款ID自增长
	 */
	public Integer getCollectOrderId() {
		return collectOrderId;
	}

	/**
	 * 设置收款ID自增长
	 *
	 * @param collectOrderId 收款ID自增长
	 */
	public void setCollectOrderId(Integer collectOrderId) {
		this.collectOrderId = collectOrderId;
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
	 * 获取中心收款单号
	 *
	 * @return collectOrderNo 中心收款单号
	 */
	public String getCollectOrderNo() {
		return collectOrderNo;
	}

	/**
	 * 设置中心收款单号
	 *
	 * @param collectOrderNo 中心收款单号
	 */
	public void setCollectOrderNo(String collectOrderNo) {
		this.collectOrderNo = collectOrderNo;
	}

	/**
	 * 获取财务中心
	 *
	 * @return center 财务中心
	 */
	public String getCenter() {
		return center;
	}

	/**
	 * 设置财务中心
	 *
	 * @param center 财务中心
	 */
	public void setCenter(String center) {
		this.center = center;
	}

	/**
	 * 获取网点即一级网点
	 *
	 * @return branchCode 网点即一级网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点即一级网点
	 *
	 * @param branchCode 网点即一级网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取收入种类可选值：
	 *
	 * @return collectType 收入种类可选值：
	 */
	public Integer getCollectType() {
		return collectType;
	}

	/**
	 * 设置收入种类可选值：
	 *
	 * @param collectType 收入种类可选值：
	 */
	public void setCollectType(Integer collectType) {
		this.collectType = collectType;
	}

	/**
	 * 获取客户名称
	 *
	 * @return customerName 客户名称
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * 设置客户名称
	 *
	 * @param customerName 客户名称
	 */
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	/**
	 * 获取单号包括凭证编号
	 *
	 * @return billNo 单号包括凭证编号
	 */
	public String getBillNo() {
		return billNo;
	}

	/**
	 * 设置单号包括凭证编号
	 *
	 * @param billNo 单号包括凭证编号
	 */
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	/**
	 * 获取收款金额
	 *
	 * @return collectAmount 收款金额
	 */
	public double getCollectAmount() {
		return collectAmount;
	}

	/**
	 * 设置收款金额
	 *
	 * @param collectAmount 收款金额
	 */
	public void setCollectAmount(double collectAmount) {
		this.collectAmount = collectAmount;
	}

	/**
	 * 获取收款方式基础资料
	 *
	 * @return payMethod 收款方式基础资料
	 */
	public Integer getPayMethod() {
		return payMethod;
	}

	/**
	 * 设置收款方式基础资料
	 *
	 * @param payMethod 收款方式基础资料
	 */
	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
	}

	/**
	 * 获取收款人
	 *
	 * @return collector 收款人
	 */
	public Integer getCollector() {
		return collector;
	}

	/**
	 * 设置收款人
	 *
	 * @param collector 收款人
	 */
	public void setCollector(Integer collector) {
		this.collector = collector;
	}

	/**
	 * 获取收款时间
	 *
	 * @return collectTime 收款时间
	 */
	public Date getCollectTime() {
		return collectTime;
	}

	/**
	 * 设置收款时间
	 *
	 * @param collectTime 收款时间
	 */
	public void setCollectTime(Date collectTime) {
		this.collectTime = collectTime;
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
}
