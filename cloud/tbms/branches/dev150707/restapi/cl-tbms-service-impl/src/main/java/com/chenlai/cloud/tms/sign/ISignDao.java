/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.sign;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 货物签收DAO接口
 *
 * @author jerry.chen
 */
public interface ISignDao extends ITbmsMarker {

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
	public Sign findSignByWaybillNo(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo);

}
