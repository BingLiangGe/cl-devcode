/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stock;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 库存实体类
 * 
 * @author jerry.chen
 */
public class StockDynamic extends DynamicEntity {

	private static final long serialVersionUID = -8269254505334298476L;

	/**
	 * 获取库存ID：流水号ID 自增长
	 *
	 * @return getValue("stockId 库存ID：流水号ID 自增长
	 */
	public Integer getStockId() {
		return getValue("stockId");
	}

	/**
	 * 设置库存ID：流水号ID 自增长
	 * 
	 * @param stockId 库存ID：流水号ID 自增长
	 */
	public void setStockId(Integer stockId) {
		this.setValue("stockId", stockId);
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return getValue("tenantId");
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取所在网点编号
	 *
	 * @return getValue("branchCode 所在网点编号
	 */
	public String getBranchCode() {
		return getValue("branchCode");
	}

	/**
	 * 设置所在网点编号
	 * 
	 * @param branchCode 所在网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.setValue("branchCode", branchCode);
	}

	/**
	 * 获取运单编号
	 *
	 * @return getValue("wayBillNo 运单编号
	 */
	public String getWayBillNo() {
		return getValue("wayBillNo");
	}

	/**
	 * 设置运单编号
	 * 
	 * @param wayBillNo 运单编号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.setValue("wayBillNo", wayBillNo);
	}

	/**
	 * 获取运单明细ID
	 *
	 * @return getValue("billDetailId 运单明细ID
	 */
	public Integer getBillDetailId() {
		return getValue("billDetailId");
	}

	/**
	 * 设置运单明细ID
	 * 
	 * @param billDetailId 运单明细ID
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.setValue("billDetailId", billDetailId);
	}

	/**
	 * 获取预配载数量
	 *
	 * @return getValue("preStowageCount 预配载数量
	 */
	public Integer getPreStowageCount() {
		return getValue("preStowageCount");
	}

	/**
	 * 设置预配载数量
	 * 
	 * @param preStowageCount 预配载数量
	 */
	public void setPreStowageCount(Integer preStowageCount) {
		this.setValue("preStowageCount", preStowageCount);
	}

	/**
	 * 获取配载数量
	 *
	 * @return getValue("stowageCount 配载数量
	 */
	public Integer getStowageCount() {
		return getValue("stowageCount");
	}

	/**
	 * 设置配载数量
	 * 
	 * @param stowageCount 配载数量
	 */
	public void setStowageCount(Integer stowageCount) {
		this.setValue("stowageCount", stowageCount);
	}

	/**
	 * 获取当前库存
	 *
	 * @return getValue("currStock 当前库存
	 */
	public Integer getCurrStock() {
		return getValue("currStock");
	}

	/**
	 * 设置当前库存
	 * 
	 * @param currStock 当前库存
	 */
	public void setCurrStock(Integer currStock) {
		this.setValue("currStock", currStock);
	}

	/**
	 * 获取已派送数量
	 *
	 * @return getValue("dispatchedCount 已派送数量
	 */
	public Integer getDispatchedCount() {
		return getValue("dispatchedCount");
	}

	/**
	 * 设置已派送数量
	 * 
	 * @param dispatchedCount 已派送数量
	 */
	public void setDispatchedCount(Integer dispatchedCount) {
		this.setValue("dispatchedCount", dispatchedCount);
	}

	/**
	 * 获取退回数量
	 *
	 * @return getValue("backCount 退回数量
	 */
	public Integer getBackCount() {
		return getValue("backCount");
	}

	/**
	 * 设置退回数量
	 * 
	 * @param backCount 退回数量
	 */
	public void setBackCount(Integer backCount) {
		this.setValue("backCount", backCount);
	}

	/**
	 * 获取异常数量
	 *
	 * @return getValue("abnormalCount 异常数量
	 */
	public Integer getAbnormalCount() {
		return getValue("abnormalCount");
	}

	/**
	 * 设置异常数量
	 * 
	 * @param abnormalCount 异常数量
	 */
	public void setAbnormalCount(Integer abnormalCount) {
		this.setValue("abnormalCount", abnormalCount);
	}

	/**
	 * 获取货物状态
	 *
	 * @return getValue("goodsState 货物状态
	 */
	public Integer getGoodsState() {
		return getValue("goodsState");
	}

	/**
	 * 设置货物状态
	 * 
	 * @param goodsState 货物状态
	 */
	public void setGoodsState(Integer goodsState) {
		this.setValue("goodsState", goodsState);
	}

	/**
	 * 获取版本
	 *
	 * @return version 版本
	 */
	public Integer getVersion() {
		return getValue("version");
	}

	/**
	 * 设置版本
	 *
	 * @param version 版本
	 */
	public void setVersion(Integer version) {
		this.setValue("version", version);
	}
}
