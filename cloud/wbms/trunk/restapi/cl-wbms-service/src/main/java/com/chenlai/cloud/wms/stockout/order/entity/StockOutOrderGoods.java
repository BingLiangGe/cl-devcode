/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.entity;

import com.chenlai.cloud.wms.goods.entity.Goods;

/**
 * 出货商品明细
 * 
 * @author swing.luo
 */
public class StockOutOrderGoods extends Goods {

	private Integer orderId;

	private String lotNo;

	private Integer quantity;

	/**
	 * 获取出货订单id
	 *
	 * @return orderId 出货订单id
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 设置出货订单id
	 *
	 * @param orderId 出货订单id
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}


	/**
	 * 获取批次号
	 *
	 * @return lotNo 批次号
	 */
	public String getLotNo() {
		return lotNo;
	}

	/**
	 * 设置批次号
	 *
	 * @param lotNo 批次号
	 */
	public void setLotNo(String lotNo) {
		this.lotNo = lotNo;
	}

	/**
	 * 获取出货数量
	 *
	 * @return quantity 出货数量
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置出货数量
	 *
	 * @param quantity 出货数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

}
