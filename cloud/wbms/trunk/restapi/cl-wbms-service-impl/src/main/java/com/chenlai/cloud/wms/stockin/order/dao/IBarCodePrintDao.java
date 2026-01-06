/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.dao;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;

/**
 * 条码打印接口
 *
 * @author abin.ge
 */
public interface IBarCodePrintDao extends IWbmsMarker {

	/**
	 *
	 * 条码打印查询
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param orderCodes 订单号
	 * @param state 所属状态
	 * @param customerId 客户名称
	 * @param startTime 开始时间
	 * @param endTime 结束时间
	 * @return
	 */
	public List<StockInOrder> findBarCodePrint(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId, @Param("startTime") Date startTime, @Param("endTime") Date endTime,
			@Param("state") Integer state, @Param("orderCodes") List<String> orderCodes);

}
