/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 货物库存实体
 * 
 * @author infi.wang
 */
public class Stock extends AbstractStaticEntity {

	private Integer stockId;

	private Integer tenantId;

	private String branchCode;

	private Integer customerId;

	private Integer goodsId;

	private Integer preStockinQty;

	private Integer quantity;

	private Integer stockoutQty;

	private Integer state;

	private Integer packageTypeId;

	/**
	 * 获取库存id
	 *
	 * @return stockId 库存id
	 */
	public Integer getStockId() {
		return stockId;
	}

	/**
	 * 设置库存id
	 *
	 * @param stockId 库存id
	 */
	public void setStockId(Integer stockId) {
		this.stockId = stockId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取所属仓库
	 *
	 * @return branchCode 所属仓库
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置所属仓库
	 *
	 * @param branchCode 所属仓库
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取客户id
	 *
	 * @return customerId 客户id
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置客户id
	 *
	 * @param customerId 客户id
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取货物id
	 *
	 * @return goodsId 货物id
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置货物id
	 *
	 * @param goodsId 货物id
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取收货数量
	 *
	 * @return preStockinQty 收货数量
	 */
	public Integer getPreStockinQty() {
		return preStockinQty;
	}

	/**
	 * 设置收货数量
	 *
	 * @param preStockinQty 收货数量
	 */
	public void setPreStockinQty(Integer preStockinQty) {
		this.preStockinQty = preStockinQty;
	}

	/**
	 * 获取库存数量
	 *
	 * @return quantity 库存数量
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置库存数量
	 *
	 * @param quantity 库存数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取出库数量
	 *
	 * @return stockoutQty 出库数量
	 */
	public Integer getStockoutQty() {
		return stockoutQty;
	}

	/**
	 * 设置出库数量
	 *
	 * @param stockoutQty 出库数量
	 */
	public void setStockoutQty(Integer stockoutQty) {
		this.stockoutQty = stockoutQty;
	}

	/**
	 * 
	 * 
	 * Stock状态枚举值
	 * 
	 * @author abin.ge
	 */
	public enum StockState {

		PREDISTRIBUTION(0, "预分配"), ARRIVE(1, "到货"), IN_UP(2, "上架中"), AVAILABLE(3, "可用库存"), WAIT_DOWN(4, "待下架"), WAIT_OUT(5, "待出库"), OUT_STOCK(6, "出库");

		private int value;

		private String name;

		private StockState(int value, String name) {
			this.value = value;
			this.name = name;
		}

		public int getValue() {
			return value;
		}

		public String getName() {
			return name;
		}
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
	 * 包装类型
	 *
	 * @return
	 */
	public Integer getPackageTypeId() {
		return packageTypeId;
	}

	/**
	 * 
	 * 包装类型
	 *
	 * @param packageTypeId
	 */
	public void setPackageTypeId(Integer packageTypeId) {
		this.packageTypeId = packageTypeId;
	}
}
