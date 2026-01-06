/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.order.service.IBarCodePrintService;

/**
 * 条码打印控制层
 *
 * @author abin.ge
 */
@RestController
@RequestMapping("/barcodeprint")
public class BarCodePrintController {

	@Autowired
	private IBarCodePrintService barCodePrintService;

	/**
	 *
	 * 查询需要打印的条码数据
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity findBarCode(@RequestBody StaticExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Map<String, Object> simpleCriteriaMap = entity == null ? null : entity.getSimpleCriteria();
		List<StockInOrder> arrivalRegistrations = barCodePrintService.findBarCodePrint(userSession.getTenantId(), userSession.getBranchCode(),
				simpleCriteriaMap);
		entity.setMain(arrivalRegistrations);
		return entity;
	}

}
