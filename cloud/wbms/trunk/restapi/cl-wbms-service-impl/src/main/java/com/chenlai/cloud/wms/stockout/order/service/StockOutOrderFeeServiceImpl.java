/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.stockout.order.dao.IStockOutOrderFeeDao;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrderFee;

/**
 * 出货订单费用Service
 * 
 * @author swing.luo
 */
@Service("stockOutOrderFeeService")
public class StockOutOrderFeeServiceImpl implements IStockOutOrderFeeService {

	@Autowired
	private IStockOutOrderFeeDao stockOutOrderFeeDao;

	@Override
	public List<StockOutOrderFee> findByOrderId(Integer tenantId, Integer orderId) {
		return stockOutOrderFeeDao.findByOrderId(tenantId, orderId);
	}
}
