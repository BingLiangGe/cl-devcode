/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.wms.stockin.order.dao.IStorageInOrderAuditDao;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder.InOrderState;

/**
 * 入库订单审核服务实现类
 * 
 * @author abin.ge
 */
@Service("storageInOrderAuditService")
public class StorageInOrderAuditServiceImpl implements IStorageInOrderAuditService {

	@Autowired
	private IStorageInOrderAuditDao storageInOrderAuditDao;

	@Override
	public void updateConfirmState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds) {
		storageInOrderAuditDao.updateStockInOrderState(state, criteriaState, tenantId, branchCode, orderIds);
	}

	@Override
	public void updateConfirmState(Integer tenantId, String branchCode, List<Integer> orderIds) {
		updateConfirmState(InOrderState.CONFIRM.getValue(), InOrderState.PLACE_AN_ORDER.getValue(), tenantId, branchCode, orderIds);
	}

	@Override
	public void updateModifiedState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds) {
		storageInOrderAuditDao.updateStockInOrderState(state, criteriaState, tenantId, branchCode, orderIds);
	}

	@Override
	public void updateModifiedState(Integer tenantId, String branchCode, List<Integer> orderIds) {
		updateModifiedState(InOrderState.PLACE_AN_ORDER.getValue(), InOrderState.CONFIRM.getValue(), tenantId, branchCode, orderIds);
	}

	@Override
	public List<StockInOrder> findStorageInOrderAudit(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap) {
		Integer customerId = null;
		Date startTime = null;
		Date endTime = null;
		Integer state = null;

		List<String> orderCodes = new ArrayList<String>();
		if (simpleCriteriaMap != null) {
			customerId = (Integer) simpleCriteriaMap.get("customerId");
			if (customerId != null) {
				customerId = NumberUtils.toInt(simpleCriteriaMap.get("customerId").toString());
			}
			if (simpleCriteriaMap.get("orderDate") != null) {
				List<String> orderDates = (List<String>) simpleCriteriaMap.get("orderDate");
				if (orderDates != null && orderDates.size() > 0) {
					startTime = DateUtil.parseISODate(orderDates.get(0));
					if (orderDates.size() > 1) {
						endTime = DateUtil.parseISODate(orderDates.get(1));
					}
				}
			}
			if (simpleCriteriaMap.get("orderCode") != null) {
				String orderCodeStr = (String) simpleCriteriaMap.get("orderCode");
				String[] orderCodeArray = orderCodeStr.split("\n");
				int codeSize = orderCodeArray.length;
				for (int i = 0; i < codeSize; i++) {
					orderCodes.add(orderCodeArray[i].trim());
				}
			}
			if (simpleCriteriaMap.get("state") != null) {
				state = NumberUtils.toInt(simpleCriteriaMap.get("state").toString());
			}
		}
		return storageInOrderAuditDao.findStorageInOrderAudit(tenantId, branchCode, customerId, startTime, endTime, state, orderCodes);
	}
}
