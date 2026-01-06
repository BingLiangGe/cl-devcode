/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stock.stock.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stock.stock.entity.Stock;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetailExtensional;

/**
 * 入库接口
 *
 * @author Bill Xu
 */
public interface IStockDetailDao extends IWbmsMarker {
	/**
	 * 库存查询，根据类型，库位号或者货物编号
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param goodsId
	 * @param warehouseCodes
	 * @param stockType
	 * @return
	 * @author Bill Xu
	 */
	public List<StockDetail> getStockDetail(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("goodsNo") String goodsNo, @Param("warehouseCode") String warehouseCodes);

	/**
	 *
	 * 查询商品所存放的库位前缀编号（精确到巷道）、库位号（精确到层）
	 *
	 * @param tenantId 租户ID
	 * @param warehouseCode 仓位号
	 * @param orderId 订单ID
	 * @param goodsId 商品ID
	 * @param customerId 客户ID
	 * @param lotNo 批次
	 * @param startOperateTime 入库时间，开始节点
	 * @param endOperateTime 入库时间结束节点
	 * @return 库位编号集合
	 */
	public List<IDynamicEntity> findPrefixCodeByGoodsCriteria(@Param("tenantId") Integer tenantId, @Param("warehouseCode") String warehouseCode,
			@Param("orderId") Integer orderId, @Param("goodsId") Integer goodsId, @Param("customerId") Integer customerId,
			@Param("lotNo") String lotNo, @Param("startOperateTime") Date startOperateTime, @Param("endOperateTime") Date endOperateTime);

	/**
	 *
	 * 新增库存明细数据
	 *
	 * @param stockDetails 库存数据列表
	 */
	public void addStockDetail(List<StockDetail> stockDetails);

	/**
	 *
	 * 新增库存主表数据
	 *
	 * @param stocks 库存数据列表
	 */
	public void addStock(List<Stock> stocks);

	/**
	 *
	 * 获取货物存放的的库位号以及每个库位存放的数量
	 *
	 * @param tenantId
	 * @param goodsId
	 * @param state
	 * @return Map<String, Object> {warehouseCode:A10,quantity:10}
	 * @author swing.luo
	 */
	public List<Map<String, Object>> getWarehouseInfoByGoodsId(@Param("tenantId") Integer tenantId, @Param("goodsId") Integer goodsId,
			@Param("state") Integer state);

	/**
	 *
	 * 根据货物id和库位号查询库存详细列表
	 *
	 * @param tenantId
	 * @param goodsId
	 * @param state
	 * @param warehouseCodes
	 * @return
	 * @author swing.luo
	 */
	public List<StockDetail> getDetailListByGoodsIdAndWarehouseCodes(@Param("tenantId") Integer tenantId, @Param("goodsId") Integer goodsId,
			@Param("state") Integer state, @Param("warehouseCodes") List<String> warehouseCodes);

	/**
	 *
	 * 批量修改库存详情状态
	 *
	 * @param stockDetailIds
	 * @param tenantId
	 * @param state 枚举值 StockDetail.StateEnum
	 * @author swing.luo
	 */
	public void upadteState(@Param("tenantId") Integer tenantId, @Param("stockDetailIds") List<Integer> stockDetailIds, @Param("state") int state);

	/**
	 *
	 * 修改入库订单状态
	 *
	 * @param state 入库状态
	 * @param criteriaState 修改条件：入库状态
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderIds 订单ID列表
	 * @param ngMark 不合格标识#1-合格, 2-不合格
	 */
	public void updateStockDetailState(@Param("state") Integer state, @Param("criteriaState") Integer criteriaState,
			@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("orderIds") List<Integer> orderIds,
			@Param("ngMark") Integer ngMark);

	/**
	 *
	 * 根据所属仓库、订单id查询库存明细
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param goodsId 货物id
	 * @return
	 */
	public List<StockDetail> findStockDetailByGoodsId(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("goodsId") Integer goodsId, @Param("state") Integer state);

	/**
	 *
	 * 根据库位编码查询库存
	 *
	 * @param tenantId 租户id
	 * @param warehouseCode 库位编码
	 * @return
	 */
	public List<Stock> findStockByWholeCode(@Param("tenantId") Integer tenantId, @Param("wholeCode") String wholeCode);

	/**
	 *
	 * 查询库存中货物的统计数据，按照库存状态来统计
	 *
	 * @param tenantId 租户ID
	 * @param barCode 货号
	 * @param customerId 客户ID
	 * @param goodsName 货物名称
	 * @param stockinTimeStart 入库时间开始时间点，查询条件
	 * @param stockinTimeEnd 入库时间结束时间点，查询条件
	 * @return 库存货物统计数据
	 */
	public List<OrderGoods> findStockDetailCountByState(@Param("tenantId") Integer tenantId, @Param("barCodes") List<String> barCodes,
			@Param("customerId") Integer customerId, @Param("goodsName") String goodsName, @Param("stockinTimeStart") Date stockinTimeStart,
			@Param("stockinTimeEnd") Date stockinTimeEnd);

	/**
	 * 
	 * 根据货物条码查询库存
	 *
	 * @param tenantId 租户ID
	 * @param goodsNo 货物条码
	 * @return
	 */
	public StockDetail findByGoodsNo(@Param("tenantId") Integer tenantId, @Param("goodsNo") String goodsNo);

	/**
	 *
	 * 查询库存中货物的明细数据
	 *
	 * @param tenantId 租户ID
	 * @param barCode 货号
	 * @param state 状态
	 * @param customerId 客户ID
	 * @param ngMark 标示，1：合格，2：不合格
	 * @param stockinTimeStart 入库时间（开始时间）
	 * @param stockinTimeEnd 入库时间（结束时间）
	 * @param states 多个状态（到货、可用库存、待下架、待出库）
	 * @return 货物明细数据
	 */
	public List<OrderGoods> findGoodsDetailByState(@Param("tenantId") Integer tenantId, @Param("barCode") String barCode,
			@Param("state") Integer state, @Param("customerId") Integer customerId, @Param("ngMark") Integer ngMark,
			@Param("stockinTimeStart") Date stockinTimeStart, @Param("stockinTimeEnd") Date stockinTimeEnd, @Param("states") List<Integer> states);

	/**
	 *
	 * 二期需求，库存查询-按库位查询-查询库位明细
	 *
	 * @param tenantId 租户ID
	 * @param warehouseCode 库位号
	 * @return 库位信息
	 */
	public List<StockDetailExtensional> findWarehouseByWarehouseCode(@Param("tenantId") Integer tenantId, @Param("warehouseCode") String warehouseCode);

	/**
	 *
	 * 二期需求，库存查询-按库位查询-查询库位货物明细
	 *
	 * @param tenantId 租户ID
	 * @param warehouseCode 库位号
	 * @return 货物明细
	 */
	public List<StockDetailExtensional> findGoodsByWarehouseCode(@Param("tenantId") Integer tenantId, @Param("warehouseCode") String warehouseCode);

	/**
	 *
	 * 根据goodsNos删除数据
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param goodsId 货物id
	 * @param goodsNos 货物条形码
	 */
	public void deleteStockByGoodsNos(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("goodsId") Integer goodsId,
			@Param("goodsNos") List<String> goodsNos);

	/**
	 *
	 * 根据货物条码修改不合格标识
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param goodsNo 货物的条码
	 * @param ngMark 不合格标识
	 */
	public void updateByGoodsNo(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("goodsNo") String goodsNo,
			@Param("ngMark") Integer ngMark);

	/**
	 *
	 * 根据货物条码修改库存状态
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param goodsNo 货物的条码
	 * @param state 状态
	 */
	public void updateStockDetailByGoodsNo(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("goodsNo") String goodsNo, @Param("state") Integer state);

	/**
	 *
	 * 批量修改库存
	 *
	 * @param stockDetails
	 */
	public void batchUpdateStockDetail(@Param("stockDetails") List<StockDetail> stockDetails);

	/**
	 *
	 * 根据货物编码修改状态
	 *
	 * @param tenantId 租户id
	 * @param goodsNo 货物编码
	 * @param newState 新状态
	 */
	public void updateStateByGoodsNo(@Param("tenantId") Integer tenantId, @Param("goodsNo") String goodsNo, @Param("newState") Integer newState);

	/**
	 *
	 * 库存查询，页面头部货物信息
	 *
	 * @param tenantId 租户ID
	 * @param warehouseCode 库位号，精确到层
	 * @return 货物信息
	 */
	public List<OrderGoods> findGoodsByWarehouseHead(@Param("tenantId") Integer tenantId, @Param("warehouseCode") String warehouseCode);

	/**
	 * 根据货物条码修改不合格标识，支持批量修改
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param goodsNo
	 * @param ngMark
	 */
	public void updateByGoodsNos(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("goodsNos") List<String> goodsNo, @Param("ngMark") Integer ngMark);

	/**
	 *
	 * 根据条码批量修改状态
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param goodsNos 货物条码集合
	 * @param newState 新状态
	 */
	public void updateStateByGoodsNos(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("goodsNos") List<String> goodsNos, @Param("state") int newState);

	/**
	 *
	 * 根据货物条码和库位编码查询数据
	 *
	 * @param tenantId 租户ID
	 * @param goodsNo 货物条码
	 * @param warehouseCode 库位编码
	 * @return
	 */
	public StockDetail findByWarehouseCodeAndGoodsNo(@Param("tenantId") Integer tenantId, @Param("goodsNo") String goodsNo,
			@Param("warehouseCode") String warehouseCode);

	/**
	 * 
	 * 客户库存查询，根据货物名称来查询货物信息
	 *
	 * @param tenantId 租户ID
	 * @param goodsName 货物名称
	 * @return 货物信息
	 */
	public List<OrderGoods> findStockDetailByGoodsName(@Param("tenantId") Integer tenantId, @Param("goodsName") String goodsName);

	/**
	 * 
	 * 根据货物ID查询货物多个状态的库存明细
	 *
	 * @param tenantId 租户ID
	 * @param goodsId 货物ID
	 * @param states 状态集合
	 * @return
	 */
	public Integer findStockDetailByNotStates(@Param("tenantId") Integer tenantId, @Param("goodsId") Integer goodsId, @Param("states") int[] states);

}
