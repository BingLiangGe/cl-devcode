/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.service;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrderGoods;

/**
 * 出货商品明细Service
 *
 * @author swing.luo
 */
public interface IStockOutOrderGoodsService {

	/**
	 *
	 * 新增出库订单商品明细
	 *
	 * @param orderGoodsList
	 */
	public void insertList(List<StockOutOrderGoods> orderGoodsList);

	/**
	 *
	 * 根据订单编号查询订单货物
	 *
	 * @param orderGoodsList
	 * @author Bill XU
	 */
	public List<OrderGoods> findByOrderId(Integer tenantId, Integer orderId);

	/**
	 *
	 * 根据订单编号查询订单货物
	 *
	 * @param orderGoodsList
	 */
	public List<StockOutOrderGoods> getByOrderId(Integer tenantId, Integer orderId);

	/**
	 *
	 * 根椐订单ID与租户ID删除出库订单商品明细
	 *
	 * @param orderId 订单ID
	 * @param tenantId 租户ID
	 */
	public void deleteByOrderId(Integer tenantId, Integer orderId);

	/**
	 * 
	 * 查询出库订单明细数据
	 *
	 * @param orderId 订单ID
	 * @param tenantId 租户ID
	 * @param customerId 客户ID
	 * @param branchCode 所属仓库
	 * @return
	 */
	public List<DynamicEntity> queryOrderDetail(Integer orderId, Integer tenantId, Integer customerId, String branchCode);

	/**
	 *
	 * 查询货物类型扩展字段
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param orderId 订单ID
	 *
	 * @return 货物类型扩展字段
	 */
	public List<GoodsTypeExtend> findGoodsTypeExtprop(Integer tenantId, String branchCode, Integer orderId);

	/**
	 *
	 * 查询货物明细
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param orderId 订单ID
	 *
	 * @return 货物明细列表
	 */
	public List<OrderGoods> findGoodsFromStockOutOrder(Integer tenantId, String branchCode, Integer orderId);

	/**
	 *
	 * 根据货物id查询数据
	 *
	 * @param tenantId 租户ID
	 * @param goodsId 货物ID
	 * @return
	 */
	public List<StockOutOrderGoods> findByGoodsId(Integer tenantId, Integer goodsId);

	/**
	 * 
	 * 根据货物ID和订单状态查询订单的货物数量
	 *
	 * @param tenantId 租户ID
	 * @param goodsId 货物ID
	 * @param orderState 订单状态
	 * @return
	 * @author gavinzhou
	 */
	public Integer getQuantityByOrderStateAndGoodsId(Integer tenantId, Integer goodsId, Integer orderState);

}
