/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.branchincome;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 网点营业收入统计
 *
 * @author arvin.yang
 */
@RestController
@RequestMapping("/branchincome")
public class BranchIncomeStatisticsController {

	@Autowired
	private IBranchIncomeStatisticsService branchIncomeStatisticsService;

	@Autowired
	private IBranchService branchService;

	/**
	 *
	 * 网点营业收入统计查询
	 *
	 * @param condition //前端传过来的查询条件
	 * @param request
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody Map<String, Object> condition) {

		// 封装查询条件
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("branchCode", condition.get("branchCode")); // 需要统计的网点编号
		List<String> queryTime = (List<String>) condition.get("queryTime");// 查询时间
		if (queryTime != null && queryTime.size() > 0) {
			String start = queryTime.get(0);
			if (StringUtils.isNotEmpty(start)) {
				params.put("startQueryTime", DateUtil.parseISODate(start));// 时间 下界
			}
			if (queryTime.size() > 1) {
				String end = queryTime.get(1);
				if (StringUtils.isNotEmpty(end)) {
					params.put("endQueryTime", DateUtil.parseISODate(end));// 时间上界
				}
			}
		}

		Map<String, Object> dataFieldMap = null;
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		params.put("tenantId", tenantId);
		List<String> branchCodes = new ArrayList<String>();
		if (params.get("branchCode") == null) {
			List<Branch> branchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
			for (Branch branch : branchs) {
				branchCodes.add(branch.getBranchCode());
			}
		} else {
			branchCodes.add((String) params.get("branchCode"));
		}
		params.put("branchCode", branchCodes);
		dataFieldMap = branchIncomeStatisticsService.findBranchIncomesStatistics(params);
		// 页面的jelet动态表格结构
		Map<String, ViewBizFieldMeta> fieldsMap = (Map<String, ViewBizFieldMeta>) dataFieldMap.get("fieldsMap");
		List<ViewBizFieldMeta> metas = new ArrayList<ViewBizFieldMeta>();

		Iterator<String> it = fieldsMap.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next().toString();
			metas.add(fieldsMap.get(key));
		}

		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("metas", metas);
		resultMap.put("dataList", dataFieldMap.get("dataList"));
		entity.setExtraInfo(resultMap);
		return entity;
	}

	/**
	 *
	 * 网点营业收入明细统计查询
	 *
	 * @param condition 前端传过来的查询条件
	 * @param request
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/querydetail", method = RequestMethod.POST)
	public DynamicExchangeEntity queryDetail(@RequestBody Map<String, Object> condition) {

		// 准备查询条件
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("branchCode", condition.get("branchCode")); // 发车网点
		List<String> queryTime = (List<String>) condition.get("queryTime");// 查询时间
		if (queryTime != null && queryTime.size() > 0) {
			String start = queryTime.get(0);
			if (StringUtils.isNotEmpty(start)) {
				params.put("startQueryTime", DateUtil.parseISODate(start));// 时间 下界
			}
			if (queryTime.size() > 1) {
				String end = queryTime.get(1);
				if (StringUtils.isNotEmpty(end)) {
					params.put("endQueryTime", DateUtil.parseISODate(end));// 时间上界
				}
			}
		}
		// Map<String, Object> resultMap = null;
		Map<String, Object> dataFieldMap = null;
		UserSession userSession = UserSessionContext.getSessionContext();
		params.put("tenantId", userSession.getTenantId());
		if (params.get("branchCode") == null) {
			params.put("branchCode", userSession.getBranchCode()); // 如果用户没有选择发车网点，那么将当前用户登录网点作为发车网点
		}
		dataFieldMap = branchIncomeStatisticsService.findBranchIncomesStatisticsDetail(params);

		// 页面的jelet动态表格结构
		Map<String, ViewBizFieldMeta> fieldsMap = (Map<String, ViewBizFieldMeta>) dataFieldMap.get("fieldsMap");
		List<ViewBizFieldMeta> metas = new ArrayList<ViewBizFieldMeta>();
		Iterator<String> it = fieldsMap.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next().toString();
			metas.add(fieldsMap.get(key));
		}

		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("metas", metas);
		resultMap.put("dataList", dataFieldMap.get("dataList"));
		entity.setExtraInfo(resultMap);
		return entity;
	}

}
