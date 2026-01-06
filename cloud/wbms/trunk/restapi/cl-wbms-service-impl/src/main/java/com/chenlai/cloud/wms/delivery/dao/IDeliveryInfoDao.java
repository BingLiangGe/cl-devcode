/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.delivery.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.delivery.entity.DeliveryInfo;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;

/**
 * 送货查询dao
 *
 * @author Fly.Wen
 */
public interface IDeliveryInfoDao extends IWbmsMarker {

	/**
	 *
	 * 查询送货信息(列表) 1
	 *
	 * @param deliveryInfo
	 */
	public List<DeliveryInfo> findDeliverysByCondition(DeliveryInfo deliveryInfo);

	/**
	 *
	 * 根据送货单号 ID查询送货信息
	 *
	 * @param tenantId 租户ID
	 * @param sendOrderId 送货单号ID
	 */
	public List<DeliveryInfo> findDeliveryBySendOrderId(@Param("tenantId") Integer tenantId, @Param("sendOrderId") Integer sendOrderId);

	/**
	 *
	 * 修改送货基本信息
	 *
	 * @param deliveryInfo
	 */
	public void updateDeliveryBysendOrderId(DeliveryInfo deliveryInfo);

	/**
	 *
	 * 根据条件查询出库订单列表
	 *
	 * @param condition
	 */
	public List<StockOutOrder> findStockOutOrderList(StockOutOrder stockOutOrder);

	/**
	 *
	 * 保存发货基本信息
	 *
	 * @param deliveryInfo
	 */
	public void saveDeliveryInfo(DeliveryInfo deliveryInfo);

	/**
	 *
	 * 更新出库订单状态为已发货
	 *
	 * @param stockOutOrder
	 */
	public void updateOutOrderState(StockOutOrder stockOutOrder);

}
