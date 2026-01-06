/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrderGoods;

/**
 * 入库订单信息的维护业务
 *
 * @author arvin.yang
 */
public interface IStockInOrderService {

	/**
	 *
	 * 保存入库订单信息
	 *
	 */
	public void saveStockInOrder(StockInOrder stockInOrder, Integer tenantId, Integer userId, String branchCode);

	/**
	 * 保存入库订单信息， 入库订单导入保存订单信息
	 *
	 * @param stockInOrders
	 * @return
	 */
	public void saveStockInOrder(Map<String, StockInOrder> stockInOrdersMap, List<StockInOrderGoods> stockInOrderGoodsList);

	/**
	 * 获取入库概要信息
	 *
	 * @param tenantId 租户ＩＤ
	 * @param branchCode 仓库编号
	 * @param customerId 客户编号
	 * @param orderNo 入库单编号
	 * @param state 状态
	 * @param orderDate 入库日期
	 * @return 返回入库列表
	 * @author Bill XU
	 */
	public List<StockInOrder> getStockInOrderSummary(Integer tenantId, String branchCode, String customerId, String orderNo, String[] states,
			String orderDate);

	/**
	 *
	 * 上架清单查询列表
	 *
	 * @author abin.ge
	 * @param tenantId 租户id
	 * @param clientId 客户编号
	 * @param orderNo 订单号
	 * @param salesName 业务员
	 * @param orderDate 订单日期
	 * @param 租户ID
	 * @return StockInOrder
	 */
	public List<StockInOrder> findStockInOrderDetail(Integer tenantId, String customerId, String orderCode, String salesName, String orderDate);

	/**
	 *
	 * 库位分配页面查询订单数据
	 *
	 * @param tenantId 租户编号
	 * @param entity 查询条件
	 * @return 订单数据
	 */
	public List<IDynamicEntity> findOrderByAllocation(Integer tenantId, DynamicExchangeEntity entity);

	/**
	 * 入库订单修改
	 *
	 * @param main
	 * @param tenantId
	 * @param userId
	 * @param branchCode
	 */
	public void updateStockInOrder(StockInOrder stockInOrder, Integer tenantId, Integer userId, String branchCode);

	/**
	 * 查询入库订单信息
	 * 
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param criteriaMap 查询条件
	 *
	 * @return 入库订单数据
	 */
	public List<StockInOrder> find(Integer tenantId, String branchCode, Map<String, Object> criteriaMap);

	/**
	 *
	 * 根据订单id查询货物id
	 *
	 * @param tenantId 租户id
	 * @param entity 查询条件
	 * @return 货物信息列表
	 */
	public List<OrderGoods> findGoodsByOrderId(Integer tenantId, DynamicExchangeEntity entity);

	/**
	 * 根据订单号查询订单信息
	 *
	 * @param orderId 订单ID
	 * @param tenantId 租户ID
	 * @return
	 * @author Bill XU
	 */
	public StockInOrder getStockInOrderById(Integer tenantId, Integer orderId);

	/**
	 *
	 * 修改入库订单状态
	 *
	 * @param state 入库状态
	 * @param criteriaState 修改条件：入库状态
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderIds 订单ID列表
	 * @param operatorId 操作人
	 * @param operateTime 操作时间
	 */
	public void updateStockInOrderState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds,
			Integer operatorId, Date operateTime);

	// @@check 参数不明确，关键参数应列出- Tony
	/**
	 * 查询入库订单列表
	 *
	 * @param params
	 * @return
	 * @author arvin.yang
	 */
	public List<DynamicEntity> findStockInOrdersList(Map<String, Object> params);

	/**
	 *
	 * 修改订单状态（只支持单个订单修改）
	 *
	 * @param tenantId 租户id
	 * @param orderId 唯一订单主键号
	 * @param state 状态
	 */
	public void updateStateByOrderId(Integer tenantId, Integer orderId, Integer state);

	/**
	 * 
	 * 查询打印入库订单数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param orderIds 订单ID集合
	 * @return
	 */
	public List<DynamicEntity> findPrintStockInOrderData(Integer tenantId, String branchCode, List<String> orderIds);

	/**
	 * 
	 * 到货登记(更新订单状态与到货时间)
	 * 
	 * @param state 订单状态
	 * @param criteriaState 修改条件 入库状态
	 * @param tenantId 租户id
	 * @param branchCode 仓库编号
	 * @param orderIds 订单集合
	 * @param operatorId 操作id
	 * @param arrivedTime 到货时间
	 */
	public void updateStockInOrderStateAndArrivedTime(Integer state, Integer criteriaState, Integer tenantId, String branchCode,
			List<Integer> orderIds, Integer operatorId, Date arrivedTime);

	/**
	 * 
	 * 导入入库订单信息Excel
	 *
	 * @param excelHeader excel数据列名称列表
	 * @param dataMap excel的数据
	 * @param tenantId 租户ID
	 * @param importId 导入模版ID
	 * @param boCode 业务对象
	 * @return 返回数据List
	 * @throws Exception 异常抛出
	 */
	public List<DynamicEntity> importStockInOrder(List<String> excelHeader, List<Map<String, Object>> dataMap, Integer tenantId, Integer importId,
			String boCode) throws Exception;
}
