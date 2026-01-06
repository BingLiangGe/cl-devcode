/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;

/**
 * 入库订单审核数据访问接口
 *
 * @author abin.ge
 */
public interface IStorageInOrderAuditDao extends IWbmsMarker {

	/**
	 *
	 * 查询入库订单审核数据
	 *
	 * @param params 携带页面传递过来的数据
	 * @return
	 */
	public List<IDynamicEntity> findStorageInOrderAudit(Map<String, Object> params);

	/**
	 *
	 * (审核通过)将制单状态更新为确认状态
	 *
	 * @param stockInOrder
	 */
	public void updateConfirmState(StockInOrder stockInOrder);

	/**
	 *
	 * (审核取消) 将确认状态更新为定单状态
	 *
	 * @param stockInOrder
	 */
	public void updateModifiedState(StockInOrder stockInOrder);

	/**
	 *
	 * 修改入库订单状态:(1,将"制单"状态修改成"确认"状态 2,将"确认"状态修改成"制单"状态)
	 *
	 * @param state 入库状态
	 * @param criteriaState 修改条件：审核状态
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderIds 订单ID列表
	 */
	public void updateStockInOrderState(@Param("state") Integer state, @Param("criteriaState") Integer criteriaState,
			@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("orderIds") List<Integer> orderIds);

	/**
	 * 
	 * 入库订单审核查询
	 * 
	 * @param state 入库状态
	 * @param criteriaState 修改条件：审核状态
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderIds 订单ID列表
	 * @return 查询出的订单列数据
	 */
	public List<StockInOrder> findStorageInOrderAudit(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId, @Param("startTime") Date startTime, @Param("endTime") Date endTime,
			@Param("state") Integer state, @Param("orderCodes") List<String> orderCodes);
}
