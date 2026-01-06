/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.wms.stock.stock.entity.StockTransation;
import com.chenlai.cloud.wms.stock.stock.entity.StockTransationStatistics;

/**
 * 入库出库台帐Service
 *
 * @author swing.luo
 */
public interface IStockTransationService {

	/**
	 *
	 * 查询货物进销存统计报表
	 *
	 * @param conditionMap keys:[tenantId=租户id,barCodes=货号,customerId=客户id, transdateBegin=开始时间, transdateEnd=开始时间 ]
	 * @return
	 */
	public List<StockTransationStatistics> getStockTransationStatistics(Map<String, Object> conditionMap);

	/**
	 *
	 * 批量新增货物出库记录
	 *
	 * @param stockTransationList
	 */
	public void insertList(List<StockTransation> stockTransationList);
}
