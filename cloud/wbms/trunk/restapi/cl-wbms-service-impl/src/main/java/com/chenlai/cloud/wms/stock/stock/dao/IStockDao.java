/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stock.stock.entity.Stock;

/**
 * 库存Dao
 *
 * @author bruce.li
 */
public interface IStockDao extends IWbmsMarker {

	/**
	 *
	 * 根据多条件查询查询商品库存汇总情况
	 *
	 * @param tenantId 租户编号
	 * @param warehouseCode 库位编号
	 * @param customerId 客户Id
	 * @param goodsId 商品Id
	 * @param goodsCode 商品编码
	 * @param goodsName 商品名称
	 * @param lotNo 批次号
	 * @param orderId 订单Id
	 * @param queryStartStockIntime 查询入库开始时间
	 * @param queryEndStockIntime 查询入库结束时间
	 * @return 库存中商品汇总信息
	 */
	public List<IDynamicEntity> findGoodsStockCountByMutiParams(@Param("tenantId") Integer tenantId, @Param("warehouseCode") String warehouseCode,
			@Param("customerId") Integer customerId, @Param("goodsId") Integer goodsId, @Param("goodsCode") String goodsCode,
			@Param("goodsName") String goodsName, @Param("lotNo") String lotNo, @Param("orderId") Integer orderId,
			@Param("queryStartStockIntime") String queryStartStockIntime, @Param("queryEndStockIntime") String queryEndStockIntime);

	/**
	 * 查询商品id
	 *
	 * @param tenantId
	 * @param goodsId
	 * @param lotNo
	 * @param wareHouseCode
	 * @param startTime
	 * @param endTime
	 * @return
	 */
	public List<Integer> findGoodsIdByParam(@Param("tenantId") Integer tenantId, @Param("goodsId") Integer goodsId, @Param("lotNo") String lotNo,
			@Param("wareHouseCode") String wareHouseCode, @Param("startTime") String startTime, @Param("endTime") String endTime);

	/**
	 *
	 * 根据客户id查询库存
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param customeriId 客户ID
	 * @return
	 */
	public List<Stock> findStockByCustomerId(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId);

	/**
	 * 
	 * 根据货物id查询库存
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param customerId 客户ID
	 * @param goodsId 货物id
	 * @return
	 * @author gavinzhou
	 */
	public Stock findStockByGoodsId(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId, @Param("goodsId") Integer goodsId);

	/**
	 *
	 * 根据订单ID修改库存主表的状态
	 *
	 * @param tenantId 租户ID
	 * @param state 修改后的状态
	 * @param orderIds 订单ID列表
	 */
	public void updateStockStateByOrderIds(@Param("tenantId") Integer tenantId, @Param("state") Integer state,
			@Param("orderIds") List<Integer> orderIds);

	/**
	 * 
	 * 减去出库数量
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param goodsId 货物id
	 * @param qty 被减数量
	 */
	public void reduceStockOutqty(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("goodsId") Integer goodsId,
			@Param("qty") Integer qty);

	/**
	 * 
	 * 添加库存数量
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param goodsId 货物id
	 * @param qty 被加数
	 */
	public void addStockOutqty(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("goodsId") Integer goodsId,
			@Param("qty") Integer qty);

	/**
	 * 
	 * 添加库存
	 *
	 * @param stocks
	 */
	public void addStocks(@Param("stocks") List<Stock> stocks);
}
