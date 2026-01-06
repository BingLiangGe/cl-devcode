/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.dms.transitbill;

import java.util.Date;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.chenlai.cloud.dms.transitbill.entity.TransitBill;
import com.chenlai.cloud.dms.transitbill.service.ITransitBillService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 扫描管理控制层
 *
 * @author Infi.wang
 */
@RestController
@RequestMapping("/transitbill")
public class TransitBillController {
	private static Logger logger = LoggerFactory.getLogger(TransitBillController.class);

	@Autowired
	private ITransitBillService transitBillService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 * 
	 * 查询签收数据
	 *
	 * @param condition 查询条件
	 * @return 返回扫描数据
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/detail/find", method = RequestMethod.POST)
	public StaticExchangeEntity findTransitBillDetail(@RequestBody StaticExchangeEntity condition) {
		// 查询条件不能为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d1050");
			condition.setErrorMessage(MessageHelper.getMessage("d1050"));
			return condition;
		}
		// ['orderNo', 'customerId', 'branchCode', 'signExplanationId', 'createDate']
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Date scanStartDate = null;
		Date scanEndDate = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		String customerCode = (String) simpleCriteMap.get("customerCode");

		Object scanDateObj = simpleCriteMap.get("scanDate");
		if (scanDateObj != null) {
			List<String> scanDates = (List<String>) scanDateObj;
			if (scanDates != null && scanDates.size() > 0) {
				scanStartDate = DateUtil.parseISODate(scanDates.get(0));
				if (scanDates.size() > 1) {
					scanEndDate = DateUtil.parseISODate(scanDates.get(1));
				}
			}
		}
		// 3. 查询扫描数据
		List<TransitBill> transitBills = transitBillService.findTransitBillDetail(tenantId, customerCode, scanStartDate, scanEndDate);
		condition.setMain(transitBills);
		return condition;
	}

	/**
	 * 
	 * 查询签收数据
	 *
	 * @param condition 查询条件
	 * @return 返回签收数据
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/detail/only/find", method = RequestMethod.POST)
	public StaticExchangeEntity findOnlyTransitBillDetail(@RequestBody StaticExchangeEntity condition) {
		// 查询条件不能为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d1050");
			condition.setErrorMessage(MessageHelper.getMessage("d1050"));
			return condition;
		}
		// ['orderNo', 'customerId', 'branchCode', 'signExplanationId', 'createDate']
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer senderCustomerId = null;
		String customerCode = "";
		Date scanStartDate = null;
		Date scanEndDate = null;
		Date orderStartTime = null;
		Date orderEndTime = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Object customerCodeObj =  simpleCriteMap.get("customerCode");
		if(customerCodeObj != null){
			customerCode = (String)customerCodeObj;
		}
		// 2015-9-28 hardy.cui发件客户id
		Object senderCustomerIdObj = simpleCriteMap.get("senderCustomerId");
		if (senderCustomerIdObj != null) {
			senderCustomerId = NumberUtils.toInt(senderCustomerIdObj.toString());
		}
		// 扫描时间
		Object scanDateObj = simpleCriteMap.get("scanDate");
		if (scanDateObj != null) {
			List<String> scanDates = (List<String>) scanDateObj;
			if (scanDates != null && scanDates.size() > 0) {
				scanStartDate = DateUtil.parseISODate(scanDates.get(0));
				if (scanDates.size() > 1) {
					scanEndDate = DateUtil.parseISODate(scanDates.get(1));
				}
			}
		}
		// 2015-9-28 hardy.cui订单时间
		Object createTimeObj = simpleCriteMap.get("createTime");
		if (createTimeObj != null) {
			List<String> createTimes = (List<String>) createTimeObj;
			if (createTimes != null && createTimes.size() > 0) {
				orderStartTime = DateUtil.parseISODate(createTimes.get(0));
				if (createTimes.size() > 1) {
					orderEndTime = DateUtil.parseISODate(createTimes.get(1));
				}
			}
		}
		// 3. 查询扫描数据
		List<TransitBill> transitBills = transitBillService.findOnlyTransitBillDetail(tenantId, senderCustomerId, customerCode, scanStartDate, scanEndDate, 
				orderStartTime,orderEndTime);
		condition.setMain(transitBills);
		return condition;
	}
}
