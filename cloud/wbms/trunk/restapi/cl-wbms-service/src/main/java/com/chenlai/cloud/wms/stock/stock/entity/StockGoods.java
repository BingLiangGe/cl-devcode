/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 货物库存概要抽象
 * 
 * @author gavinzhou
 */
public class StockGoods extends AbstractStaticEntity {

	private String warehouseCode;

	private Integer orderId;

	private Integer goodsId;

	private String goodsCode;

	private String goodsName;

	private int quantity;

	private String branchCode;

	private String goodsTypeName;

	private int stockoutqty;

	private String imgUrl;

	private String barCode;

	private String brand;

	// 货物属性json串
	private String goodsSku;

	private String customerCode;

	private String customerName;

	private String packageTypeName;

	private int allStockQuantity;

	/**
	 * 
	 * 库位编码
	 *
	 * @return
	 */
	public String getWarehouseCode() {
		return warehouseCode;
	}

	/**
	 * 
	 * 库位编码
	 *
	 * @param warehouseCode
	 */
	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode;
	}

	/**
	 * 
	 * 订单id
	 *
	 * @return
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 
	 * 订单id
	 *
	 * @param orderId
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 
	 * 货物id
	 *
	 * @return
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 
	 * 货物id
	 *
	 * @param goodsId
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 
	 * 货物编码
	 *
	 * @return
	 */
	public String getGoodsCode() {
		return goodsCode;
	}

	/**
	 * 
	 * 货物编码
	 *
	 * @param goodsCode
	 */
	public void setGoodsCode(String goodsCode) {
		this.goodsCode = goodsCode;
	}

	/**
	 * 
	 * 货物名称
	 *
	 * @return
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * 
	 * 货物名称
	 *
	 * @param goodsName
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * 
	 * 库存数量
	 *
	 * @return
	 */
	public int getQuantity() {
		return quantity;
	}

	/**
	 * 
	 * 库存数量
	 *
	 * @param quantity
	 */
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	/**
	 * 
	 * 所属仓库
	 *
	 * @return
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 
	 * 所属仓库
	 *
	 * @param branchCode
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 
	 * 货物类别名称
	 *
	 * @return
	 */
	public String getGoodsTypeName() {
		return goodsTypeName;
	}

	/**
	 * 
	 * 货物类别名称
	 *
	 * @param goodsTypeName
	 */
	public void setGoodsTypeName(String goodsTypeName) {
		this.goodsTypeName = goodsTypeName;
	}

	/**
	 * 
	 * 出库数量
	 *
	 * @return
	 */
	public int getStockoutqty() {
		return stockoutqty;
	}

	/**
	 * 
	 * 出库数量
	 *
	 * @param stockoutqty
	 */
	public void setStockoutqty(int stockoutqty) {
		this.stockoutqty = stockoutqty;
	}

	/**
	 * 
	 * 货物图片
	 *
	 * @return
	 */
	public String getImgUrl() {
		return imgUrl;
	}

	/**
	 * 
	 * 货物图片
	 *
	 * @param imgUrl
	 */
	public void setImgUrl(String imgUrl) {
		this.imgUrl = imgUrl;
	}

	/**
	 * 
	 * 客户货号
	 *
	 * @return
	 */
	public String getBarCode() {
		return barCode;
	}

	/**
	 * 
	 * 客户货号
	 *
	 * @param barCode
	 */
	public void setBarCode(String barCode) {
		this.barCode = barCode;
	}

	/**
	 * 
	 * 品牌
	 *
	 * @return
	 */
	public String getBrand() {
		return brand;
	}

	/**
	 * 
	 * 品牌
	 *
	 * @param brand
	 */
	public void setBrand(String brand) {
		this.brand = brand;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((barCode == null) ? 0 : barCode.hashCode());
		result = prime * result + ((branchCode == null) ? 0 : branchCode.hashCode());
		result = prime * result + ((brand == null) ? 0 : brand.hashCode());
		result = prime * result + ((goodsCode == null) ? 0 : goodsCode.hashCode());
		result = prime * result + ((goodsId == null) ? 0 : goodsId.hashCode());
		result = prime * result + ((goodsName == null) ? 0 : goodsName.hashCode());
		result = prime * result + ((goodsTypeName == null) ? 0 : goodsTypeName.hashCode());
		result = prime * result + ((imgUrl == null) ? 0 : imgUrl.hashCode());
		result = prime * result + ((orderId == null) ? 0 : orderId.hashCode());
		result = prime * result + quantity;
		result = prime * result + stockoutqty;
		result = prime * result + ((warehouseCode == null) ? 0 : warehouseCode.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StockGoods other = (StockGoods) obj;
		if (barCode == null) {
			if (other.barCode != null)
				return false;
		} else if (!barCode.equals(other.barCode))
			return false;
		if (brand == null) {
			if (other.brand != null)
				return false;
		} else if (!brand.equals(other.brand))
			return false;
		return true;
	}

	public String getGoodsSku() {
		return goodsSku;
	}

	public void setGoodsSku(String goodsSku) {
		this.goodsSku = goodsSku;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPackageTypeName() {
		return packageTypeName;
	}

	public void setPackageTypeName(String packageTypeName) {
		this.packageTypeName = packageTypeName;
	}

	/**
	 * 
	 * 所有状态的库存数量
	 *
	 * @return
	 */
	public int getAllStockQuantity() {
		return allStockQuantity;
	}

	/**
	 * 
	 * 所有状态的库存数量
	 *
	 * @param allStockQuantity
	 */
	public void setAllStockQuantity(int allStockQuantity) {
		this.allStockQuantity = allStockQuantity;
	}

}
