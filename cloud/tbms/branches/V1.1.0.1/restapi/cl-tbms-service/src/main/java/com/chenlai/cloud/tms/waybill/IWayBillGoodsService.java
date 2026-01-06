/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;

/**
 * 运单货物明细服务接口
 *
 * @author Summer.Wu
 */
public interface IWayBillGoodsService {

	/**
	 * 查询运单货物明细
	 *
	 * @param waybillno 运单编号作为参数
	 * @return WayBillGoods 运单货物明细
	 */
	public List<WayBillGoods> findByWaybillno(WayBillGoods waybillgoods);
}
