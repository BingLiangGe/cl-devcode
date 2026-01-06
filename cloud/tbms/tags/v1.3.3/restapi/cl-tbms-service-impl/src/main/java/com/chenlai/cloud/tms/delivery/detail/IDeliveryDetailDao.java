/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.delivery.detail;

import java.util.List;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 送货明细DAO
 *
 * @author jerry.chen
 */
public interface IDeliveryDetailDao extends ITbmsMarker {

	/**
	 * 新增送货明细信息
	 *
	 * @param deliveryDetail - 送货明细实体
	 */
	public void addDeliveryDetail(DeliveryDetail deliveryDetail);

	/**
	 * 查找送货明细
	 *
	 * @param deliveryDetail - 送货明细实体
	 * @return List<DeliveryDetail>
	 */
	public List<DeliveryDetail> find(DeliveryDetail deliveryDetail);

	/**
	 * 依据组合主键删除送货明细
	 *
	 * @param deliveryDetail - 送货明细实体
	 */
	public void deleteDeliveryDetail(DeliveryDetail deliveryDetail);

	/**
	 * 查找送货明细货物信息
	 *
	 * @param deliveryDetail - 送货明细实体
	 * @return List<DeliveryDetail>
	 */
	public List<DeliveryDetail> findDeliveryGoods(DeliveryDetail deliveryDetail);
}
