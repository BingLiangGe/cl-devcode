/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockup.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
public class StockUpSave extends AbstractStaticEntity {

	private Integer customerId;

	private List<OrderGoods> goods;

	private String orderCode;

	private Date orderDate;

	private Integer sales;

	private String stockupCode;

	private Integer orderId;

	private Integer stockDetailId;

	/**
	 * 获取库存明细ID
	 *
	 * @return stockDetailId 库存明细ID
	 */
	public Integer getStockDetailId() {
		return stockDetailId;
	}

	/**
	 * 设置库存明细ID
	 *
	 * @param stockDetailId 库存明细ID
	 */
	public void setStockDetailId(Integer stockDetailId) {
		this.stockDetailId = stockDetailId;
	}

	/**
	 * 获取订单id
	 *
	 * @return orderId 订单id
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置订单id
	 *
	 * @param orderId 订单id
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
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
	 * 获取商品列表
	 *
	 * @return goods 商品列表
	 */
	public List<OrderGoods> getGoods() {
		return goods;
	}

	/**
	 * 设置商品列表
	 *
	 * @param goods 商品列表
	 */
	public void setGoods(List<OrderGoods> goods) {
		this.goods = goods;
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
	 * 获取订单日期
	 *
	 * @return orderDate 订单日期
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * 设置订单日期
	 *
	 * @param orderDate 订单日期
	 */
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	/**
	 * 获取订单操作人
	 *
	 * @return sales 订单操作人
	 */
	public Integer getSales() {
		return sales;
	}

	/**
	 * 设置订单操作人
	 *
	 * @param sales 订单操作人
	 */
	public void setSales(Integer sales) {
		this.sales = sales;
	}

	/**
	 * 获取入库单号
	 *
	 * @return stockupCode 入库单号
	 */
	public String getStockupCode() {
		return stockupCode;
	}

	/**
	 * 设置入库单号
	 *
	 * @param stockupCode 入库单号
	 */
	public void setStockupCode(String stockupCode) {
		this.stockupCode = stockupCode;
	}
}
