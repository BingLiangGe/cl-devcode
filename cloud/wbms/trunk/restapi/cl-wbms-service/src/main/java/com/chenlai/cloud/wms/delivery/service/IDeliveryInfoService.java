/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.delivery.service;

import java.util.List;

import com.chenlai.cloud.wms.delivery.entity.DeliveryInfo;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;

/**
 * 送货信息Service
 *
 * @author Fly.Wen
 */
public interface IDeliveryInfoService {

	/**
	 *
	 * 送货信息查询(不包含商品详细)
	 *
	 * @param condition
	 * @param tenantId
	 */
	public List<DeliveryInfo> findDeliveryInfoList(DeliveryInfo deliveryInfo);

	/**
	 *
	 * 根据送货单号 ID查询送货信息
	 *
	 * @param tenantId 租户ID
	 * @param sendOrderId 送货单号ID
	 */
	public List<DeliveryInfo> findDeliveryBySendOrderId(Integer tenantId, Integer sendOrderId);

	/**
	 *
	 * 修改送货基本信息
	 *
	 * @param deliveryInfo
	 */
	public void updateDeliveryBysendOrderId(DeliveryInfo deliveryInfo);

	/**
	 *
	 * 出库订单列表查询
	 *
	 * @param condition
	 */
	public List<StockOutOrder> findStockOutOrderList(StockOutOrder stockOutOrder);

	/**
	 *
	 * 保存送货信息
	 *
	 * @param deliveryInfo
	 */
	public void saveDeliveryInfo(DeliveryInfo deliveryInfo);

}
