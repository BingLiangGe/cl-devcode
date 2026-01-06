/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.sign;

import java.util.List;

/**
 * 货物签收 - 方式：自提,派送
 *
 * @author jerry.chen
 */
public interface ISignService {

	/**
	 * 查找签收信息
	 *
	 * @param sign - 签收实体
	 *
	 * @return List<Sign>
	 */
	public List<Sign> findSign(Sign sign);

	/**
	 * 保存签收信息
	 *
	 * @param sign - 签收实体
	 */
	public void saveSign(Sign sign);

	/**
	 *
	 * 查询Sign对象通过wayBillNo
	 *
	 * @param tenantId
	 * @param wayBillNo
	 * @return
	 */
	public Sign findSignByWaybillNo(Integer tenantId, String wayBillNo);

}
