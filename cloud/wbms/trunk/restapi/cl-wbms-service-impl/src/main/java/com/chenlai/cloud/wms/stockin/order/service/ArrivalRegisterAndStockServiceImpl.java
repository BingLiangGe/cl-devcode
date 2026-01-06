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
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail.StockDetailState;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stockin.order.dao.IArrivalRegistrationDao;
import com.chenlai.cloud.wms.stockin.order.entity.ArrivalRegistration;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder.InOrderState;

/**
 * 货物登记状态与货物状态保存服务实现类
 *
 * @author abin.ge
 */
@Service("arrivalRegisterAndStockService")
public class ArrivalRegisterAndStockServiceImpl implements IArrivalRegisterAndStockService {

	@Autowired
	private IArrivalRegistrationDao arrivalRegistrationDao;

	@Autowired
	private IStockDetailService stockDetailService;

	@Autowired
	private IStockInOrderService stockInOrderService;

	@Override
	public List<ArrivalRegistration> findArrivalRegistration(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap) {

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
		return arrivalRegistrationDao.findArrivalRegistration(tenantId, branchCode, customerId, startTime, endTime, state, orderCodes);
	}

	@Override
	public void updateArrivalAndStockState(Integer tenantId, Integer operatorId, String branchCode, Date arrivedTime, List<Integer> orderIds) {
		// 到货登记(将"确认"状态更新为"到货"状态,并修改时间为当前时间)
		stockInOrderService.updateStockInOrderStateAndArrivedTime(InOrderState.AOG.getValue(), null, tenantId, branchCode, orderIds, operatorId,
				arrivedTime);
		// 将货物明细当中的状态变成"到货状态"
		stockDetailService.updateStockDetailState(StockDetailState.ARRIVE.getValue(), null, tenantId, branchCode, orderIds, null);
	}

	@Override
	public void updateStockInOrderState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds,
			Integer operatorId, Date arrivedTime) {
		// 将订单状态变为“确认” 并将arrivedTime 置为null;
		arrivalRegistrationDao.updateStockInOrderState(state, criteriaState, tenantId, branchCode, orderIds, operatorId, arrivedTime);
	}
}
