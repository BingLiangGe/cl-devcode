/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.transitbill.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.dms.transitbill.entity.TransitBill;
import com.chenlai.cloud.dtms.transitbill.dao.ITransitbillDao;
import com.chenlai.cloud.dtms.transitbill.entity.Transitbill;

/**
 * 到件、收件、发件扫描服务实现
 * 
 * @author gavinzhou
 */
@Service
public class TransitBillServiceImpl implements ITransitBillService {

	@Autowired
	private ITransitbillDao transitbillDao;

	@Autowired
	private com.chenlai.cloud.dms.transitbill.service.ITransitBillService dms_transitBillService;

	@Override
	public void saveTransitBills(Integer tenantId, List<Transitbill> transitbills) {
		if (tenantId != null && transitbills != null) {
			transitbillDao.saveTransitBills(tenantId, transitbills);
		}
	}

	@Override
	public List<Transitbill> findTransitBills(Integer tenantId) {
		List<Transitbill> resultList = new ArrayList<Transitbill>();
		if (tenantId != null) {
			resultList = transitbillDao.findTransitBills(tenantId);
		}
		return resultList;
	}

	@Override
	public void delTransitBillByIds(List<Integer> ids) {
		if (ids != null && !ids.isEmpty()) {
			transitbillDao.delTransitBillByIds(ids);
		}

	}

	@Override
	public void insertTransitBillHistory(List<Transitbill> transitbills) {
		if (transitbills != null && !transitbills.isEmpty()) {
			transitbillDao.insertTransitBillHistory(transitbills);
		}

	}

	@Override
	public void synDataAndUpLocalData(List<Transitbill> transitbills) {
		String transitBills = JSON.toJSONString(transitbills);
		List<TransitBill> dms_transitbills = JSON.parseArray(transitBills, com.chenlai.cloud.dms.transitbill.entity.TransitBill.class);
		boolean result = dms_transitBillService.insertTransitBillForList(dms_transitbills);
		if (result) {
			List<Integer> transitBillIds = new ArrayList<Integer>();
			for (int i = 0; i < transitbills.size(); i++) {
				transitBillIds.add(transitbills.get(i).getTransitbillId());
			}
			// 删除本次同步数据，并且把删除的数据写入历史表中
			delTransitBillByIds(transitBillIds);
			insertTransitBillHistory(transitbills);
		}
	}

}
