/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrderGoods;

/**
 * 订单明细
 *
 * @author arvin.yang
 */
public interface IStockInOrderGoodsService {

	/**
	 *
	 * 保存订单明细
	 *
	 * @param orderGoodsList
	 */
	public void addStockInOrderGoods(List<StockInOrderGoods> orderGoodsList);

	/**
	 * 根据orderId 删除订单的明细数据
	 *
	 * @param orderId
	 */
	public void deleteByOrderId(String orderId, Integer tenantId);

	/**
	 * 获取入库订单详细信息
	 *
	 * @param stockInOrderId
	 * @param tenantId
	 * @return
	 * @author Bill Xu
	 */
	public List<StockInOrderGoods> getOrderGoodsById(Integer tenantId, String stockInOrderId);

	/**
	 *
	 * 根据订单编号查询货物信息
	 *
	 * @param orderId 订单编号
	 * @param goodsId 商品编号
	 * @param tenantId 租户ID
	 * @return 返回货物数据
	 */
	public List<OrderGoods> findGoodsByCriteria(Integer tenantId, Integer orderId, Integer goodsId);

	/**
	 *
	 * 根据订单编号查询货物信息
	 *
	 * @param orderId 订单编号
	 * @return 返回货物数据
	 */
	public List<StockInOrderGoods> findStockInOrderDetailByOrderId(Integer tenantId, String orderId);

	/**
	 *
	 * 通过库存编号（排的编号）和获取编号查询库位中商品的分布情况，要区分本商品和其他商品的占有率
	 *
	 * @param entity 查询条件
	 * @return 返回库位占有率数据
	 */
	public List<IDynamicEntity> findWarehouseOccupancyByWholeCodeAndRowNo(DynamicExchangeEntity entity);

	/**
	 *
	 * 查询商品在仓库中的位置返回结果（定位到排、列、层）
	 *
	 * @param orderId 订单编号
	 * @param goodsId 商品编号
	 * @return 返回商品在库存中的位置数据
	 */
	public OrderGoods findByTenantOrderGoodsId(Integer tenantId, String orderId, String goodsId, String wareHouseCode);

	/**
	 *
	 * 查询货物类型扩展字段
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 财务中心网点
	 * @param orderId 订单ID
	 * @return 货物类型扩展字段
	 */
	public List<GoodsTypeExtend> findGoodsTypeExtprop(Integer tenantId, String branchCode, Integer orderId);

	/**
	 *
	 * 查询货物类型扩展字段
	 *
	 * @param tenantId 租户ID
	 * @param goodsTypeIds 货物类型id
	 * @return 货物类型扩展字段
	 */
	public List<GoodsTypeExtend> findGoodsTypeByIds(Integer tenantId, List<Integer> goodsTypeIds);

	/**
	 *
	 * 查询货物明细
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 财务中心网点
	 * @param orderId 订单ID
	 *
	 * @return 货物明细列表
	 */
	public List<OrderGoods> findGoodsFromStockInOrder(Integer tenantId, String branchCode, Integer orderId);

	/**
	 *
	 * 根据库位号查询货物体积占库位体积的比例（二期）
	 *
	 * @param sessionUser 用户对象
	 * @param criteriaMap 查询条件Map
	 * @return 货物体积比例列表
	 */
	public List<OrderGoods> findGoodsVolumeRatioByWarehouseCode(UserSession sessionUser, Map<String, Object> criteriaMap);

	/**
	 *
	 * 根据库位号查询货物明细（二期）
	 *
	 * @param sessionUser 用户对象
	 * @param criteriaMap 查询条件Map
	 * @return 货物明细列表
	 */
	public List<OrderGoods> findGoodsDetailByWarehouse(UserSession sessionUser, Map<String, Object> criteriaMap);

}
