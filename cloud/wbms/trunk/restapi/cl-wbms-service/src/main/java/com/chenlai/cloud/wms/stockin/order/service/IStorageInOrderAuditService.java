/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;

/**
 * 入库订单审核Service
 *
 * @author abin.ge
 */
public interface IStorageInOrderAuditService {

	/**
	 *
	 * 修改入库订单状态
	 *
	 * @param state 入库状态
	 * @param criteriaState 修改条件：入库状态
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderIds 订单ID列表
	 */
	public void updateConfirmState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds);

	/**
	 *
	 * 入库订单审核操作,将“制单” 状态 修改成“入库”状态
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param orderIds
	 */
	public void updateConfirmState(Integer tenantId, String branchCode, List<Integer> orderIds);

	/**
	 *
	 * 入库订单审核操作,将“入库” 状态 修改成“制单”状态
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param orderIds
	 */
	public void updateModifiedState(Integer tenantId, String branchCode, List<Integer> orderIds);

	/**
	 *
	 * 修改入库订单状态 将"入库"状态 修改成 "制单" 状态
	 *
	 * @param state 入库状态
	 * @param criteriaState 修改条件：入库状态
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderIds 订单ID列表
	 */
	public void updateModifiedState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds);

	/**
	 * 
	 * 到货登记查询
	 * 
	 * @param tenantId 租户id
	 * @param branchCode 仓库编号
	 * @param simpleCriteriaMap 查询条件
	 * @return
	 */
	public List<StockInOrder> findStorageInOrderAudit(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap);
}
