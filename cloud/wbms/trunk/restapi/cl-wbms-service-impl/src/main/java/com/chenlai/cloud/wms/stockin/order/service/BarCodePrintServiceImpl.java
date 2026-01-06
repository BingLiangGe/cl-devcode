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
import com.chenlai.cloud.wms.stockin.order.dao.IBarCodePrintDao;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;

/**
 * 条码打印服务实现类
 *
 * @author abin.ge
 */
@Service("barCodePrintService")
public class BarCodePrintServiceImpl implements IBarCodePrintService {

	@Autowired
	private IBarCodePrintDao barCodePrintDao;

	@Override
	public List<StockInOrder> findBarCodePrint(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap) {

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
				@SuppressWarnings("unchecked")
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
		return barCodePrintDao.findBarCodePrint(tenantId, branchCode, customerId, startTime, endTime, state, orderCodes);
	}

}
