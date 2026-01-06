/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import java.util.Date;
import java.util.Set;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 预配载静态实体交互类
 * 
 * @author Summer.Wu
 */
public class PreStowage extends AbstractStaticEntity {

	private static final long serialVersionUID = -1890775427640225836L;

	private Integer tenantId;

	private String preStowageNo;

	private Integer totalQuantity;

	private Double totalVolume;

	private Double totalWeight;

	private String remark;

	private Integer creator;

	private Date createTime;

	private String branchCode;

	// 预配载确认查询结果显示字段
	private String status;// 未确认或已经确认

	private String wayBillNo;

	private Integer billCount;

	private Set<String> branchCodes;

	private Integer currStock;

	private Integer stockFlag;

	private String viaOrDestinationBranch;

	/**
	 * 获取途经/目的网点
	 *
	 * @return viaOrDestinationBranch 途经/目的网点
	 */
	public String getViaOrDestinationBranch() {
		return viaOrDestinationBranch;
	}

	/**
	 * 设置途经/目的网点
	 * 
	 * @param viaOrDestinationBranch 途经/目的网点
	 */
	public void setViaOrDestinationBranch(String viaOrDestinationBranch) {
		this.viaOrDestinationBranch = viaOrDestinationBranch;
	}

	/**
	 * 获取库存的标记
	 *
	 * @return stockFlag 库存的标记
	 */
	public Integer getStockFlag() {
		return stockFlag;
	}

	/**
	 * 设置库存的标记
	 * 
	 * @param stockFlag 库存的标记
	 */
	public void setStockFlag(Integer stockFlag) {
		this.stockFlag = stockFlag;
	}

	/**
	 * 获取网点编号列表
	 *
	 * @return branchCodes 网点编号列表
	 */
	public Set<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置网点编号列表
	 * 
	 * @param branchCodes 网点编号列表
	 */
	public void setBranchCodes(Set<String> branchCodes) {
		this.branchCodes = branchCodes;
	}

	/**
	 * 获取运单数量
	 *
	 * @return billCount 运单数量
	 */
	public Integer getBillCount() {
		return billCount;
	}

	/**
	 * 设置运单数量
	 * 
	 * @param billCount 运单数量
	 */
	public void setBillCount(Integer billCount) {
		this.billCount = billCount;
	}

	/**
	 * 获取状态
	 *
	 * @return status 状态
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * 设置状态
	 * 
	 * @param status 状态
	 */
	public void setStatus(String status) {
		this.status = status;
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
	 * 获取[租户ID]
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
	 * 获取总件数
	 *
	 * @return totalQuantity 总件数
	 */
	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 设置总件数
	 * 
	 * @param totalQuantity 总件数
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 获取总体积
	 *
	 * @return totalVolume 总体积
	 */
	public Double getTotalVolume() {
		return totalVolume;
	}

	/**
	 * 设置总体积
	 * 
	 * @param totalVolume 总体积
	 */
	public void setTotalVolume(Double totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 获取总重量
	 *
	 * @return totalWeight 总重量
	 */
	public Double getTotalWeight() {
		return totalWeight;
	}

	/**
	 * 设置总重量
	 * 
	 * @param totalWeight 总重量
	 */
	public void setTotalWeight(Double totalWeight) {
		this.totalWeight = totalWeight;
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

	/**
	 * 获取创建人
	 *
	 * @return creator 创建人
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置创建人
	 * 
	 * @param creator 创建人
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取创建时间
	 *
	 * @return createTime 创建时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置创建时间
	 * 
	 * @param createTime 创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取网点编号
	 *
	 * @return branchCode 网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点编号
	 * 
	 * @param branchCode 网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取当前库存
	 *
	 * @return currStock 当前库存
	 */
	public Integer getCurrStock() {
		return currStock;
	}

	/**
	 * 设置当前库存
	 * 
	 * @param currStock [currStock]
	 */
	public void setCurrStock(Integer currStock) {
		this.currStock = currStock;
	}
}
