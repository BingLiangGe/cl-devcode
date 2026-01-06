/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;

/**
 * 出货订单dao
 *
 * @author swing.luo
 */
public interface IStockOutOrderDao extends IWbmsMarker {

	/**
	 *
	 * 新增出库订单
	 *
	 * @param orderGoodsList
	 */
	public void insert(StockOutOrder stockOutOrder);

	/**
	 *
	 * 出库订单查询
	 *
	 * @param stockOutOrder
	 */
	public List<StockOutOrder> findStockOutOrder(StockOutOrder stockOutOrder);

	/**
	 *
	 * 根据订单id获取订单信息
	 *
	 * @param tenantId
	 * @param orderId
	 * @return
	 */
	public StockOutOrder findById(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

	/**
	 * 查询出库订单概要信息
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param customerId
	 * @param orderCode
	 * @param orderDate
	 * @return
	 * @author Bill XU
	 */
	public List<StockOutOrder> findByIdCustomerOrderDate(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") String customerId, @Param("orderCode") String orderCode, @Param("orderDate") String orderDate,
			@Param("state") int state);

	/**
	 *
	 * 修改出库订单状态
	 *
	 * @param tenantId
	 * @param orderId
	 * @param state
	 */
	public void updateState(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId, @Param("state") Integer state);

	/**
	 *
	 * 修改出库订单
	 *
	 * @param stockOutOrder
	 */
	public void updateStockOutOrder(StockOutOrder stockOutOrder);

	/**
	 * 根据租户ID、订单编号判断主键是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param orderCode 订单编号
	 */
	public Integer findStockOutOrderCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "orderCode") String orderCode);

	/**
	 * 查询打印出库订单数据
	 *
	 * @param params 查询条件
	 */
	public List<DynamicEntity> findPrintStockOutOrderData(Map<String, Object> params);
}
