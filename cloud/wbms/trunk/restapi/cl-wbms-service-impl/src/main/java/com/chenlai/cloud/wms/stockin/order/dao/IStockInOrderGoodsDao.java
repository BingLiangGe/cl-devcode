/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.order.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrderGoods;

/**
 * 入库详细信息接口
 *
 * @author Bill Xu
 */
public interface IStockInOrderGoodsDao extends IWbmsMarker {

	/**
	 * 查询详细入库信息
	 *
	 * @param orderId
	 * @return 入库详细信息列表
	 */
	public List<StockInOrderGoods> getStockInOrderGoodsById(@Param("tenantId") Integer tenantId, @Param("orderId") String orderId);

	/**
	 *
	 * 新增入库订单商品明细
	 *
	 * @param orderGoodsList
	 */
	public void insertList(@Param("list") List<StockInOrderGoods> orderGoodsList);

	/**
	 * 根据orderId删除订单的明细数据
	 *
	 * @param orderId 订单ID
	 */
	public void deleteByOrderId(@Param("orderId") String orderId, @Param("tenantId") Integer tenantId);

	/**
	 *
	 * 根据订单编号查询货物信息
	 *
	 * @param orderId 订单编号
	 * @param goodsId 商品编号
	 * @param tenantId 租户ID
	 * @return 返回货物数据
	 */
	public List<OrderGoods> findGoodsByCriteria(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId,
			@Param("goodsId") Integer goodsId);

	// @@check 缺失tenantid参数 - Tony
	/**
	 * 入库订单查询模块 -->明细操作功能 （根据订单编号查询该订单的明细数据 ）
	 * 
	 * @param tenantId
	 *
	 * @param orderId
	 * @return
	 */
	public List<StockInOrderGoods> findStockInOrderGoodsByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") String orderId);

	/**
	 * 获取订购货物的详细信息
	 *
	 * @param tenantId
	 * @param orderId
	 * @param wareHouseCode
	 * @return
	 * @author Bill XU
	 */
	public OrderGoods findByTenantOrderGoodsId(@Param("tenantId") Integer tenantId, @Param("orderId") String orderId,
			@Param("goodsId") String goodsId, @Param("wareHouseCode") String wareHouseCode);

	// @@check 缺失tenantid参数 - Tony
	/**
	 *
	 * 查询商品在仓库中的那个仓库那个排（定位到排。排的编号可以确定是那个仓库）
	 *
	 * @param goodsId 商品编号
	 * @return 返回商品在库存中的位置数据
	 */
	public List<IDynamicEntity> findGoodsPlaceForWarehouseRows(@Param("goodsId") Integer goodsId);

	// @@check 缺失tenantid参数 - Tony
	/**
	 *
	 * 查询指定排库位中商品的体积占有率
	 *
	 * @param wholeCode 库位编号（巷道的编号）
	 * @param rowNo 排的序号（表示第几排）
	 * @return 返回库位占有率数据
	 */
	public List<IDynamicEntity> findWarehouseOccupancyByWholeCodeAndRowNo(@Param("wholeCode") String wholeCode, @Param("rowNo") Integer rowNo);

	/**
	 *
	 * 查询货物类型扩展字段
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 财务中心网点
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
	 * @param branchCode 财务中心网点
	 * @param orderId 订单ID
	 *
	 * @return 货物明细列表
	 */
	public List<OrderGoods> findGoodsFromStockInOrder(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("orderId") Integer orderId);

	/**
	 *
	 * 查询货物类型扩展字段
	 *
	 * @param tenantId 租户ID
	 * @param goodsTypeIds 货物类型id
	 * @return 货物类型扩展字段
	 */
	public List<GoodsTypeExtend> findGoodsTypeByIds(@Param("tenantId") Integer tenantId, @Param("goodsTypeIds") List<Integer> goodsTypeIds);

	/**
	 *
	 * 根据库位号查询货物体积占库位体积的比例（二期）
	 *
	 * @param tenantId 租户ID
	 * @param prefixCode 库位号前缀
	 * @param rowNo 排号
	 * @return 货物体积比例列表
	 */
	public List<OrderGoods> findGoodsVolumeRatioByWarehouseCode(@Param("tenantId") Integer tenantId, @Param("prefixCode") String prefixCode,
			@Param("rowNo") Integer rowNo);

	/**
	 *
	 * 根据库位号查询货物明细（二期）
	 *
	 * @param tenantId 租户ID
	 * @param prefixCode 库位号前缀
	 * @param rowNo 排号
	 * @return 货物明细列表
	 */
	public List<OrderGoods> findGoodsDetailByWarehouse(@Param("tenantId") Integer tenantId, @Param("prefixCode") String prefixCode,
			@Param("rowNo") Integer rowNo);

}
