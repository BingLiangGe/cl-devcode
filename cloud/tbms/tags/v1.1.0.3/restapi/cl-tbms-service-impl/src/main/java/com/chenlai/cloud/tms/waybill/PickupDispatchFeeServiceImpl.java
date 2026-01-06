/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 接货派车费用明细实现类
 * 
 * @author Lance.Lin
 */
@Service("pickupDispatchFeeService")
public class PickupDispatchFeeServiceImpl implements IPickupDispatchFeeService {

	@Autowired
	private IPickupDispatchFeeDao pickupDispatchFeeDao;

	@Override
	public Integer insertPickupDispatchFee(PickupDispatchFee pickupDispatchFee) throws Exception {
		return pickupDispatchFeeDao.insertPickupDispatchFee(pickupDispatchFee);
	}

	@Override
	public Integer deletePickupDispatchFee(Integer tenantId, String dispatchNo) throws Exception {
		return pickupDispatchFeeDao.deletePickupDispatchFee(tenantId, dispatchNo);
	}

	@Override
	public List<PickupDispatchFee> findPickupDispatchFee(Integer tenantId, String dispatchNo) throws Exception {
		return pickupDispatchFeeDao.findPickupDispatchFee(tenantId, dispatchNo);
	}
}
