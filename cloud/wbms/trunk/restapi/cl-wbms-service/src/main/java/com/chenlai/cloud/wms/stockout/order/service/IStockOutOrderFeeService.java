/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.service;

import java.util.List;

import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrderFee;

/**
 * 出货订单费用Service
 *
 * @author swing.luo
 */
public interface IStockOutOrderFeeService {

	/**
	 * 
	 * 根据订单ID查询出库费用
	 *
	 * @param tenantId 租户ID
	 * @param orderId 订单ID
	 * @return
	 */
	public List<StockOutOrderFee> findByOrderId(Integer tenantId, Integer orderId);

}
