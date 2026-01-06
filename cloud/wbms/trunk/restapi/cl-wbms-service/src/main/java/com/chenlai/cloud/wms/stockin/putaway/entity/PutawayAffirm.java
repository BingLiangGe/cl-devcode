/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.putaway.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 上架确认订单表对象
 * 
 * @author infi.wang
 */
public class PutawayAffirm extends AbstractStaticEntity {
	private Integer orderId;

	private String orderCode;

	private Integer customerId;

	private Integer totalQuantity;

	private double totalVolume;

	private Date operateTime;

	private String remark;

	private List<String> orderCodes;

	private Date orderDate;

	private Integer stockTotalQuantity;

	/**
	 * 获取库存中货物数量
	 *
	 * @return stockTotalQuantity 库存中货物数量
	 */
	public Integer getStockTotalQuantity() {
		return stockTotalQuantity;
	}

	/**
	 * 设置库存中货物数量
	 *
	 * @param stockTotalQuantity 库存中货物数量
	 */
	public void setStockTotalQuantity(Integer stockTotalQuantity) {
		this.stockTotalQuantity = stockTotalQuantity;
	}

	/**
	 * 获取订单时间
	 *
	 * @return orderDate 订单时间
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * 设置订单时间
	 *
	 * @param orderDate 订单时间
	 */
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	/**
	 * 获取订单编号列表
	 *
	 * @return orderCodes 订单编号列表
	 */
	public List<String> getOrderCodes() {
		return orderCodes;
	}

	/**
	 * 设置订单编号列表
	 *
	 * @param orderCodes 订单编号列表
	 */
	public void setOrderCodes(List<String> orderCodes) {
		this.orderCodes = orderCodes;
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
	 * @param customerId 客户ID
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取总数量
	 *
	 * @return totalQuantity 总数量
	 */
	public double getTotalQuantity() {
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
	 * 获取总体积
	 *
	 * @return totalVolume 总体积
	 */
	public double getTotalVolume() {
		return totalVolume;
	}

	/**
	 * 设置总体积
	 *
	 * @param totalVolume 总体积
	 */
	public void setTotalVolume(double totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 获取下单时间
	 *
	 * @return operateTime 下单时间
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置下单时间
	 *
	 * @param operateTime 下单时间
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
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
