/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 接货派车Dao
 *
 * @auther Lance.Lin
 */
public interface IPickupDispatchDao extends ITbmsMarker {

	/**
	 * 接货派车查询
	 *
	 * @param pickupDispatch 接货派车对象参数的传入
	 * @return
	 */
	public List<PickupDispatch> findPickupDispatch(PickupDispatch pickupDispatch) throws SQLException;;

	/**
	 * 添加派车信息
	 *
	 * @param pickupDispatch 派车实体对象
	 * @return 返回受影响的行数
	 */
	public Integer insertPickupDispatch(PickupDispatch pickupDispatch) throws SQLException;

	/**
	 * 更新派车信息
	 *
	 * @param pickupDispatch 派车实体对象
	 * @return 返回受影响的行数
	 */
	public Integer updatePickupDispatch(PickupDispatch pickupDispatch) throws SQLException;

	/**
	 * 根据租户ID、出车编号查询派车记录
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @return 返回实体对象
	 */
	public PickupDispatch findPickupDispatchByKey(@Param(value = "tenantId") Integer tenantId, @Param(value = "dispatchNo") String dispatchNo)
			throws SQLException;
}
