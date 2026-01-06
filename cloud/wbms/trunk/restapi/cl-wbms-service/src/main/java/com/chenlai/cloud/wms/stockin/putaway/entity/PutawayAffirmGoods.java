/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.putaway.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 上架确认货物明细实体
 * 
 * @author infi.wang
 */
public class PutawayAffirmGoods extends AbstractStaticEntity {

	private Integer orderId;

	private String orderCode;

	private Integer goodsId;

	private String goodsCode;

	private Date stockinTime;

	private String goodsNo;

	private String warehouseCode;

	private String properties;

	private String packageTypeName;

	private String brand;

	private String supplierName;

	private Integer operatorId;

	private Integer customerId;

	private Integer totalQuantity;

	private String goodsName;

	/**
	 * 获取货物名称
	 *
	 * @return goodsName 货物名称
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * 设置货物名称
	 *
	 * @param goodsName 货物名称
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * 获取总数量
	 *
	 * @return totalQuantity 总数量
	 */
	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 设置总数量
	 *
	 * @param totalQuantity 总数量
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 获取客户ID
	 *
	 * @return customerId 客户ID
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置客户ID
	 *
	 * @param packageTypeName 客户ID
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取包装
	 *
	 * @return packageTypeName 包装
	 */
	public String getPackageTypeName() {
		return packageTypeName;
	}

	/**
	 * 设置包装
	 *
	 * @param packageTypeName 包装
	 */
	public void setPackageTypeName(String packageTypeName) {
		this.packageTypeName = packageTypeName;
	}

	/**
	 * 获取品牌
	 *
	 * @return brand 品牌
	 */
	public String getBrand() {
		return brand;
	}

	/**
	 * 设置品牌
	 *
	 * @param brand 品牌
	 */
	public void setBrand(String brand) {
		this.brand = brand;
	}

	/**
	 * 获取供应商
	 *
	 * @return supplierName 供应商
	 */
	public String getSupplierName() {
		return supplierName;
	}

	/**
	 * 设置供应商
	 *
	 * @param supplierName 供应商
	 */
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	/**
	 * 获取操作人
	 *
	 * @return operatorId 操作人
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 设置操作人
	 *
	 * @param operatorId 操作人
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
	}

	/**
	 * 获取属性
	 *
	 * @return properties 属性
	 */
	public String getProperties() {
		return properties;
	}

	/**
	 * 设置属性
	 *
	 * @param properties 属性
	 */
	public void setProperties(String properties) {
		this.properties = properties;
	}

	/**
	 * 获取库位号
	 *
	 * @return warehouseCode 库位号
	 */
	public String getWarehouseCode() {
		return warehouseCode;
	}

	/**
	 * 设置库位号
	 *
	 * @param warehouseCode 库位号
	 */
	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode;
	}

	/**
	 * 获取条码
	 *
	 * @return goodsNo 条码
	 */
	public String getGoodsNo() {
		return goodsNo;
	}

	/**
	 * 设置条码
	 *
	 * @param goodsNo 条码
	 */
	public void setGoodsNo(String goodsNo) {
		this.goodsNo = goodsNo;
	}

	/**
	 * 获取订单ID
	 *
	 * @return orderId 订单ID
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置订单ID
	 *
	 * @param orderId 订单ID
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 获取订单编号
	 *
	 * @return orderCode 订单编号
	 */
	public String getOrderCode() {
		return orderCode;
	}

	/**
	 * 设置订单编号
	 *
	 * @param orderCode 订单编号
	 */
	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	/**
	 * 获取货物ID
	 *
	 * @return goodsId 货物ID
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置货物ID
	 *
	 * @param goodsId 货物ID
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取货物编号
	 *
	 * @return goodsCode 货物编号
	 */
	public String getGoodsCode() {
		return goodsCode;
	}

	/**
	 * 设置货物编号
	 *
	 * @param goodsCode 货物编号
	 */
	public void setGoodsCode(String goodsCode) {
		this.goodsCode = goodsCode;
	}

	/**
	 * 获取上架时间
	 *
	 * @return stockinTime 上架时间
	 */
	public Date getStockinTime() {
		return stockinTime;
	}

	/**
	 * 设置上架时间
	 *
	 * @param stockinTime 上架时间
	 */
	public void setStockinTime(Date stockinTime) {
		this.stockinTime = stockinTime;
	}
}
