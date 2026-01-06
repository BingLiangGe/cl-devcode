/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;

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
}
