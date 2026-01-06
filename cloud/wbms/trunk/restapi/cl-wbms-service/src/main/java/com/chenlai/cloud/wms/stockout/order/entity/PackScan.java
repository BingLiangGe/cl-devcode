/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 装箱单打印实体类（视图）
 * 
 * @author lance.lin
 */
public class PackScan extends AbstractStaticEntity {

	private Integer tenantId;

	private Integer orderId;

	private String branchCode;

	private String cartonNo;

	private Integer goodsId;

	private String goodsNo;

	private Integer quantity;

	private Date operateTime;

	private Integer operatorId;

	private String deviceNo;

	private String operatorName;

	private String barCode;

	private String goodsName;

	private String properties;

	private Integer packageTypeId;

	private String packageTypeName;

	private String brand;

	private String supplierName;

	private String remark;

	/**
	 * 获取 租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取 出库订单ID
	 *
	 * @return orderId 出库订单ID
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置 出库订单ID
	 *
	 * @param orderId 出库订单ID
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 箱号
	 *
	 * @return cartonNo 箱号
	 */
	public String getCartonNo() {
		return cartonNo;
	}

	/**
	 * 设置 箱号
	 *
	 * @param cartonNo 箱号
	 */
	public void setCartonNo(String cartonNo) {
		this.cartonNo = cartonNo;
	}

	/**
	 * 获取 货物ID
	 *
	 * @return goodsId 货物ID
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置 货物ID
	 *
	 * @param goodsId 货物ID
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	public String getGoodsNo() {
		return goodsNo;
	}

	public void setGoodsNo(String goodsNo) {
		this.goodsNo = goodsNo;
	}

	/**
	 * 获取 数量
	 *
	 * @return quantity 数量
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置 数量
	 *
	 * @param quantity 数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取 操作时间
	 *
	 * @return operateTime 操作时间
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置 操作时间
	 *
	 * @param operateTime 操作时间
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 获取 操作员ID
	 *
	 * @return operatorId 操作员ID
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 设置 操作员ID
	 *
	 * @param operatorId 操作员ID
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
	}

	/**
	 * 获取 操作员名称
	 *
	 * @return operatorName 操作员名称
	 */
	public String getOperatorName() {
		return operatorName;
	}

	/**
	 * 设置 操作员名称
	 *
	 * @param operatorName 操作员名称
	 */
	public void setOperatorName(String operatorName) {
		this.operatorName = operatorName;
	}

	/**
	 * 获取 货号
	 *
	 * @return barCode 货号
	 */
	public String getBarCode() {
		return barCode;
	}

	/**
	 * 设置 货号
	 *
	 * @param barCode 货号
	 */
	public void setBarCode(String barCode) {
		this.barCode = barCode;
	}

	/**
	 * 获取 货物名称
	 *
	 * @return goodsName 货物名称
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * 设置 货物名称
	 *
	 * @param goodsName 货物名称
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * 获取 属性
	 *
	 * @return properties 属性
	 */
	public String getProperties() {
		return properties;
	}

	/**
	 * 设置 属性
	 *
	 * @param properties 属性
	 */
	public void setProperties(String properties) {
		this.properties = properties;
	}

	/**
	 * 获取 包装类型
	 *
	 * @return packageTypeId 包装类型
	 */
	public Integer getPackageTypeId() {
		return packageTypeId;
	}

	/**
	 * 设置 包装类型
	 *
	 * @param packageTypeId 包装类型
	 */
	public void setPackageTypeId(Integer packageTypeId) {
		this.packageTypeId = packageTypeId;
	}

	/**
	 * 获取包装类型名称
	 *
	 * @return packageTypeName 包装类型名称
	 */
	public String getPackageTypeName() {
		return packageTypeName;
	}

	/**
	 * 设置包装类型名称
	 *
	 * @param packageTypeName 包装类型名称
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
	 * 获取供应商名称
	 *
	 * @return supplierName 供应商名称
	 */
	public String getSupplierName() {
		return supplierName;
	}

	/**
	 * 设置供应商名称
	 *
	 * @param supplierName 供应商名称
	 */
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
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

	public String getDeviceNo() {
		return deviceNo;
	}

	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

}
