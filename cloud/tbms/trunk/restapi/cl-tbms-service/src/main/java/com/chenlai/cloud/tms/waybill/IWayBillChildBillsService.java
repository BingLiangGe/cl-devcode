/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.List;

/**
 * 子单打印Service接口
 *
 * @author Lance.Lin
 */
public interface IWayBillChildBillsService {
	/**
	 * 子单打印查询
	 *
	 * @param waybill 对象参数的传入
	 * @return List<WayBill> 返回一个集合
	 */
	public List<WayBill> findChildBills(WayBill waybill) throws SQLException;

	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param billDetailId 货物明细ID，新增时填-1
	 * @param childBillNos 子单号列表
	 * @return true:子单号重复 false:子单号不重复
	 */
	public boolean findWayBillChildBillsCount(Integer tenantId, Integer billDetailId, List<String> childBillNos);

	/**
	 * 删除某一货物明细的子单号
	 *
	 * @param tenantId 租户ID
	 * @param billDetailId 货物明细ID
	 * @return
	 */
	public boolean deleteWayBillChildBills(Integer tenantId, Integer billDetailId);

	/**
	 * 新增子单号
	 *
	 * @param childBillList 子单号数据集
	 * @return 受影响的行数
	 */
	public Integer addWayBillChildBills(List<WayBillChildBills> childBillList);
}
