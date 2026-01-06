/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 运单信息审核Dao接口
 *
 * @author Lance.Lin
 */
public interface IWayBillAuditDao extends ITbmsMarker {
	/**
	 * 运单信息查询
	 *
	 * @param waybill 对象参数的传入
	 * @return List<WayBill> 返回一个集合
	 */
	public List<WayBill> findWayBill(WayBill waybill) throws SQLException;

	/**
	 * 根据租户ID、运单编号以及审核状态更新
	 *
	 * @param waybill
	 */
	public void update(WayBill waybill);

	/**
	 * 根据租户ID及运单号删除
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 */
	public void delete(@Param(value = "tenantId") Integer tenantId, @Param(value = "wayBillNo") String wayBillNo) throws SQLException;

	/**
	 * 子单打印查询
	 *
	 * @param waybill 对象参数的传入
	 * @return List<WayBill> 返回一个集合
	 */
	public List<WayBill> findChildBills(WayBill waybill) throws SQLException;
}
