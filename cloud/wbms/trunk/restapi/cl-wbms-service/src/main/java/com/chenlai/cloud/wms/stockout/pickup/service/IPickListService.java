/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup.service;

import java.util.List;

import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickList;

/**
 * 商品详情Service
 *
 * @author swing.luo
 */
public interface IPickListService {

	/**
	 * 
	 * 新增拣货清单
	 *
	 * @param orderId 出库订单id
	 * @param pickList 拣货扫描数据
	 */
	public void save(Integer orderId, PickList pickList);

	/**
	 *
	 * 根据出库订单号查询清单
	 * 
	 * @param tenantId 租户id
	 * @param orderId 出库订单
	 * @return
	 */
	public List<PickList> getPickListByOrderId(Integer tenantId, Integer orderId);

	/**
	 *
	 * 根据出库单删除及拣货清单数据
	 * 
	 * @param tenantId 租户id
	 * @param orderId 出库订单号
	 */
	public void deleteByOrderId(Integer tenantId, Integer orderId);

	/**
	 *
	 * 根据出库单编号，修改库存详情在货物状态
	 *
	 * @param tenantId 租户id
	 * @param orderId 出库订单号
	 * @param state 库存状态 枚举值对象：StockDetail.StockDetailState
	 */
	public void updateStockDetailStateByOrderId(Integer tenantId, Integer orderId, int state);

	/**
	 *
	 * 获取拣货清单的商品数据
	 *
	 * @param tenantId 租户id
	 * @param orderId 出库订单id
	 * @return
	 */
	public List<OrderGoods> getPickListGoods(Integer tenantId, Integer orderId);
}
