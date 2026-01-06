/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.waybill.dao.IWaybillChildbillDao;
import com.chenlai.cloud.dms.waybill.entity.WaybillChildbill;

/**
 * 子单号实现类
 * 
 * @author swing.luo
 */
@Service("waybillChildbillService")
public class WaybillChildbillServiceImpl implements IWaybillChildbillService {

	@Autowired
	private IWaybillChildbillDao waybillChildbillDao;

	@Override
	public void saveList(List<WaybillChildbill> childbills) {
		waybillChildbillDao.saveList(childbills);
	}

	@Override
	public List<String> queryInCodes(Integer tenantId, List<WaybillChildbill> childbills) {
		return waybillChildbillDao.queryInCodes(tenantId, childbills);
	}

}
