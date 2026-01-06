/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.delivery.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.delivery.dao.IDeliveryInfoDao;
import com.chenlai.cloud.wms.delivery.entity.DeliveryInfo;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder.OutOrderState;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderService;
import com.chenlai.cloud.wms.stockout.pickup.service.IPickListService;

/**
 * 送货查询Service实现类
 *
 * @author Fly.Wen
 */
@Service("deliveryInfoService")
public class DeliveryInfoServiceImpl implements IDeliveryInfoService {

	@Autowired
	private IDeliveryInfoDao deliveryInfoDao;

	@Autowired
	private IStockOutOrderService stockOutOrderService;

	@Autowired
	private IPickListService pickListService;

	/**
	 *
	 * 查询送货的信息
	 *
	 * @param StaticExchangeEntity<DeliveryInfo> 页面传入查询条件对象
	 * @param tenantId 租户ID
	 *
	 * @return List<DeliveryInfo> 送货信息列表
	 */
	@Override
	public List<DeliveryInfo> findDeliveryInfoList(DeliveryInfo deliveryInfo) {

		List<DeliveryInfo> deliveryInfos = deliveryInfoDao.findDeliverysByCondition(deliveryInfo);
		if (deliveryInfos != null && deliveryInfos.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(orderCodes)作为key
			if (deliveryInfo.getSendOrderCodes() != null && deliveryInfo.getSendOrderCodes().size() > 0) {
				Map<String, DeliveryInfo> deliveryInfoMap = new HashMap<String, DeliveryInfo>();
				for (DeliveryInfo delivery : deliveryInfos) {
					deliveryInfoMap.put(delivery.getSendOrderCode().trim(), delivery);
				}
				// 清空库存List，重新排序后再依次放入
				deliveryInfos.clear();
				DeliveryInfo scanEntity = null;
				for (String sendOrderCode : deliveryInfo.getSendOrderCodes()) {
					scanEntity = deliveryInfoMap.get(sendOrderCode.trim());
					if (scanEntity != null) {
						deliveryInfos.add(scanEntity);
					}
				}
			}
		}
		return deliveryInfos;
	}

	/**
	 *
	 * 根据送货单号 ID查询送货信息
	 *
	 * @param tenantId 租户ID
	 * @param sendOrderId 送货单号ID
	 *
	 * @return List<DeliveryInfo> 送货信息列表
	 */
	@Override
	public List<DeliveryInfo> findDeliveryBySendOrderId(Integer tenantId, Integer sendOrderId) {
		return deliveryInfoDao.findDeliveryBySendOrderId(tenantId, sendOrderId);
	}

	/**
	 *
	 * 修改送货信息
	 *
	 * @param deliveryInfo 送货信息对象
	 *
	 */
	@Override
	public void updateDeliveryBysendOrderId(DeliveryInfo deliveryInfo) {
		// 修改送货基本信息
		deliveryInfoDao.updateDeliveryBysendOrderId(deliveryInfo);
	}

	/**
	 *
	 * 通过条件查询出库订单列表信息
	 *
	 * @param condition 多个查询条件组装
	 *
	 * @return List<StockOutOrder> 出库订单列表
	 */
	@Override
	public List<StockOutOrder> findStockOutOrderList(StockOutOrder stockOutOrder) {

		List<StockOutOrder> stockOutOrders = deliveryInfoDao.findStockOutOrderList(stockOutOrder);
		if (stockOutOrders != null && stockOutOrders.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(orderCodes)作为key
			if (stockOutOrder.getOrderCodes() != null && stockOutOrder.getOrderCodes().size() > 0) {
				Map<String, StockOutOrder> stockOutOrderMap = new HashMap<String, StockOutOrder>();
				for (StockOutOrder OutOrder : stockOutOrders) {
					stockOutOrderMap.put(OutOrder.getOrderCode().trim(), OutOrder);
				}
				// 清空库存List，重新排序后再依次放入
				stockOutOrders.clear();
				StockOutOrder scanEntity = null;
				for (String orderCode : stockOutOrder.getOrderCodes()) {
					scanEntity = stockOutOrderMap.get(orderCode.trim());
					if (scanEntity != null) {
						stockOutOrders.add(scanEntity);
					}
				}
			}
		}
		return stockOutOrders;
	}

	/**
	 *
	 * 保存送货信息
	 *
	 * @param deliveryInfo 送货信息对象
	 *
	 */
	@Override
	public void saveDeliveryInfo(DeliveryInfo deliveryInfo) {
		StockOutOrder outOrder = stockOutOrderService.findById(deliveryInfo.getTenantId(), deliveryInfo.getOrderId());
		// 保存送货基本信息
		deliveryInfo.setCustomerId(outOrder.getCustomerId());
		deliveryInfo.setReceiverId(outOrder.getReceiverId());
		deliveryInfo.setReceiverName(outOrder.getReceiverName());
		deliveryInfoDao.saveDeliveryInfo(deliveryInfo);
		// 更新出库订单为出库状态()
		outOrder.setState(OutOrderState.OUT_STOCK.getValue());
		outOrder.setTenantId(deliveryInfo.getTenantId());
		outOrder.setOperateTime(new Date());
		deliveryInfoDao.updateOutOrderState(outOrder);

		// 将库位状态修改为出库
		pickListService.updateStockDetailStateByOrderId(deliveryInfo.getTenantId(), deliveryInfo.getOrderId(),
				StockDetail.StockDetailState.OUT_STOCK.getValue());
	}
}
