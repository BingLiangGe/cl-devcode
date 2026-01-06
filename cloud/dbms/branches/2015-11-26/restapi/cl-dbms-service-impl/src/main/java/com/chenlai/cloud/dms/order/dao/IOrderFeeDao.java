/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.order.entity.OrderFee;
import com.chenlai.cloud.dms.order.entity.OrderFeeExtended;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 订单其它费用
 * 
 * @author swing.luo
 */
public interface IOrderFeeDao extends IDbmsMarker {
	/**
	 * 
	 * 获取订单费用明细
	 *
	 * @param tenantId
	 * @param orderNo
	 * @return
	 */
	public List<OrderFee> getOrderFeeByOrderNo(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo);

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
	public List<OrderFeeExtended> findOrderFee(@Param("tenantId") Integer tenantId, @Param("senderCustomerId") Integer senderCustomerId,
			@Param("startOrderTime") Date startOrderTime, @Param("endOrderTime") Date endOrderTime);

	/**
	 * 保存订单信息
	 *
	 * @param map
	 * @return List<IDynamicEntity>
	 */
	public void saveOrderFee(Map<String, Object> entity);

	/**
	 * 查找订单费用信息
	 *
	 * @param map
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrderFeeByNo(Map<String, Object> param);

	/**
	 * 删除费用信息
	 *
	 * @param map
	 * @return List<IDynamicEntity>
	 */
	public void deleteorderFee(Map<String, Object> map);
}
