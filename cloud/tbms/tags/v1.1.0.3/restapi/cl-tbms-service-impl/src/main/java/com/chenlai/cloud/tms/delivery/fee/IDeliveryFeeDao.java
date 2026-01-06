/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.delivery.fee;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 送货费用明细DAO
 *
 * @author jerry.chen
 */
public interface IDeliveryFeeDao extends ITbmsMarker {

	/**
	 * 新增送货费用明细
	 *
	 * @param deliveryFee - 送货费用明细实体
	 */
	public void addDeliveryFee(DeliveryFee deliveryFee);

	/**
	 * 查找送货费用明细
	 *
	 * @param deliveryFee - 费用明细实体
	 * @return List<DeliveryFee>
	 */
	public List<DeliveryFee> find(DeliveryFee deliveryFee);

	/**
	 * 依据送货单号删除费用明细
	 *
	 * @param tenantId - 租户ID
	 * @param deliveryNo - 送货编号
	 */
	public void deleteDeliveryFeeByDeliveryNo(@Param("tenantId") Integer tenantId, @Param("deliveryNo") String deliveryNo);

	/**
	 * 查找送货车辆费用总和
	 *
	 * @param tenantId - 租户ID
	 * @param deliveryNo - 送货编号
	 *
	 * @return Double
	 */
	public Double findDeliveryFeeByDeliveryNo(@Param("tenantId") Integer tenantId, @Param("deliveryNo") String deliveryNo);
}
