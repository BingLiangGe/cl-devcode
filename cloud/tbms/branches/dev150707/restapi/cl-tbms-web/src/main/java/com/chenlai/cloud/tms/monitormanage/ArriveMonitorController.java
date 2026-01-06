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
 * 到货监控
 * 
 * @author Elvis.cai
 */
@RestController
@RequestMapping("/arriveMonitor")
public class ArriveMonitorController {

	@Autowired
	private IArriveMonitorService arriveMonitorService;

	@Autowired
	private IBranchService branchService;

	/**
	 * 查询到货监控主界面数据
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageMonitorDetail> queryArriveMonitor(@RequestBody StaticExchangeEntity<StowageMonitorDetail> entity) {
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
				List<Branch> localBranchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
				List<String> targetBList = new ArrayList<String>();
				for (int i = 0; i < localBranchs.size(); i++) {
					targetBList.add(localBranchs.get(i).getBranchCode());
				}
				stowageMonitorDetail.setTargetBranchs(targetBList);
			} else {
				if (map.get("depatureBranch") != null) {
					List<String> dbs = new ArrayList<String>();
					dbs.add((String) map.get("depatureBranch"));
					stowageMonitorDetail.setDepatureBranch((String) map.get("depatureBranch"));
				}
				if (map.get("vehicleNo") != null) {
					stowageMonitorDetail.setVehicleNo((String) map.get("vehicleNo"));
				}
				if (map.get("truckNo") != null) {
					stowageMonitorDetail.setTruckNo((String) map.get("truckNo"));
				}
				if (map.get("targetBranch") != null) {
					List<String> targetBList = new ArrayList<String>();
					targetBList.add((String) map.get("targetBranch"));
					stowageMonitorDetail.setTargetBranchs(targetBList);
				} else {
					// 本网点及下属网点
					List<Branch> localBranchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
					List<String> targetBList = new ArrayList<String>();
					for (int i = 0; i < localBranchs.size(); i++) {
						targetBList.add(localBranchs.get(i).getBranchCode());
					}
					stowageMonitorDetail.setTargetBranchs(targetBList);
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
		List<StowageMonitorDetail> rows = arriveMonitorService.findStowageMonitor(stowageMonitorDetail);
		StaticExchangeEntity<StowageMonitorDetail> datas = new StaticExchangeEntity<StowageMonitorDetail>();
		datas.setMain(rows);
		return datas;

	}

	/**
	 * 卸车扫描 TODO.
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/queryArriveTransitDetail", method = RequestMethod.POST)
	public DynamicExchangeEntity queryTransitDtail(@RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		List<IDynamicEntity> result = arriveMonitorService.findArriveTransitDetail(tenantId, simpleCriteria);
		entity.setMain(result);
		return entity;

	}

	/**
	 * 已配载未扫描 TODO.
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/queryArriveStowageNotTransit", method = RequestMethod.POST)
	public StaticExchangeEntity<StowageMonitorDetail> queryStowageNotTransit(@RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		List<StowageMonitorDetail> rows = arriveMonitorService.findArriveStowageNoTransit(tenantId, simpleCriteria);
		StaticExchangeEntity<StowageMonitorDetail> datas = new StaticExchangeEntity<StowageMonitorDetail>();
		datas.setMain(rows);
		return datas;
	}

	/**
	 * 已扫描未配载
	 */
	@RequestMapping(value = "/queryArriveTransitNotStowage", method = RequestMethod.POST)
	public DynamicExchangeEntity queryTransitNotStowageDtail(@RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		List<IDynamicEntity> result = arriveMonitorService.findArriveTransitNotStowageDetail(tenantId, simpleCriteria);
		entity.setMain(result);
		return entity;
	}

}
