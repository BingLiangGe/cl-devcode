/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 运单货物明细Dao
 *
 * @author Lance.Lin
 */
public interface IWayBillGoodsDao extends ITbmsMarker {

	/**
	 * 查询运单货物明细
	 *
	 * @param waybillno 运单编号作为参数
	 * @return WayBillGoods 运单货物明细
	 */
	public List<WayBillGoods> findByWaybillno(WayBillGoods waybillgoods);

	/**
	 * 根据运单编号集合查询货物名称
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNos 运单编号集合
	 * @return
	 */
	public List<WayBillGoods> findGoodsNameByWaybillNo(@Param("tenantId") Integer tenantId, @Param("wayBillNos") List<String> wayBillNos);
}
