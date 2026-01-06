/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.putaway.dao;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.putaway.entity.PutawayAffirm;
import com.chenlai.cloud.wms.stockin.putaway.entity.PutawayAffirmGoods;

/**
 * 上架DAO
 *
 * @author infi.wang
 */
public interface IPutawayDao extends IWbmsMarker {
	/**
	 *
	 * 查询可以上架的订单数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param customerId 客户ID
	 * @param orderDateStart 下单开始时间（查询条件）
	 * @param orderDateEnd 下单结束时间（查询条件）
	 * @param orderCodes 订单编号列表
	 * @param state 状态
	 * @return 上架确认的订单列表
	 */
	public List<PutawayAffirm> findPutawayAffirmFromStockInOrder(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId, @Param("orderDateStart") Date orderDateStart, @Param("orderDateEnd") Date orderDateEnd,
			@Param("orderCodes") List<String> orderCodes, @Param("state") Integer state);

	/**
	 *
	 * 查询指定订单的货物明细数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderId 订单ID
	 * @return 返回货物明细数据
	 */
	public List<PutawayAffirmGoods> findStockDetailGoodsByOrderId(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("orderId") Integer orderId);
}
