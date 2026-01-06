/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.wms.stockin.order.entity.ArrivalRegistration;

/**
 * 到货登记状态与货物状态保存接口
 *
 * @author abin.ge
 */
public interface IArrivalRegisterAndStockService {

	/**
	 *
	 *
	 * 到货登记状态与货物状态级保存接口
	 *
	 * @param tenantId 租户ID
	 * @param operatorId 操作人
	 * @param branchCode 网点编号
	 * @param operateTime 到货时间
	 * @param orderIds 订单ID列表
	 */
	public void updateArrivalAndStockState(Integer tenantId, Integer operatorId, String branchCode, Date arrivedTime, List<Integer> orderIds);

	/**
	 *
	 * 查询到货登记信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param simpleCriteriaMap 查询条件
	 * @return
	 */
	public List<ArrivalRegistration> findArrivalRegistration(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap);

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
	 * @param arrivedTime 到货时间
	 */
	public void updateStockInOrderState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds,
			Integer operatorId, Date arrivedTime);
}
