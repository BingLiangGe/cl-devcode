/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.order.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 客户订单类
 * 
 * @author Bill Xu
 */
public class StockInOrder extends AbstractStaticEntity {

	/**
	 * 订单号，自增长
	 */
	private Integer orderId;

	// 租户ID
	private Integer tenantId;

	// 订单编码
	private String orderCode;

	// 所属仓库
	private String branchCode;

	// 客户ID
	private Integer customerId;

	// 客户编号
	private String customerCode;

	// 客户名称
	private String customerName;

	// 下单日期
	private Date orderDate;

	// 计费方式
	private int chargeMode;

	// 是否上门提提货，:1-是，0-否
	private int pickUp;

	// 取货地址
	private String pickUpAddress;

	// 业务员
	private String sales;

	// 总件数
	private int totalQuantity;

	// 总体积
	private double totalVolume;

	// 订单状态 可选值：1-制单, 2-确认, 3-到货, 4-收货中, 5-已收货, 6-入库中, 7-完成
	private int state;

	// 操作员
	private Integer operatorId;

	// 操作日期
	private Date operateTime;

	// 订单明细数据
	private List<StockInOrderGoods> goods;

	private double totalAmount;

	private Integer unStockQty;

	private Date arrivingTime;

	private String contactor;

	private String contactTel;

	private String orderSource;

	private String remark;

	// 查询时间 开始
	private Date startTime;

	// 查询时间 结束
	private Date endTime;

	private Date arrivedTime;

	/**
	 * 获取//未分配数
	 *
	 * @return unStockQty //未分配数
	 */
	public Integer getUnStockQty() {
		return unStockQty;
	}

	/**
	 * 设置//未分配数
	 *
	 * @param unStockQty //未分配数
	 */
	public void setUnStockQty(Integer unStockQty) {
		this.unStockQty = unStockQty;
	}

	/**
	 * 获取//订单号
	 *
	 * @return orderId //订单号
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置//订单号
	 *
	 * @param orderId //订单号
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 获取/ 租户ID
	 *
	 * @return tenantId / 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置/ 租户ID
	 *
	 * @param tenantId / 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取/ 订单编码
	 *
	 * @return orderCode / 订单编码
	 */
	public String getOrderCode() {
		return orderCode;
	}

	/**
	 * 设置/ 订单编码
	 *
	 * @param orderCode / 订单编码
	 */
	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	/**
	 * 获取/ 所属仓库
	 *
	 * @return branchCode / 所属仓库
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置/ 所属仓库
	 *
	 * @param branchCode / 所属仓库
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取/ 客户ID
	 *
	 * @return customerId / 客户ID
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置/ 客户ID
	 *
	 * @param customerId / 客户ID
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取/ 下单日期
	 *
	 * @return orderDate / 下单日期
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * 设置/ 下单日期
	 *
	 * @param orderDate / 下单日期
	 */
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	/**
	 * 获取//计费方式
	 *
	 * @return chargeMode //计费方式
	 */
	public int getChargeMode() {
		return chargeMode;
	}

	/**
	 * 设置//计费方式
	 *
	 * @param chargeMode //计费方式
	 */
	public void setChargeMode(int chargeMode) {
		this.chargeMode = chargeMode;
	}

	/**
	 * 获取/ 是否上门提提货，:1-是，0-否
	 *
	 * @return pickUp / 是否上门提提货，:1-是，0-否
	 */
	public int getPickUp() {
		return pickUp;
	}

	/**
	 * 设置/ 是否上门提提货，:1-是，0-否
	 *
	 * @param pickUp / 是否上门提提货，:1-是，0-否
	 */
	public void setPickUp(int pickUp) {
		this.pickUp = pickUp;
	}

	/**
	 * 获取/ 取货地址
	 *
	 * @return pickUpAddress / 取货地址
	 */
	public String getPickUpAddress() {
		return pickUpAddress;
	}

	/**
	 * 设置/ 取货地址
	 *
	 * @param pickUpAddress / 取货地址
	 */
	public void setPickUpAddress(String pickUpAddress) {
		this.pickUpAddress = pickUpAddress;
	}

	/**
	 * 获取/业务员
	 *
	 * @return sales /业务员
	 */
	public String getSales() {
		return sales;
	}

	/**
	 * 设置/业务员
	 *
	 * @param sales /业务员
	 */
	public void setSales(String sales) {
		this.sales = sales;
	}

	/**
	 * 获取/总件数
	 *
	 * @return totalQuantity /总件数
	 */
	public int getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 设置/总件数
	 *
	 * @param totalQuantity /总件数
	 */
	public void setTotalQuantity(int totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 获取/总体积
	 *
	 * @return totalVolume /总体积
	 */
	public double getTotalVolume() {
		return totalVolume;
	}

	/**
	 * 设置/总体积
	 *
	 * @param totalVolume /总体积
	 */
	public void setTotalVolume(double totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 获取订单状态 可选值：1-已下单, 2-已收货, 3-已入库, 4-已确认
	 *
	 * @return state 订单状态 可选值：1-已下单, 2-已收货, 3-已入库, 4-已确认
	 */
	public int getState() {
		return state;
	}

	/**
	 * 设置订单状态 可选值：1-已下单, 2-已收货, 3-已入库, 4-已确认
	 *
	 * @param state 订单状态 可选值：1-已下单, 2-已收货, 3-已入库, 4-已确认
	 */
	public void setState(int state) {
		this.state = state;
	}

	/**
	 * 获取/ 操作员
	 *
	 * @return operator / 操作员
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 设置/ 操作员
	 *
	 * @param operator / 操作员
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
	}

	/**
	 * 获取/ 操作日期
	 *
	 * @return operateTime / 操作日期
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置/ 操作日期
	 *
	 * @param operateTime / 操作日期
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	public List<StockInOrderGoods> getGoods() {
		return goods;
	}

	public void setGoods(List<StockInOrderGoods> goods) {
		this.goods = goods;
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

	/**
	 * 获取入库费用
	 *
	 * @return totalAmount 入库费用
	 */
	public double getTotalAmount() {
		return totalAmount;
	}

	/**
	 * 设置入库费用
	 *
	 * @param totalAmount 入库费用
	 */
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndTime() {
		return endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public Date getArrivingTime() {
		return arrivingTime;
	}

	public void setArrivingTime(Date arrivingTime) {
		this.arrivingTime = arrivingTime;
	}

	public String getContactor() {
		return contactor;
	}

	public void setContactor(String contactor) {
		this.contactor = contactor;
	}

	public String getContactTel() {
		return contactTel;
	}

	public void setContactTel(String contactTel) {
		this.contactTel = contactTel;
	}

	public String getOrderSource() {
		return orderSource;
	}

	public void setOrderSource(String orderSource) {
		this.orderSource = orderSource;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取货物到达时间
	 *
	 * @return arrivedTime
	 */
	public Date getArrivedTime() {
		return arrivedTime;
	}

	/**
	 * 设置货物到达时间
	 * 
	 * @param arrivedTime
	 */
	public void setArrivedTime(Date arrivedTime) {
		this.arrivedTime = arrivedTime;
	}

	/**
	 * 
	 * 入库订单状态枚举值
	 * 
	 * @author Infi.wang
	 */
	public enum InOrderState {

		PLACE_AN_ORDER(1, "制单"), CONFIRM(2, "确认"), AOG(3, "到货"), RECEIVING(4, "收货中"), RECEIVED(5, "已收货"), WAREHOUSING(6, "入库中"), COMPLETE(7, "完成");

		private int value;

		private String name;

		private InOrderState(int value, String name) {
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
}
