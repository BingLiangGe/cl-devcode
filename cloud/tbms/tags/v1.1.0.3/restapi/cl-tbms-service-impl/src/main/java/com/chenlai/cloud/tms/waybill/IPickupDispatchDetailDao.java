/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 接货派车明细Dao
 *
 * @auther Lance.Lin
 */
public interface IPickupDispatchDetailDao extends ITbmsMarker {
	/**
	 * 添加派车明细
	 *
	 * @param pickupDispatchDetail
	 * @return 返回受影响的行数
	 */
	public Integer insertPickupDispatchDetail(PickupDispatchDetail pickupDispatchDetail) throws SQLException;

	/**
	 * 根据出车编号查询接货派车明细表
	 *
	 * @param pickupDispatchDetail 接货派车明细对象参数的传入
	 * @return
	 */
	public List<PickupDispatchDetail> findDispatchNo(PickupDispatchDetail pickupDispatchDetail) throws SQLException;

	/**
	 * 根据租户ID、出车编号删除对应的派车明细记录
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @return 返回受影响的行数
	 */
	public Integer deletePickupDispatchDetail(@Param(value = "tenantId") Integer tenantId, @Param(value = "dispatchNo") String dispatchNo)
			throws SQLException;

	/**
	 * 根据租户ID、出车编号查询派车明细列表
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @return 返回实体对象列表
	 */
	public List<PickupDispatchDetail> findPickupDispatchDetail(@Param(value = "tenantId") Integer tenantId,
			@Param(value = "dispatchNo") String dispatchNo) throws SQLException;
}
