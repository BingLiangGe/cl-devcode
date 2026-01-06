/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.order.entity;

import com.chenlai.cloud.wms.goods.entity.Goods;

/**
 * 客户订单详细类
 * 
 * @author Bill Xu
 */

public class StockInOrderGoods extends Goods {

	// 自增长 主键
	private Integer orderGoodsId;

	// 租户ID
	private Integer tenantId;

	// 订单号
	private Integer orderId;

	// 订购数量
	private Integer quantity;

	// 批次
	private String lotNo;

	private String orderCode;

	// 货物属性 ｛"属性名":"值","xxx":"xxx"｝
	private String goodsSku;

	/**
	 * 获取/ 自增长 主键
	 *
	 * @return orderGoodsId / 自增长 主键
	 */
	public Integer getOrderGoodsId() {
		return orderGoodsId;
	}

	/**
	 * 设置/ 自增长 主键
	 *
	 * @param orderGoodsId / 自增长 主键
	 */
	public void setOrderGoodsId(Integer orderGoodsId) {
		this.orderGoodsId = orderGoodsId;
	}

	/**
	 * 获取/ 租户ID
	 *
	 * @return tenantId / 租户ID
	 */
	@Override
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置/ 租户ID
	 *
	 * @param tenantId / 租户ID
	 */
	@Override
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取/ 订单号
	 *
	 * @return orderId / 订单号
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置/ 订单号
	 *
	 * @param orderId / 订单号
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 获取/ 订购数量
	 *
	 * @return quantity / 订购数量
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置/ 订购数量
	 *
	 * @param quantity / 订购数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取/ 批次
	 *
	 * @return lotno / 批次
	 */
	public String getLotNo() {
		return lotNo;
	}

	/**
	 * 设置/ 批次
	 *
	 * @param lotno / 批次
	 */
	public void setLotNo(String lotNo) {
		this.lotNo = lotNo;
	}

	public String getOrderCode() {
		return orderCode;
	}

	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	/**
	 * 货物属性 ｛"属性名":"值","xxx":"xxx"｝
	 */
	public String getGoodsSku() {
		return goodsSku;
	}

	/**
	 * 货物属性 ｛"属性名":"值","xxx":"xxx"｝
	 */
	public void setGoodsSku(String goodsSku) {
		this.goodsSku = goodsSku;
	}

}
