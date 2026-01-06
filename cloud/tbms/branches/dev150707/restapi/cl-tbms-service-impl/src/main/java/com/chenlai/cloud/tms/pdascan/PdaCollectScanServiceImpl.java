/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pdascan;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * pda揽件实现类
 * 
 * @author jerry.chen
 */
@Service("pdaCollectScanService")
public class PdaCollectScanServiceImpl implements IPdaCollectScanService {

	@Autowired
	private IPdaCollectScanDao pdaCollectScanDao;

	@Override
	public void saveCollectBill(List<PdaCollectScan> collectBills) {
		pdaCollectScanDao.saveCollectBill(collectBills);
	}

	@Override
	public List<PdaCollectScan> findPdaCollectScan(Integer tenantId, String billCode, List<String> branchCodeList) {
		return pdaCollectScanDao.findPdaCollectScan(tenantId, billCode, branchCodeList);
	}

}
