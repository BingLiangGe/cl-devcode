/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.signbill.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.dtms.signbill.dao.ISignbillDao;
import com.chenlai.cloud.dtms.signbill.entity.PdaSignBill;

/**
 * 签收扫描业务实现
 * 
 * @author arvin.yang
 */
@Service
public class SignBillServiceImpl implements ISignBillService {

	@Autowired
	private ISignbillDao signbillDao;

	@Autowired
	private com.chenlai.cloud.dms.signbill.service.ISignBillService dms_signbillService;

	@Override
	public void saveSignBills(Integer tenantId, List<PdaSignBill> signbills) {
		if (tenantId != null && signbills != null) {
			signbillDao.saveSignBills(tenantId, signbills);
		}
	}

	@Override
	public List<PdaSignBill> findSignbills(Integer tenantId) {
		List<PdaSignBill> resultList = new ArrayList<PdaSignBill>();
		if (tenantId != null) {
			resultList = signbillDao.findSignbills(tenantId);
		}
		return resultList;
	}

	@Override
	public void synDataToDms(List<PdaSignBill> signbills) {
		// 把dtms的vo转成dbms的vo，通过转换json来实现
		String signbillsJson = JSON.toJSONString(signbills);
		List<SignBill> dbms_signbills = JSON.parseArray(signbillsJson, com.chenlai.cloud.dms.signbill.entity.SignBill.class);
		boolean result = dms_signbillService.addSignBills(dbms_signbills);
		if (result) {
			List<Integer> delSignbillIds = new ArrayList<Integer>();
			for (int i = 0; i < signbills.size(); i++) {
				PdaSignBill pdaSignBill = signbills.get(i);
				delSignbillIds.add(pdaSignBill.getSignbillId());
			}
			// 更新本地dtms数据
			signbillDao.delSignbillByIds(delSignbillIds);
			signbillDao.addSignbillHistory(signbills);
		}
	}
}
