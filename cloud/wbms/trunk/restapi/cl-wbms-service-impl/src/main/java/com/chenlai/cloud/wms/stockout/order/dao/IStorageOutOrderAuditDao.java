/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.dao;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;

/**
 * 出库订单审核数据访问接口
 *
 * @author abin.ge
 */
public interface IStorageOutOrderAuditDao extends IWbmsMarker {

	/**
	 *
	 * 到货登记查询
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param orderCodes 订单号
	 * @param state 所属状态
	 * @param receiverId 客户名称
	 * @param customerId 货主名称
	 * @param startTime 开始时间
	 * @param endTime 结束时间
	 * @return
	 */
	public List<StockOutOrder> findStorageOutOrderAudit(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId, @Param("startTime") Date startTime, @Param("endTime") Date endTime,
			@Param("state") Integer state, @Param("receiverId") Integer receiverId, @Param("orderCodes") List<String> orderCodes);

	/**
	 *
	 * 修改入库订单状态:(1,将"制单"状态修改成"确认"状态 2,将"确认"状态修改成"制单"状态)
	 *
	 * @param state 入库状态
	 * @param criteriaState 修改条件：审核状态
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param orderIds 订单ID列表
	 */
	public void updateStockOutOrderState(@Param("state") Integer state, @Param("criteriaState") Integer criteriaState,
			@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("orderIds") List<Integer> orderIds);

}
