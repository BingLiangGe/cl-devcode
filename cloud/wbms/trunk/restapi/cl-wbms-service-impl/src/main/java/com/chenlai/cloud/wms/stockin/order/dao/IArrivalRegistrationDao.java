/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.dao;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.order.entity.ArrivalRegistration;

/**
 * 到货登记数据访问层
 *
 * @author abin.ge
 */
public interface IArrivalRegistrationDao extends IWbmsMarker {

	/**
	 *
	 * 到货登记查询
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
	public List<ArrivalRegistration> findArrivalRegistration(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId, @Param("startTime") Date startTime, @Param("endTime") Date endTime,
			@Param("state") Integer state, @Param("orderCodes") List<String> orderCodes);

	/**
	 * 
	 * 到货登记取消,将"到货" 状态修改成"确认" 状态,并将时间置为空
	 *
	 * @param state 订单状态
	 * @param criteriaState 查询状态
	 * @param tenantId 租户ID
	 * @param branchCode 仓库编码
	 * @param orderIds 订单集合
	 * @param operatorId 操作ID
	 * @param arrivedTime 到货时间
	 */
	public void updateStockInOrderState(@Param("state") Integer state, @Param("criteriaState") Integer criteriaState,
			@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("orderIds") List<Integer> orderIds,
			@Param("operatorId") Integer operatorId, @Param("arrivedTime") Date arrivedTime);

}
