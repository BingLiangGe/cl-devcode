/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.putaway.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail.StockDetailNgMark;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail.StockDetailState;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stock.stock.service.IStockService;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder.InOrderState;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderService;
import com.chenlai.cloud.wms.stockin.putaway.dao.IPutawayDao;
import com.chenlai.cloud.wms.stockin.putaway.entity.PutawayAffirm;
import com.chenlai.cloud.wms.stockin.putaway.entity.PutawayAffirmGoods;

/**
 * 上架服务实现层
 * 
 * @author infi.wang
 */
@Service("putawayService")
public class PutawayServiceImpl implements IPutawayService {

	@Autowired
	private IPutawayDao putawayDao;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IStockDetailService stockDetailService;

	@Autowired
	private IStockInOrderService stockInOrderService;

	@SuppressWarnings("unchecked")
	@Override
	public List<PutawayAffirm> findPutawayAffirmFromStockInOrder(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap) {
		Integer customerId = null;
		Date orderDateStart = null;
		Date orderDateEnd = null;
		List<String> orderCodes = new ArrayList<String>();
		Integer state = 0;
		if (simpleCriteriaMap != null) {
			if (simpleCriteriaMap.get("customerId") != null) {
				customerId = NumberUtils.toInt(simpleCriteriaMap.get("customerId").toString());
			}
			if (simpleCriteriaMap.get("orderDate") != null) {
				List<String> orderDates = (List<String>) simpleCriteriaMap.get("orderDate");
				if (orderDates != null && orderDates.size() > 0) {
					orderDateStart = DateUtil.parseISODate(orderDates.get(0));
					if (orderDates.size() > 1) {
						orderDateEnd = DateUtil.parseISODate(orderDates.get(1));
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
		return putawayDao.findPutawayAffirmFromStockInOrder(tenantId, branchCode, customerId, orderDateStart, orderDateEnd, orderCodes, state);
	}

	@Override
	public List<PutawayAffirmGoods> findStockDetailGoodsByOrderId(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap) {
		Integer orderId = null;
		if (simpleCriteriaMap != null) {
			if (simpleCriteriaMap.get("orderId") != null) {
				orderId = NumberUtils.toInt(simpleCriteriaMap.get("orderId").toString());
			}
		}
		return putawayDao.findStockDetailGoodsByOrderId(tenantId, branchCode, orderId);
	}

	@Override
	public void savePutawayAffirm(Integer tenantId, String branchCode, List<Integer> orderIds, Integer operatorId) {
		// 1.修改入库订单状态；确认后，从【入库中】修改为【完成】
		stockInOrderService.updateStockInOrderState(InOrderState.COMPLETE.getValue(), InOrderState.WAREHOUSING.getValue(), tenantId, branchCode,
				orderIds, operatorId, new Date());

		// 2.修改货物状态
		// 需求确定：合格货物状态由【到货】的变为【可用库存】。// 不合格货物状态不用改变，还是【到货】
		stockDetailService.updateStockDetailState(StockDetailState.AVAILABLE.getValue(), null, tenantId, branchCode, orderIds,
				StockDetailNgMark.QUALIFIED.getValue());

	}
}
