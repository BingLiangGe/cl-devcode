/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pdascan;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * pda扫描实现类
 * 
 * @author Summer.Wu
 */
@Service("ttPdaBillScanService")
public class TtPdaBillScanServiceImpl implements ITtPdaBillScanService {

	@Autowired
	private ITtPdaBillScanDao ttPdaBillScanDao;

	@Override
	public void insertPdaBillScan(TtPdaBillScan ttPdaBillScan) {
		ttPdaBillScanDao.insertPdaBillScan(ttPdaBillScan);
	}

	@Override
	public void saveTransitBills(List<TtPdaBillScan> transitBills) {
		ttPdaBillScanDao.saveTransitBills(transitBills);
	}

	@Override
	public List<TtPdaBillScan> findBillScanByCondition(int tenantId, String branchCode, String truckNo, String scanType) {
		return ttPdaBillScanDao.findBillScanByCondition(tenantId, branchCode, truckNo, scanType);
	}

	@Override
	public int comfirmWaybillSign(Integer tenantId, String waybillNo) {
		return ttPdaBillScanDao.comfirmWaybillSign(tenantId, waybillNo);
	}

	@Override
	public Integer findTroubleType(Integer tenantId, String troubleTypeCode) {
		return ttPdaBillScanDao.findTroubleType(tenantId, troubleTypeCode);
	}

	@Override
	public String findWaybillReceiverBranch(Integer tenantId, String waybillNo) {
		return ttPdaBillScanDao.findWaybillReceiverBranch(tenantId, waybillNo);
	}

}
