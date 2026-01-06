/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.service;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.stock.stock.entity.Stock;

/**
 * 库存Service接口
 *
 * @author bruce.li
 */
public interface IStockService {
	/**
	 *
	 * 根据商品及入库信息查询库存汇总信息
	 *
	 * @param tenantId 租户Id
	 * @param warehouseCode 库位号
	 * @param customerId 客户Id
	 * @param goodsId 商品Id
	 * @param goodsCode 商品编码
	 * @param orderId 订单Id
	 * @param lotNo 批次号
	 * @param queryStartStockIntime 查询入库时间 >=
	 * @param queryEndStockIntime 查询入库时间 <=
	 * @param goodsName 商品名称（模糊查询）
	 * @return 库存汇总信息
	 */
	public List<IDynamicEntity> findStockSummaryByGoods(Integer tenantId, String warehouseCode, Integer customerId, Integer goodsId,
			String goodsCode, Integer orderId, String lotNo, String queryStartStockIntime, String queryEndStockIntime, String goodsName);

	/**
	 *
	 * 根据库位编码查询库存
	 *
	 * @param tenantId 租户id
	 * @param warehouseCode 库位编码
	 * @return
	 */
	public List<Stock> findStockByWholeCode(Integer tenantId, String warehouseCode);

	/**
	 * 根据库存查询商品id
	 *
	 * @param goodsId 商品id
	 * @param customerId 客户Id
	 * @param lotNo 批次号
	 * @param wareHouseCode 库位号
	 * @param startTime 开始时间
	 * @param endTime 结束时间
	 * @return
	 */
	public List<Integer> findGoodsIdByParam(Integer goodsId, Integer customerId, String lotNo, String wareHouseCode, String startTime, String endTime);

	/**
	 *
	 * 保存预分配的商品数据到库存表
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象
	 * @param dynamicEntities 保存数据对象
	 */
	public void saveStock(Integer tenantId, String boCode, List<? extends IDynamicEntity> dynamicEntities);

	/**
	 *
	 * 根据客户ID查询库存
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param customerid
	 * @return
	 */
	public List<Stock> findStockByCustomerId(Integer tenantId, String branchCode, Integer customerid);

	/**
	 * 
	 * 根据货物id查询库存
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param customerid 客户id
	 * @param goodsId 货物id
	 * @return
	 * @author gavinzhou
	 */
	public Stock findStockByGoodsId(Integer tenantId, String branchCode, Integer customerid, Integer goodsId);

	/**
	 *
	 * 根据订单ID修改库存主表的状态
	 *
	 * @param tenantId 租户ID
	 * @param state 修改后的状态
	 * @param orderIds 订单ID列表
	 */
	public void updateStockStateByOrderIds(Integer tenantId, Integer state, List<Integer> orderIds);

	/**
	 * 
	 * 减去出库数量
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param goodsId 货物id
	 * @param qty 被减数量
	 */
	public void reduceStockOutqty(Integer tenantId, String branchCode, Integer goodsId, Integer qty);

	/**
	 * 
	 * 添加库存
	 *
	 * @param stocks
	 */
	public void addStocks(List<Stock> stocks);

}
