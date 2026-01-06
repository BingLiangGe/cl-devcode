/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 接货派车明细实现类
 * 
 * @author Lance.Lin
 */
@Service("pickupDispatchDetailService")
public class PickupDispatchDetailServiceImpl implements IPickupDispatchDetailService {

	@Autowired
	private IPickupDispatchDetailDao pickupDispatchDetailDao;

	@Autowired
	private IWayBillService wayBillService;

	@Override
	public List<WayBill> findDispatchNo(PickupDispatchDetail pickupDispatchDetail) throws Exception {
		List<PickupDispatchDetail> findDispatchNo = pickupDispatchDetailDao.findDispatchNo(pickupDispatchDetail);
		List<WayBill> wayBill = null;
		// 存储运单信息的数组
		List<WayBill> waybills = new ArrayList<WayBill>();
		for (PickupDispatchDetail pdd : findDispatchNo) {
			// 根据单据编号查询运单表（单据编号在运单信息中对应的是运单号）
			wayBill = wayBillService.findWayBillNo(pdd.getTenantId(), pdd.getBindOrderNo());
			for (WayBill wb : wayBill) {
				waybills.add(wb);
			}
		}
		return waybills;
	}

	@Override
	public Integer insertPickupDispatchDetail(PickupDispatchDetail pickupDispatchDetail) throws Exception {
		return pickupDispatchDetailDao.insertPickupDispatchDetail(pickupDispatchDetail);
	}

	@Override
	public Integer deletePickupDispatchDetail(Integer tenantId, String dispatchNo) throws Exception {
		return pickupDispatchDetailDao.deletePickupDispatchDetail(tenantId, dispatchNo);
	}

	@Override
	public List<PickupDispatchDetail> findPickupDispatchDetail(Integer tenantId, String dispatchNo) throws Exception {
		return pickupDispatchDetailDao.findPickupDispatchDetail(tenantId, dispatchNo);
	}
}
