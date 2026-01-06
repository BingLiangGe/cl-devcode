/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.service;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stock.stock.entity.Stock;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetailExtensional;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseInfo;

/**
 * 库存详情Service
 *
 * @author swing.luo
 */
public interface IStockDetailService {

	/**
	 * 
	 * 根据库位编码和货物编码查询库存明细
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param goodsCode
	 * @param wareHouseCode
	 * @return
	 */
	public List<StockDetail> getStockDetail(Integer tenantId, String branchCode, String goodsCode, String wareHouseCode);

	/**
	 *
	 * 保存预分配的商品数据到库存明细表
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象
	 * @param dynamicEntities 保存数据对象
	 */
	public void saveStockDetail(Integer tenantId, String boCode, List<? extends IDynamicEntity> dynamicEntities);

	/**
	 *
	 * 查询商品所存放的库位前缀编号（精确到巷道）、库位号（精确到层）
	 *
	 * @param tenantId 租户ID
	 * @param tenantName 租户名称
	 * @param userCode 用户编码
	 * @param warehouseCode 仓位号
	 * @param orderId 订单ID
	 * @param goodsId 商品ID
	 * @param customerId 客户ID
	 * @param lotNo 批次
	 * @param startOperateTime 入库时间，开始节点
	 * @param endOperateTime 入库时间结束节点
	 * @return 库位编号集合
	 */
	public List<IDynamicEntity> findPrefixCodeByGoodsCriteria(Integer tenantId, String tenantName, String userCode, String warehouseCode,
			Integer orderId, Integer goodsId, Integer customerId, String lotNo, Date startOperateTime, Date endOperateTime);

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
	 * 上架确认页面查询树形结构
	 *
	 * @param user 用户信息
	 * @param simpleCriteria 查询条件
	 *
	 * @return 库位树结构
	 * @throws SQLException sql异常
	 */
	public List<WarehouseInfo> findWareHouseTreeForStockInAffirm(UserSession user, Map<String, Object> simpleCriteria) throws SQLException;

	/**
	 *
	 * 获取货物存放的的库位号以及每个库位存放的数量
	 *
	 * @param tenantId
	 * @param goodsId
	 * @param state
	 * @author swing.luo
	 * @return Map<String, Object> {warehouseCode:A10,quantity:10}
	 */
	public List<Map<String, Object>> getWarehouseInfoByGoodsId(Integer tenantId, Integer goodsId, Integer state);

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
	public List<StockDetail> getDetailListByGoodsIdAndWarehouseCodes(Integer tenantId, Integer goodsId, Integer state, List<String> warehouseCodes);

	/**
	 *
	 * 批量修改库存详情状态
	 *
	 * @param stockDetailIds
	 * @param tenantId
	 * @param state
	 * @author swing.luo
	 */
	public void upadteState(Integer tenantId, List<Integer> stockDetailIds, int state);

	/**
	 *
	 * 根据goodsNos修改货物状态
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param newState 新状态
	 */
	public void updateStateByGoodsNos(Integer tenantId, String branchCode, List<String> goodsNos, int newState);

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
	public void updateStockDetailState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds,
			Integer ngMark);

	/**
	 *
	 * 根据所属仓库、货物id查询库存明细,如果state为null则查询所有状态的数据
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param goodsId 货物id
	 * @param state 状态
	 * @return
	 */
	public List<StockDetail> findStockDetailByGoodsId(Integer tenantId, String branchCode, Integer goodsId, Integer state);

	/**
	 *
	 * 查询库存中货物的统计数据，按照库存状态来统计
	 *
	 * @param tenantId 租户ID
	 * @param criteriaMap 查询条件
	 * @return 库存货物统计数据
	 */
	public List<OrderGoods> findStockDetailCountByState(Integer tenantId, Map<String, Object> criteriaMap);

	/**
	 *
	 * 查询库存中货物的明细数据
	 *
	 * @param tenantId 租户ID
	 * @param criteriaMap 查询条件
	 * @return 货物明细数据
	 */
	public List<OrderGoods> findGoodsDetailByState(Integer tenantId, Map<String, Object> criteriaMap);

	/**
	 *
	 * 二期需求，库存查询-按库位查询-查询库位明细
	 *
	 * @param tenantId 租户ID
	 * @param warehouseCode 库位号
	 * @return 库位信息
	 */
	public List<StockDetailExtensional> findWarehouseByWarehouseCode(Integer tenantId, String warehouseCode);

	/**
	 *
	 * 二期需求，库存查询-按库位查询-查询库位货物明细
	 *
	 * @param tenantId 租户ID
	 * @param warehouseCode 库位号
	 * @return 货物明细
	 */
	public List<StockDetailExtensional> findGoodsByWarehouseCode(Integer tenantId, String warehouseCode);

	/**
	 *
	 * 根据goodsNos删除数据
	 *
	 * @param tenantId 租户id
	 * @param branchCode 所属仓库
	 * @param goodsId 货物id
	 * @param goodsNos 货物条形码
	 */
	public void deleteStockByGoodsNos(Integer tenantId, String branchCode, Integer goodsId, List<String> goodsNos);

	/**
	 *
	 * 库存查询，页面头部货物信息
	 *
	 * @param tenantId 租户ID
	 * @param criteriaMap 库位号，精确到层，查询条件
	 * @return 货物信息
	 */
	public List<OrderGoods> findGoodsByWarehouseHead(Integer tenantId, Map<String, Object> criteriaMap);

	/**
	 *
	 * 根据货物条码修改不合格标识
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param goodsNo 货物的条码
	 * @param ngMark 不合格标识
	 */
	public void updateByGoodsNo(Integer tenantId, String branchCode, String goodsNo, Integer ngMark);

	/**
	 *
	 * 根据货物条码修改库存状态
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param goodsNo 货物的条码
	 * @param state 状态
	 */
	public void updateStockDetailByGoodsNo(Integer tenantId, String branchCode, String goodsNo, Integer state);

	/**
	 * 根据库位编码和货物条码查询数据
	 *
	 * @param tenantId 租户ID
	 * @param goodsNo 货物条码
	 * @param warehouseCode 库位编码
	 * @return
	 */
	public StockDetail findByWarehouseCodeAndGoodsNo(Integer tenantId, String goodsNo, String warehouseCode);

	/**
	 * 根据货物条码查询数据
	 *
	 * @param tenantId 租户ID
	 * @param goodsNo 货物条码
	 * @return
	 */
	public StockDetail findByGoodsNo(Integer tenantId, String goodsNo);

	/**
	 * 
	 * 客户库存查询，根据货物名称来查询货物信息
	 *
	 * @param tenantId 租户id
	 * @param simpleCriteMap 查询条件
	 * @return 货物信息
	 */
	public List<OrderGoods> findStockDetailByGoodsName(Integer tenantId, Map<String, Object> simpleCriteMap);

	/**
	 * 
	 * 根据货物ID获取该货物的实际库存数量
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param goodsId 货物ID
	 * @return
	 */
	public Integer getStockQuantityByGoodsId(Integer tenantId, String branchCode, Integer goodsId);

	/**
	 * 
	 * 根据货物ID查询货物多个状态的库存明细
	 *
	 * @param tenantId 租户ID
	 * @param goodsId 货物ID
	 * @param states 状态集合
	 * @return
	 */
	public Integer findStockDetailByNotStates(Integer tenantId, Integer goodsId, int[] states);
}
