/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pdascan;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * pda签收实现类
 * 
 * @author Summer.Wu
 */
@Service("ttPdaSignScanService")
public class TtPdaSignScanServiceImpl implements ITtPdaSignScanService {
	@Autowired
	private ITtPdaSignScanDao ttPdaSignScanDao;

	@Override
	public void insertPdaSignScan(TtPdaSignScan ttPdaSignScan) {
		ttPdaSignScanDao.insertPdaSignScan(ttPdaSignScan);
	}

	@Override
	public void saveSignBills(List<TtPdaSignScan> bills) {
		ttPdaSignScanDao.saveSignBills(bills);
	}

}
