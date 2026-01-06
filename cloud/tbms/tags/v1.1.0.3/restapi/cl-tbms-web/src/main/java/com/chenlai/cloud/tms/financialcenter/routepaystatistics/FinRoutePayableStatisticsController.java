/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.routepaystatistics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 干线费统计
 * 
 * @author arvin.yang
 */
@RestController
@RequestMapping("/statistics")
public class FinRoutePayableStatisticsController {

	@Autowired
	private IFinRoutePayableStatisticsService finRoutePayableStatisticsService;

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody Map<String, Object> condition, HttpServletRequest request) {

		// 准备查询条件
		Map<String, Object> params = new HashMap<String, Object>();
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
		SessionUser user = RedisCacheUtils.getUser(request);
		if (user != null) {
			params.put("tenantId", user.getTenantId());
			if (user.getBranchCode() != null) {
				params.put("branchCode", user.getBranchCode()); // 查询当前登录的网点已经子网点的数据
			}
			dataFieldMap = finRoutePayableStatisticsService.findFinRoutePayableStatistics(params);
		}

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
		resultMap.put("dataList", dataFieldMap.get("returnList"));
		entity.setExtraInfo(resultMap);
		return entity;
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/querydetail", method = RequestMethod.POST)
	public DynamicExchangeEntity queryDetail(@RequestBody Map<String, Object> condition, HttpServletRequest request) {

		// 准备查询条件
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("createTime", condition.get("createTime"));

		Map<String, Object> dataFieldMap = null;
		SessionUser user = RedisCacheUtils.getUser(request);
		if (user != null) {
			params.put("tenantId", user.getTenantId());
			if (user.getBranchCode() != null) {
				params.put("branchCode", user.getBranchCode()); // 如果用户没有选择发车网点，那么将当前用户登录网点作为发车网点
			}
			dataFieldMap = finRoutePayableStatisticsService.findFinRoutePayableStatisticsDetail(params);
		}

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
		resultMap.put("dataList", dataFieldMap.get("returnList"));
		entity.setExtraInfo(resultMap);
		return entity;
	}
}
