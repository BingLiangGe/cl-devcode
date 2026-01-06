/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrderGoods;

/**
 * 出货订单Service
 *
 * @author swing.luo
 */
public interface IStockOutOrderService {

	/**
	 *
	 * 新增出库订单
	 *
	 * @param stockOutOrder
	 */
	public void insert(StockOutOrder stockOutOrder);

	/**
	 *
	 * 新增出库订单信息，含商品详细
	 *
	 * @param stockOutOrder
	 * @param orderGoodsList
	 */
	public void saveOrder(StockOutOrder stockOutOrder, List<StockOutOrderGoods> orderGoodsList);

	/**
	 *
	 * 批量新增出库订单信息，含商品详细
	 *
	 * @param stockOutOrder
	 */
	public void saveOrders(List<StockOutOrder> stockOutOrders);

	/**
	 *
	 * 根据订单id获取订单信息
	 *
	 * @param tenantId
	 * @param orderId
	 * @return
	 */
	public StockOutOrder findById(Integer tenantId, Integer orderId);

	/**
	 * 出库单概要查询
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param customerId
	 * @param orderCode
	 * @param orderDate
	 * @param state
	 * @return
	 * @author Bill XU
	 */
	public List<StockOutOrder> findByIdCustomerIdDate(Integer tenantId, String branchCode, String customerId, String orderCode, String orderDate,
			int state);

	/**
	 *
	 * 出库订单查询
	 *
	 * @param stockOutOrder
	 */
	public List<StockOutOrder> findStockOutOrder(StockOutOrder stockOutOrder);

	/**
	 *
	 * 修改出库订单状态
	 *
	 * @param tenantId
	 * @param orderId
	 * @param state
	 */
	public void updateState(Integer tenantId, Integer orderId, Integer state);

	/**
	 *
	 * 修改出库订单
	 *
	 * @param stockOutOrder
	 */
	public void updateStockOutOrder(StockOutOrder stockOutOrder, List<StockOutOrderGoods> orderGoodsList);

	/**
	 * 根据租户ID、订单编号判断主键是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param orderCode 订单编号
	 */
	public boolean findStockOutOrderCount(Integer tenantId, String orderCode);

	// @@check 参数不明确，关键参数应列出- Tony
	/**
	 * 查询打印出库订单数据
	 *
	 * @param params 查询条件
	 */
	public List<DynamicEntity> findPrintStockOutOrderData(Map<String, Object> params);
}
