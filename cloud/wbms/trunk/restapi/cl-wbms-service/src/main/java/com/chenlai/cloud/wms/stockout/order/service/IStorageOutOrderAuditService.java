/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;

/**
 * 出库订单审核Service
 *
 * @author abin.ge
 */
public interface IStorageOutOrderAuditService {

	/**
	 * 
	 * 出库订单审核查询
	 * 
	 * @param tenantId 租户id
	 * @param branchCode 仓库编码
	 * @param simpleCriteriaMap 查询条件
	 * @return
	 */
	public List<StockOutOrder> findStorageOutOrderAudit(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap);

	/**
	 *
	 *
	 * 出库订单审核,将"制单"状态更新为"确认"状态
	 *
	 * @param tenantId 租户id
	 * @param branchCode 仓库编码
	 * @param orderIds 订单id集合
	 */
	public void updateConfirmState(Integer tenantId, String branchCode, List<Integer> orderIds);

	/**
	 *
	 *
	 * 出库订单审核,将"确认"状态更新为"制单"状态
	 *
	 * @param tenantId 租户id
	 * @param branchCode 仓库编码
	 * @param orderIds 订单id集合
	 */
	public void updateModifiedState(Integer tenantId, String branchCode, List<Integer> orderIds);

	/**
	 *
	 *
	 * 出库订单审核,将"制单"状态更新为"确认"状态
	 *
	 * @param tenantId 租户id
	 * @param branchCode 仓库编码
	 * @param orderIds 订单id集合
	 */
	public void updateConfirmState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds);

	/**
	 *
	 *
	 * 出库订单审核,将"确认"状态更新为"制单"状态
	 *
	 * @param tenantId 租户id
	 * @param branchCode 仓库编码
	 * @param orderIds 订单id集合
	 */
	public void updateModifiedState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds);

	/**
	 * 
	 * 出库订单取消
	 * 
	 * @param state 订单状态
	 * @param tenantId 租户id
	 * @param branchCode 仓库编码
	 * @param orderIds 订单id集合
	 */
	public void stockOutOrderCancellation(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds);

	/**
	 * 
	 * 出库订单取消
	 * 
	 * @param tenantId 租户id
	 * @param branchCode 仓库编码
	 * @param orderIds 订单id集合
	 */
	public void stockOutOrderCancellation(Integer tenantId, String branchCode, List<Integer> orderIds);
}
