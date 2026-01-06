/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrderGoods;

/**
 * 出货商品明细dao
 *
 * @author swing.luo
 */
public interface IStockOutOrderGoodsDao extends IWbmsMarker {

	/**
	 *
	 * 新增出库订单商品明细
	 *
	 * @param orderGoodsList
	 */
	public void insertList(@Param("list") List<StockOutOrderGoods> orderGoodsList);

	/**
	 *
	 * 根据订单编号查询订单货物
	 *
	 * @param orderGoodsList
	 */
	public List<OrderGoods> findByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

	/**
	 *
	 * 根据订单编号查询订单货物
	 *
	 * @param orderGoodsList
	 */
	public List<StockOutOrderGoods> getByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

	/**
	 * 
	 * 根据货物Id查询数据
	 *
	 * @param tenantId 租户ID
	 * @param goodsId 货物ID
	 * @return
	 */
	public List<StockOutOrderGoods> findByGoodsId(@Param("tenantId") Integer tenantId, @Param("goodsId") Integer goodsId);

	/**
	 *
	 * 根椐订单ID与租户ID删除出库订单商品明细
	 *
	 * @param orderId 订单ID
	 * @param tenantId 租户ID
	 */
	public void deleteByOrderId(@Param(value = "tenantId") Integer tenantId, @Param(value = "orderId") Integer orderId);

	/**
	 * 
	 * 查询订单明细
	 *
	 * @param orderId 订单ID
	 * @param tenantId 租户ID
	 * @param customerId 客户ID
	 * @param branchCode 所属仓库
	 * @return
	 */
	public List<DynamicEntity> queryOrderDetail(@Param("orderId") Integer orderId, @Param("tenantId") Integer tenantId,
			@Param("customerId") Integer customerId, @Param("branchCode") String branchCode);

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
	public List<GoodsTypeExtend> findGoodsTypeExtprop(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("orderId") Integer orderId);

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
	public List<OrderGoods> findGoodsFromStockOutOrder(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("orderId") Integer orderId);

	/**
	 * 
	 * 根据订单ID和订单状态查询订单的货物数量
	 *
	 * @param tenantId 租户ID
	 * @param orderIds 订单ID集合
	 * @param orderState 订单状态
	 * @author gavinzhou
	 * @return
	 */
	public Integer getQuantityByOrderStateAndGoodsId(@Param("tenantId") Integer tenantId, @Param("goodsId") Integer goodsId,
			@Param("state") Integer orderState);

}
