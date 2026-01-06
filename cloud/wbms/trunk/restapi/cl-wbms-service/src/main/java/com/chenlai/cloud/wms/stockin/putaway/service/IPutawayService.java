/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.putaway.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.wms.stockin.putaway.entity.PutawayAffirm;
import com.chenlai.cloud.wms.stockin.putaway.entity.PutawayAffirmGoods;

/**
 * 上架服务接口
 *
 * @author infi.wang
 */
public interface IPutawayService {
	/**
	 *
	 * 查询可以上架的订单数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param simpleCriteriaMap 查询条件
	 * @return 上架确认的订单列表
	 */
	public List<PutawayAffirm> findPutawayAffirmFromStockInOrder(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap);

	/**
	 *
	 * 查询指定订单的货物明细数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param simpleCriteriaMap 查询条件
	 * @return 返回货物明细数据
	 */
	public List<PutawayAffirmGoods> findStockDetailGoodsByOrderId(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap);

	/**
	 *
	 * 上架确认操作，修改入库订单状态、修改货物状态
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderIds 订单ID列表
	 * @param operatorId 操作人
	 */
	public void savePutawayAffirm(Integer tenantId, String branchCode, List<Integer> orderIds, Integer operatorId);
}
