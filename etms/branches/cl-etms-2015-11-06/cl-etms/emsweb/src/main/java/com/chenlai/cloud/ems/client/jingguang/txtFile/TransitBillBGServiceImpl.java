package com.chenlai.cloud.ems.client.jingguang.txtFile;

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.transitbill.TransitBill;

/**
 * 扫描表接口服务实现类
 * 
 * @auther lance.lin
 */
@Service("transitBillBGService")
public class TransitBillBGServiceImpl implements ITransitBillBGService {

	@Autowired
	private ITransitBillBGDao ransitBillBGDao;

	@Override
	public List<TransitBill> findTransitBill(Integer tenantId) {
		return ransitBillBGDao.findTransitBill(tenantId);
	}

	@Override
	public void deleteTransitBill(Integer tenantId) {
		ransitBillBGDao.deleteTransitBill(tenantId);
	}

	@Override
	public void transitBillHistory(List<TransitBill> transitBills) {
		ransitBillBGDao.transitBillHistory(transitBills);
	}
}
