/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.prestockin.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 扫描查询（扫描公共的实体）实体类
 * 
 * @author lance.lin
 */
public class Scan extends AbstractStaticEntity {

	private Integer tenantId;

	private Integer orderId;

	private String orderCode;

	private String branchCode;

	private String goodsName;

	private String barCode;

	private Integer packageTypeId;

	private String brand;

	private String supplierName;

	private String properties;

	private Integer goodsId;

	private Integer customerId;

	private int quantity;

	private String deviceNo;

	private Integer operatorId;

	private Date operateTime;

	private String goodsNo;

	private List<String> goodsNos;

	private Date startTime;

	private Date endTime;

	private String issueDesc;

	private String cartonNo;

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
	 * 获取 订单ID
	 *
	 * @return orderId 订单ID
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置 订单ID
	 *
	 * @param orderId 订单ID
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 获取 订单号
	 *
	 * @return orderCode 订单号
	 */
	public String getOrderCode() {
		return orderCode;
	}

	/**
	 * 设置 订单号
	 *
	 * @param orderCode 订单号
	 */
	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	/**
	 * 获取 仓库编号
	 *
	 * @return branchCode 仓库编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 仓库编号
	 *
	 * @param branchCode 仓库编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 商品名称
	 *
	 * @return goodsName 商品名称
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * 设置 商品名称
	 *
	 * @param goodsName 商品名称
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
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
	 * 获取 包装类型ID
	 *
	 * @return packageTypeId 包装类型ID
	 */
	public Integer getPackageTypeId() {
		return packageTypeId;
	}

	/**
	 * 设置 包装类型ID
	 *
	 * @param packageTypeId 包装类型ID
	 */
	public void setPackageTypeId(Integer packageTypeId) {
		this.packageTypeId = packageTypeId;
	}

	/**
	 * 获取 品牌
	 *
	 * @return brand 品牌
	 */
	public String getBrand() {
		return brand;
	}

	/**
	 * 设置 品牌
	 *
	 * @param brand 品牌
	 */
	public void setBrand(String brand) {
		this.brand = brand;
	}

	/**
	 * 获取 供应商名称
	 *
	 * @return supplierName 供应商名称
	 */
	public String getSupplierName() {
		return supplierName;
	}

	/**
	 * 设置 供应商名称
	 *
	 * @param supplierName 供应商名称
	 */
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	/**
	 * 获取 货物属性
	 *
	 * @return properties 货物属性
	 */
	public String getProperties() {
		return properties;
	}

	/**
	 * 设置 货物属性
	 *
	 * @param properties 货物属性
	 */
	public void setProperties(String properties) {
		this.properties = properties;
	}

	/**
	 * 获取 商品ID
	 *
	 * @return goodsId 商品ID
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置 商品ID
	 *
	 * @param goodsId 商品ID
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取 客户ID
	 *
	 * @return customerId 客户ID
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置 客户ID
	 *
	 * @param customerId 客户ID
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取 数量
	 *
	 * @return quantity 数量
	 */
	public int getQuantity() {
		return quantity;
	}

	/**
	 * 设置 数量
	 *
	 * @param quantity 数量
	 */
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取 PDA编号
	 *
	 * @return deviceNo PDA编号
	 */
	public String getDeviceNo() {
		return deviceNo;
	}

	/**
	 * 设置 PDA编号
	 *
	 * @param deviceNo PDA编号
	 */
	public void setDeviceNo(String deviceNo) {
		this.deviceNo = deviceNo;
	}

	/**
	 * 获取 操作员
	 *
	 * @return operatorId 操作员
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 设置 操作员
	 *
	 * @param operatorId 操作员
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
	}

	/**
	 * 获取 操作日期
	 *
	 * @return operateTime 操作日期
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置 操作日期
	 *
	 * @param operateTime 操作日期
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 获取 条码
	 *
	 * @return goodsNo 条码
	 */
	public String getGoodsNo() {
		return goodsNo;
	}

	/**
	 * 设置 条码
	 *
	 * @param goodsNo 条码
	 */
	public void setGoodsNo(String goodsNo) {
		this.goodsNo = goodsNo;
	}

	/**
	 * 获取 条码集合
	 *
	 * @return goodsNos 条码集合
	 */
	public List<String> getGoodsNos() {
		return goodsNos;
	}

	/**
	 * 设置 条码集合
	 *
	 * @param goodsNos 条码集合
	 */
	public void setGoodsNos(List<String> goodsNos) {
		this.goodsNos = goodsNos;
	}

	/**
	 * 获取 扫描时间上限区间
	 *
	 * @return startTime 扫描时间上限区间
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置 扫描时间上限区间
	 *
	 * @param startTime 扫描时间上限区间
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取 扫描时间下限区间
	 *
	 * @return endTime 扫描时间下限区间
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置 扫描时间下限区间
	 *
	 * @param endTime 扫描时间下限区间
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 获取不合格原因
	 *
	 * @return issueDesc 不合格原因
	 */
	public String getIssueDesc() {
		return issueDesc;
	}

	/**
	 * 设置不合格原因
	 *
	 * @param issueDesc 不合格原因
	 */
	public void setIssueDesc(String issueDesc) {
		this.issueDesc = issueDesc;
	}

	/**
	 * 获取箱号
	 *
	 * @return cartonNo 箱号
	 */
	public String getCartonNo() {
		return cartonNo;
	}

	/**
	 * 设置箱号
	 * 
	 * @param cartonNo 箱号
	 */
	public void setCartonNo(String cartonNo) {
		this.cartonNo = cartonNo;
	}
}
