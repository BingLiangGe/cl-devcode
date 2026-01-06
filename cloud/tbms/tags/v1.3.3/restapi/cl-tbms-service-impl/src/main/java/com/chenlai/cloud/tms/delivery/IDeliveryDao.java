/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.delivery;

import java.util.List;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 送货DAO层
 *
 * @author jerry.chen
 */
public interface IDeliveryDao extends ITbmsMarker {

	/**
	 * 新增送货登记信息
	 *
	 * @param delivery - 送货信息实体
	 */
	public void addDelivery(Delivery delivery);

	/**
	 * 查找送货登记信息
	 *
	 * @param delivery - 送货信息实体
	 * @return List<Delivery>
	 */
	public List<Delivery> findDelivery(Delivery delivery);

	/**
	 * 修改送货登记信息
	 *
	 * @param delivery - 送货信息实体
	 */
	public void updateDelivery(Delivery delivery);
}
