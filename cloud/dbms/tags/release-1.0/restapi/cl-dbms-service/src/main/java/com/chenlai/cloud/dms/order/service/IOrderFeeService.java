/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.dms.order.entity.OrderFee;
import com.chenlai.cloud.dms.order.entity.OrderFeeExtended;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 订单费用
 * 
 * @author swing.luo
 */
public interface IOrderFeeService {

	/**
	 * 
	 * 获取订单费用明细
	 *
	 * @param tenantId
	 * @param orderNo
	 * @return
	 */
	public List<OrderFee> getOrderFeeByOrderNo(Integer tenantId, String orderNo);

	/**
	 * 查询订单其他费用
	 *
	 * @param tenantId 租户id
	 * @param senderCustomerId 寄件客户id
	 * @param startOrderTime 开始时间（查询条件）
	 * @param endOrderTime 结束时间（查询条件）
	 * @author infi.wang 2015-09-08
	 * @return 订单费用数据
	 */
	public List<OrderFeeExtended> findOrderFee(Integer tenantId, Integer senderCustomerId, Date startOrderTime, Date endOrderTime);

	/**
	 * 查询订单其他费用(根据单号)
	 * 
	 * @param param 租户id
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrderFeeByNo(Map<String, Object> param);
}
