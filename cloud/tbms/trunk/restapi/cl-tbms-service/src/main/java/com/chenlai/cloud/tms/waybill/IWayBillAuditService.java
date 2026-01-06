/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.List;

import com.chenlai.cloud.tms.stock.Stock;

/**
 * 运单信息审核Service接口
 *
 * @author Lance.Lin
 */
public interface IWayBillAuditService {
	/**
	 * 运单信息审核查询
	 *
	 * @param waybill 对象参数的传入
	 * @return List<WayBill> 返回一个集合
	 */
	public List<WayBill> findWayBill(WayBill waybill, Stock stock) throws SQLException;

	/**
	 * 根据租户ID及运单编号删除运单记录
	 *
	 * @param tenantId 租户ID
	 * @param waybillNo 运单编号
	 * @param branchCode 登录网点
	 * @return
	 */
	public void delete(String userCode, Integer userId, Integer tenantId, String waybillNo, String branchCode) throws SQLException;

	/**
	 * 根据租户ID、运单编号以及审核状态更新
	 *
	 * @param wayBillList
	 */
	public List<WayBill> audit(List<WayBill> wayBills) throws SQLException;
}
