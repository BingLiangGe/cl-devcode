/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockin;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.wms.stockin.stockin.service.IStockInConfirmService;
import com.chenlai.cloud.wms.stockin.stockup.entity.Stockup;

/**
 *
 * 上架确认清单Controller层
 *
 * @author abin.ge
 */
@RestController
@RequestMapping("stockinconfirm")
public class StockInConfirmController {
	@Autowired
	private IStockInConfirmService stockInConfirmService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	/**
	 *
	 * 生成入库单查询
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/detail/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findStockInConfirmDetail(@RequestBody DynamicEntity entity) {

		Map<String, Object> simpleCriteria = entity.getValue("simpleCriteria");
		Map<String, Object> params = new HashMap<String, Object>(); // 用于存放查询的map
		if (simpleCriteria != null) {
			if (simpleCriteria.get("orderCode") != null) {
				params.put("orderCode", simpleCriteria.get("orderCode"));
			}
			@SuppressWarnings("unchecked")
			List<String> etd = (List<String>) simpleCriteria.get("orderDate");
			if (etd != null && etd.size() > 0) {
				String start = etd.get(0);
				if (StringUtils.isNotEmpty(start)) {
					params.put("startTime", DateUtil.parseISODate(start));
				}
				if (etd.size() > 1) {
					String end = etd.get(1);
					if (StringUtils.isNotEmpty(end)) {
						params.put("endTime", DateUtil.parseISODate(end));
					}
				}
				Integer customerId = (Integer) simpleCriteria.get("customerId");
				if (customerId != null) {
					params.put("customerId", simpleCriteria.get("customerId"));
				}

				Integer sales = (Integer) simpleCriteria.get("sales");
				if (sales != null) {
					params.put("sales", simpleCriteria.get("sales"));
				}
			}
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		params.put("tenantId", userSession.getTenantId()); // 租户id
		params.put("branchCode", userSession.getBranchCode()); // 网点编号
		return stockInConfirmService.findStockInConfirmDetail(params);
	}

	;

	/**
	 * 生成入库单明细数据
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/builder", method = RequestMethod.POST)
	public DynamicExchangeEntity generateWarehouseBills(@RequestBody DynamicEntity entity) {
		Map<String, Object> simpleCriteria = entity.getValue("simpleCriteria");
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Stockup stockUp = new Stockup();
		stockUp.setStockupCode(generateOrderNo(tenantId));
		Integer oderId = (Integer) simpleCriteria.get("orderId");
		DynamicExchangeEntity resultentity = stockInConfirmService.findById(tenantId, oderId);
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("stockupCode", generateOrderNo(tenantId));
		resultentity.setExtraInfo(resultMap);
		return resultentity;
	}

	/**
	 * 生成入库单号
	 *
	 * @param tenantId
	 * @return
	 */
	private String generateOrderNo(Integer tenantId) {
		DynamicEntity entity = new DynamicEntity();
		entity.setValue("systemDate", new Date());
		String boCode = "in_stockup", fieldCode = "stockupcode";
		return sequenceRuleService.generateSeqRuleNumber(tenantId, boCode, fieldCode, entity);
	}
}
