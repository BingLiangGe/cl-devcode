/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;

/**
 * 条码打印服务层
 *
 * @author abin.ge
 */
public interface IBarCodePrintService {

	/**
	 *
	 * 查询需要打印的条码
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param simpleCriteriaMap 查询条件
	 * @return
	 */
	public List<StockInOrder> findBarCodePrint(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap);

}
