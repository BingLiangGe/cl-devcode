/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 发货监控
 * 
 * @author Elvis.cai
 */
@RestController
@RequestMapping("/sendMonitor")
public class SendMonitorController {

	@Autowired
	private ISendMonitorService sendMonitorService;

	@Autowired
	private IBranchService branchService;

	/**
	 * 查询发货监控
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageMonitorDetail> querySendMonitor(@RequestBody StaticExchangeEntity<StowageMonitorDetail> entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		StowageMonitorDetail stowageMonitorDetail = new StowageMonitorDetail();
		Map<String, Object> map = entity.getSimpleCriteria();

		if (map != null) {
			if (map.get("stowageNo") != null) {
				String stowageNos = (String) map.get("stowageNo");

				String arrays[] = stowageNos.split("\n");
				List<String> conditionReleaseNo = new ArrayList<String>();
				for (String stowageno : arrays) {
					// 判断List集合中是否存再重复
					if (conditionReleaseNo.contains(stowageno)) {
						continue;
					}
					if (StringUtils.isNotEmpty(stowageno)) {
						conditionReleaseNo.add(stowageno.trim());
					}
				}
				stowageMonitorDetail.setStowageNos(conditionReleaseNo);
				// 本网点及下属网点
				List<Branch> depatureBranchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
				List<String> dbs = new ArrayList<String>();
				for (int i = 0; i < depatureBranchs.size(); i++) {
					dbs.add(depatureBranchs.get(i).getBranchCode());
				}
				stowageMonitorDetail.setDepatureBranchs(dbs);
			} else {
				if (map.get("depatureBranch") != null) {
					List<String> dbs = new ArrayList<String>();
					dbs.add((String) map.get("depatureBranch"));
					stowageMonitorDetail.setDepatureBranchs(dbs);
				} else {
					// 本网点及下属网点
					List<Branch> depatureBranchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
					List<String> dbs = new ArrayList<String>();
					for (int i = 0; i < depatureBranchs.size(); i++) {
						dbs.add(depatureBranchs.get(i).getBranchCode());
					}
					stowageMonitorDetail.setDepatureBranchs(dbs);
				}

				if (map.get("vehicleNo") != null) {
					stowageMonitorDetail.setVehicleNo((String) map.get("vehicleNo"));
				}
				if (map.get("truckNo") != null) {
					stowageMonitorDetail.setTruckNo((String) map.get("truckNo"));
				}
				if (map.get("targetBranch") != null) {
					stowageMonitorDetail.setTargetBranch((String) map.get("targetBranch"));
				}
				if (map.get("etd") != null) {
					List<String> createTimes = (List<String>) map.get("etd");
					String startTime = createTimes.get(0);

					stowageMonitorDetail.setStartTime(DateUtil.parseISODate(startTime));
					if (createTimes.size() > 1) {
						String endTime = createTimes.get(1);
						stowageMonitorDetail.setEndTime(DateUtil.parseISODate(endTime));
					}
				}
			}
			stowageMonitorDetail.setTenantId(tenantId);
		}
		List<StowageMonitorDetail> rows = sendMonitorService.findStowageMonitor(stowageMonitorDetail);
		StaticExchangeEntity<StowageMonitorDetail> datas = new StaticExchangeEntity<StowageMonitorDetail>();
		datas.setMain(rows);
		return datas;

	}

	/**
	 * 
	 * TODO. 配载数据弹出窗查询
	 * 
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/queryStowageDetail", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageMonitorDetail> queryStowageDetail(@RequestBody DynamicExchangeEntity entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		StowageMonitorDetail stowageMonitorDetail = new StowageMonitorDetail();
		Map<String, Object> map = entity.getSimpleCriteria();
		if (map != null) {
			stowageMonitorDetail.setDepatureBranch((String) map.get("depatureBranch"));
			stowageMonitorDetail.setStowageNo(map.get("stowageNo").toString());
			stowageMonitorDetail.setTenantId(tenantId);
		}
		List<StowageMonitorDetail> rows = sendMonitorService.findStowageDetail(stowageMonitorDetail);
		StaticExchangeEntity<StowageMonitorDetail> datas = new StaticExchangeEntity<StowageMonitorDetail>();
		datas.setMain(rows);
		return datas;

	}

	/**
	 * 装车扫描 TODO.
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/queryTransitDetail", method = RequestMethod.POST)
	public DynamicExchangeEntity queryTransitDtail(@RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		List<IDynamicEntity> result = sendMonitorService.findTransitDetail(tenantId, simpleCriteria);
		entity.setMain(result);
		return entity;
	}

	/**
	 * 已配载未扫描 TODO.
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/queryStowageNotTransitDetail", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageMonitorDetail> queryStowageNotTransit(@RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		List<StowageMonitorDetail> rows = sendMonitorService.findStowageNoTransit(tenantId, simpleCriteria);
		StaticExchangeEntity<StowageMonitorDetail> datas = new StaticExchangeEntity<StowageMonitorDetail>();
		datas.setMain(rows);
		return datas;
	}

	/**
	 * 已扫描未配载
	 */
	@RequestMapping(value = "/queryTransitNotStowageDetail", method = RequestMethod.POST)
	public DynamicExchangeEntity queryTransitNotStowageDtail(@RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		List<IDynamicEntity> result = sendMonitorService.findTransitNotStowageDetail(tenantId, simpleCriteria);
		entity.setMain(result);
		return entity;
	}

}
