/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.order.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;

/**
 * 入库接口
 *
 * @author Bill XU
 */
public interface IStockInOrderDao extends IWbmsMarker {

	/**
	 * 查询概要入库信息
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param customerId
	 * @param orderCode
	 * @param state
	 * @param orderDate
	 * @return 入库概要信息列表
	 */
	public List<StockInOrder> getStockInOrderSummary(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") String customerId, @Param("orderCode") String orderCode, @Param("states") String[] states,
			@Param("orderDate") String orderDate);

	/**
	 *
	 * 新增入库订单
	 *
	 * @param stockInOrder
	 */
	public void insert(StockInOrder stockInOrder);

	/**
	 * 查询概要入库信息
	 *
	 * @param orderCode
	 * @param orderDate
	 * @param salseName
	 * @author abin.ge
	 * @param tenantId
	 * @return 上架清单列表
	 */
	public List<StockInOrder> findStockInOrderDetail(@Param("tenantId") Integer tenantId, @Param("customerId") String customerName,
			@Param("orderCode") String orderCode, @Param("sales") String salesName, @Param("orderDate") String orderDate);

	/**
	 *
	 * 库位分配页面查询订单数据
	 *
	 * @param tenantId 租户编号
	 * @param branchCode 网点编号（货物所属库存）
	 * @param orderCodes 订单编号列表
	 * @param customerId 客户id
	 * @param sales 业务员id
	 * @param orderDateStart 订单开始时间（查询）
	 * @param orderDateEnd 订单结束时间（查询）
	 * @return 订单数据
	 */
	public List<IDynamicEntity> findOrderByAllocation(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("orderCodes") List<String> orderCodes, @Param("customerId") Integer customerId, @Param("sales") Integer sales,
			@Param("orderDateStart") Date orderDateStart, @Param("orderDateEnd") Date orderDateEnd);

	/**
	 *
	 * 根据订单id查询货物id
	 *
	 * @param tenantId 租户id
	 * @param orderId 订单id
	 * @return 货物信息列表
	 */
	public List<IDynamicEntity> findGoodsidsByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);

	/**
	 * 根据入库订单的订单编号更新订单
	 *
	 * @param stockInOrder
	 */
	public void updateByOrderCode(StockInOrder stockInOrder);

	/**
	 * 根据组合条件查询订单信息
	 * 
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderCode 订单编号
	 * @param startTime 开始时间（查询条件）
	 * @param endTime 结束时间（查询时间）
	 * @param customerId 客户ID
	 * @param state 状态
	 */
	public List<StockInOrder> find(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("orderCode") String orderCode,
			@Param("startTime") Date startTime, @Param("endTime") Date endTime, @Param("customerId") Integer customerId, @Param("state") Integer state);

	/**
	 * 根据入库单号查询入库信息
	 *
	 * @param orderId
	 * @return
	 * @author Bill XU
	 * @param orderId2
	 */
	public StockInOrder getStockInOrderById(@Param("orderId") Integer orderId, @Param("tenantId") Integer tenantId);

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
	public void updateStockInOrderState(@Param("state") Integer state, @Param("criteriaState") Integer criteriaState,
			@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("orderIds") List<Integer> orderIds,
			@Param("operatorId") Integer operatorId, @Param("operateTime") Date operateTime);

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
	 * 修改入库单状态（只支持单个状态修改）
	 *
	 * @param tenantId 租户id
	 * @param orderId 订单号
	 * @param state 状态
	 */
	public void updateStateByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId, @Param("state") Integer state);

	/**
	 * 查询打印入库订单数据
	 * 
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findPrintStockInOrderData(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("orderIds") List<String> orderIds);

	/**
	 * 
	 * 到货登记(更新订单状态与到货时间)
	 * 
	 * @param state 订单状态
	 * @param criteriaState 修改条件 入库状态
	 * @param tenantId 租户id
	 * @param branchCode 仓库编号
	 * @param orderIds 订单id集合
	 * @param operatorId 操作id
	 * @param arrivedTime 到货时间
	 */
	public void updateStockInOrderStateAndArrivedTime(@Param("state") Integer state, @Param("criteriaState") Integer criteriaState,
			@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("orderIds") List<Integer> orderIds,
			@Param("operatorId") Integer operatorId, @Param("arrivedTime") Date arrivedTime);
}
