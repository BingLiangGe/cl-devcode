/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 
 * 签收监控控制器
 * 
 * @author wolf.lang
 */
@RestController
@RequestMapping(value = "/signmonitor")
public class SignMonitorController {

	@Autowired
	private ISignMonitorService signMonitorService;

	@Autowired
	private IBranchService branchService;

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity saveMaterialApplication(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		simpleCriteria.put("tenantId", tenantId);

		if (simpleCriteria.containsKey("senderTime")) {
			@SuppressWarnings("unchecked")
			List<String> senderTime = (List<String>) simpleCriteria.get("senderTime");
			simpleCriteria.put("startTime", DateUtil.parseISODate(senderTime.get(0)));
			simpleCriteria.put("endTime", DateUtil.parseISODate(senderTime.get(1)));

			List<String> senderBranch = new ArrayList<String>();
			if (simpleCriteria.get("senderBranch") == null) {
				List<Branch> branchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
				for (Branch branch : branchs) {
					senderBranch.add(branch.getBranchCode());
				}
			} else {
				senderBranch.add((String) simpleCriteria.get("senderBranch"));
			}
			simpleCriteria.put("senderBranch", senderBranch);
		}

		if (simpleCriteria.containsKey("arrivedTime")) {
			@SuppressWarnings("unchecked")
			List<String> arrivedTime = (List<String>) simpleCriteria.get("arrivedTime");
			simpleCriteria.put("startTime", DateUtil.parseISODate(arrivedTime.get(0)));
			simpleCriteria.put("endTime", DateUtil.parseISODate(arrivedTime.get(1)));

			List<String> deliverBranch = new ArrayList<String>();
			if (simpleCriteria.get("deliverBranch") == null) {
				List<Branch> branchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
				for (Branch branch : branchs) {
					deliverBranch.add(branch.getBranchCode());
				}
			} else {
				deliverBranch.add((String) simpleCriteria.get("deliverBranch"));
			}
			simpleCriteria.put("deliverBranch", deliverBranch);
		}

		entity.setMain(signMonitorService.findSignInfo(simpleCriteria));
		return entity;
	}

	@RequestMapping(value = "/querywaybill", method = RequestMethod.POST)
	public DynamicExchangeEntity queryWaybill(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String waybillNos = (String) simpleCriteria.get("waybillNos");
		String[] waybillNoArr = waybillNos.split(",");
		if (waybillNoArr == null || waybillNoArr.length == 0) {
			return entity;
		}
		simpleCriteria.put("waybillNos", waybillNoArr);

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		simpleCriteria.put("tenantId", tenantId);

		entity.setMain(signMonitorService.findWaybillInfo(simpleCriteria));
		return entity;
	}
}
