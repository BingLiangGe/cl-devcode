/*
ror * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.report;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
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

import com.chenlai.cloud.dms.report.service.ICustomerCostSumService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 客户费用统计
 * 
 * @author infi.wang
 */

@RestController
@RequestMapping("/report")
public class CustomerCostSumController {
	private Logger log = LoggerFactory.getLogger(CustomerCostSumController.class);

	@Autowired
	private ICustomerCostSumService customerCostSumService;

	@Autowired
	private IBranchService branchService;

	/**
	 * 
	 * 按客户查询客户费用统计数据.还要加网点过滤（本网点及其子网点）
	 *
	 * @param entity 动态实体对象，前台传值到后台，并把查询数据添加在该对象中传递给前台
	 * @author infi.wang 2015-09-07
	 * @return 客户费用数据
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/customer/cost/sum/query", method = RequestMethod.POST)
	public DynamicExchangeEntity findCustomerFeeSum(@RequestBody DynamicExchangeEntity entity) {
		// 查询条件不能为空
		if (entity == null || entity.getSimpleCriteria() == null) {
			entity.setErrorCode("d1050");
			entity.setErrorMessage(MessageHelper.getMessage("d1050"));
			return entity;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();
		Integer senderCustomerId = null;
		Date orderStartTime = null;
		Date orderEndTime = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = entity.getSimpleCriteria();
		Object senderCustomerIdObj = simpleCriteMap.get("senderCustomerId");
		if (senderCustomerIdObj != null) {
			senderCustomerId = NumberUtils.toInt(senderCustomerIdObj.toString());
		}

		Object orderTimeObj = simpleCriteMap.get("orderTime");
		if (orderTimeObj != null) {
			List<String> orderTimes = (List<String>) orderTimeObj;
			if (orderTimes != null && orderTimes.size() > 0) {
				orderStartTime = DateUtil.parseISODate(orderTimes.get(0));
				if (orderTimes.size() > 1) {
					orderEndTime = DateUtil.parseISODate(orderTimes.get(1));
				}
			}
		}
		// 3. 查询本网点已经子网点
		List<String> branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
		// 4. 查询客户费用统计数据
		List<HashMap<String, Object>> customerFeeSum = customerCostSumService.findCustomerFeeSum(tenantId, senderCustomerId, orderStartTime,
				orderEndTime, branchCodes);
		// 5. 把hashMap转成动态实体对象，传递给前台
		if (customerFeeSum != null && customerFeeSum.size() > 0) {
			List<IDynamicEntity> entities = new ArrayList<IDynamicEntity>();
			IDynamicEntity dynamicEntity = null;
			for (Map<String, Object> map : customerFeeSum) {
				dynamicEntity = new DynamicEntity();
				dynamicEntity.putAll(map);
				entities.add(dynamicEntity);
			}
			entity.setMain(entities);
		}
		return entity;
	}

	/**
	 * 
	 * 按时间客户费用统计数据
	 *
	 * @param entity 动态实体对象，前台传值到后台，并把查询数据添加在该对象中传递给前台
	 * @author infi.wang 2015-09-07
	 * @return 客户费用数据
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/customer/cost/sum/bydate/query", method = RequestMethod.POST)
	public DynamicExchangeEntity findCustomerFeeSumByDate(@RequestBody DynamicExchangeEntity entity) {
		// 查询条件不能为空
		if (entity == null || entity.getSimpleCriteria() == null) {
			entity.setErrorCode("d1050");
			entity.setErrorMessage(MessageHelper.getMessage("d1050"));
			return entity;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();
		Integer senderCustomerId = null;
		Date orderStartTime = null;
		Date orderEndTime = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = entity.getSimpleCriteria();
		Object senderCustomerIdObj = simpleCriteMap.get("senderCustomerId");
		if (senderCustomerIdObj != null) {
			senderCustomerId = NumberUtils.toInt(senderCustomerIdObj.toString());
		}

		Object orderTimeObj = simpleCriteMap.get("orderTime");
		if (orderTimeObj != null) {
			List<String> orderTimes = (List<String>) orderTimeObj;
			if (orderTimes != null && orderTimes.size() > 0) {
				orderStartTime = DateUtil.parseISODate(orderTimes.get(0));
				if (orderTimes.size() > 1) {
					orderEndTime = DateUtil.parseISODate(orderTimes.get(1));
				}
			}
		}
		// 3. 查询本网点已经子网点
		List<String> branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);

		// 4. 查询客户费用统计数据
		List<HashMap<String, Object>> customerFeeSum = customerCostSumService.findCustomerFeeSumByDate(tenantId, senderCustomerId, orderStartTime,
				orderEndTime, branchCodes);
		// 5. 把hashMap转成动态实体对象，传递给前台
		if (customerFeeSum != null && customerFeeSum.size() > 0) {
			List<IDynamicEntity> entities = new ArrayList<IDynamicEntity>();
			IDynamicEntity dynamicEntity = null;
			for (Map<String, Object> map : customerFeeSum) {
				dynamicEntity = new DynamicEntity();
				dynamicEntity.putAll(map);
				entities.add(dynamicEntity);
			}
			entity.setMain(entities);
		}
		return entity;
	}
}
