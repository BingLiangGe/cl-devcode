/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 运单货物明细服务实现类
 * 
 * @author Summer.Wu
 */
@Service("wayBillGoodsService")
public class WayBillGoodsServiceImpl implements IWayBillGoodsService {

	@Autowired
	private IWayBillGoodsDao wayBillGoodsDao;

	@Override
	public List<WayBillGoods> findByWaybillno(WayBillGoods waybillgoods) {
		return wayBillGoodsDao.findByWaybillno(waybillgoods);
	}

	@Override
	public List<WayBillGoods> findGoodsNameByWaybillNo(Integer tenantId, List<String> wayBillNos) {
		return wayBillGoodsDao.findGoodsNameByWaybillNo(tenantId, wayBillNos);
	}
}
