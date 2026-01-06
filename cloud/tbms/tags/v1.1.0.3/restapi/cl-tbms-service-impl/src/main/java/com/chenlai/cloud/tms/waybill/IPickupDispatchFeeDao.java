/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 接货派车费用明细Dao
 *
 * @auther Lance.Lin
 */
public interface IPickupDispatchFeeDao extends ITbmsMarker {

	/**
	 * 添加派车费用
	 *
	 * @param pickupDispatchFee
	 * @return 返回受影响的行数
	 */
	public Integer insertPickupDispatchFee(PickupDispatchFee pickupDispatchFee) throws SQLException;

	/**
	 * 根据租户ID、出车编号删除对应的派车费用
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @return 返回受影响的行数
	 */
	public Integer deletePickupDispatchFee(@Param(value = "tenantId") Integer tenantId, @Param(value = "dispatchNo") String dispatchNo)
			throws SQLException;

	/**
	 * 根据租户ID、出车编号查询派车费用列表
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @return 返回实体对象列表
	 */
	public List<PickupDispatchFee> findPickupDispatchFee(@Param(value = "tenantId") Integer tenantId, @Param(value = "dispatchNo") String dispatchNo)
			throws SQLException;
}
