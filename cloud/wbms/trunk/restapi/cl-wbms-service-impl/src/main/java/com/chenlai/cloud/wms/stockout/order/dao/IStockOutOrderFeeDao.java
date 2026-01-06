/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrderFee;

/**
 * 出货订单费用dao
 *
 * @author swing.luo
 */
public interface IStockOutOrderFeeDao extends IWbmsMarker {

	/**
	 *
	 * 查询出库订单的费用
	 *
	 * @return
	 */
	public List<StockOutOrderFee> findByOrderId(@Param("tenantId") Integer tenantId, @Param("orderId") Integer orderId);
}
