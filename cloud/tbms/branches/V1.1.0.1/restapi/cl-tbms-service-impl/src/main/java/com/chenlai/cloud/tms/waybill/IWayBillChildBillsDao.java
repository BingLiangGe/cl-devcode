/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 子单明细Dao
 *
 * @author Terry.Zhong
 */
public interface IWayBillChildBillsDao extends ITbmsMarker {
	/**
	 * 判断字段值是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param billDetailId 货物明细ID，新增时填-1
	 * @param childBillNos 子单号列表
	 * @return 满足条件的记录数
	 */
	public Integer findWayBillChildBillsCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "billDetailId") Integer billDetailId,
			@Param(value = "childBillNos") List<String> childBillNos);

	/**
	 * 删除某一货物明细的子单号
	 *
	 * @param tenantId 租户ID
	 * @param billDetailId 货物明细ID
	 * @return 受影响的记录行数
	 */
	public Integer deleteWayBillChildBills(@Param(value = "tenantId") Integer tenantId, @Param(value = "billDetailId") Integer billDetailId);

	/**
	 * 新增子单号
	 *
	 * @param childBillList 子单号数据集
	 * @return 受影响的行数
	 */
	public Integer addWayBillChildBills(@Param(value = "childBillList") List<WayBillChildBills> childBillList);
}
