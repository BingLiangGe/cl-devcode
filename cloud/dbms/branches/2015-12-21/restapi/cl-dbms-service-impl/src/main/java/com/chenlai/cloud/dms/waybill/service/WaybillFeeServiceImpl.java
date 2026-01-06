/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.waybill.dao.IWaybillFeeDao;
import com.chenlai.cloud.dms.waybill.entity.WaybillFee;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 运单费用
 * 
 * @author lance.lin
 */
@Service("waybillFeeService")
public class WaybillFeeServiceImpl implements IWaybillFeeService {

	@Autowired
	private IWaybillFeeDao waybillFeeDao;

	@Override
	public List<WaybillFee> findWaybillFeeByWaybillNo(Integer tenantId, String waybillNo) {
		return waybillFeeDao.findWaybillFeeByWaybillNo(tenantId, waybillNo);
	}

	@Override
	public List<IDynamicEntity> findWaybillFeeByNo(Map<String, Object> param) {
		return waybillFeeDao.findWaybillFeeByNo(param);
	}

	@Override
	public boolean saveWayBillFee(List<Map<String, Object>> mapList) {
		Map<String, Object> paramMap = new HashMap<String, Object>();

		for (Map<String, Object> map : mapList) {
			paramMap.put("orderNo", map.get("orderNo"));
			paramMap.put("tenantId", map.get("tenantId"));
		}
		List<IDynamicEntity> wayBillFee = findWaybillFeeByNo(paramMap);
		if (wayBillFee.size() > 0) {
			waybillFeeDao.deleteWayBillFee(paramMap);
			for (Map<String, Object> map : mapList) {
				waybillFeeDao.saveWayBillFee(map);
			}
		} else {
			for (Map<String, Object> map : mapList) {
				waybillFeeDao.saveWayBillFee(map);
			}
		}
		return true;
	}
}
