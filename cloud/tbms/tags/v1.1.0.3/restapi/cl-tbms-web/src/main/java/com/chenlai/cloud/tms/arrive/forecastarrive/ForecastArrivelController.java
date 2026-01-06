/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.arrive.forecastarrive;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.arrive.vehiclearrive.IVehicleArriveService;

/**
 * 车辆到达预报查询控制器
 * 
 * @author wolf.lang
 */
@RestController
@RequestMapping("/forecastarrival")
public class ForecastArrivelController {

	@Autowired
	private IVehicleArriveService vehicleArriveService;

	/**
	 * 查询配载相关信息的列表
	 *
	 * @param entity 携带查询条件的entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicEntity entity, HttpServletRequest request) {
		Map<String, Object> simpleCriteria = entity.getValue("simpleCriteria");
		Map<String, Object> params = new HashMap<String, Object>(); // 用于存放查询的map
		if (simpleCriteria != null) {
			params.put("vehicleno", simpleCriteria.get("vehicleNo")); // 车牌号
			params.put("depaturebranch", simpleCriteria.get("depatureBranch"));// 发车网点

			Object stowagenoObj = simpleCriteria.get("stowageNo");
			String[] stowagenoArr = null;
			if (stowagenoObj != null) {
				stowagenoArr = stowagenoObj.toString().split("\n");
			}
			params.put("stowageno", stowagenoArr);// 配载单号
			// 获得发车时间
			@SuppressWarnings("unchecked")
			List<String> etd = (List<String>) simpleCriteria.get("etd");
			if (etd != null && etd.size() > 0) {
				String start = etd.get(0);
				if (StringUtils.isNotEmpty(start)) {
					params.put("startetd", DateUtil.parseISODate(start));// 发车时间 下界
				}
				if (etd.size() > 1) {
					String end = etd.get(1);
					if (StringUtils.isNotEmpty(end)) {
						params.put("endetd", DateUtil.parseISODate(end));// 发车时间上界
					}
				}
			}
		}

		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		params.put("tenantId", sessionUser.getTenantId()); // 租户id
		params.put("branchCode", sessionUser.getBranchCode()); // 网点编号

		return vehicleArriveService.findForecastVehicelArrival(params);
	}

	@RequestMapping(value = "/querydetail", method = RequestMethod.POST)
	public DynamicExchangeEntity queryDetail(@RequestBody DynamicEntity entity, HttpServletRequest request) {
		Map<String, Object> simpleCriteria = entity.getValue("simpleCriteria");
		Map<String, Object> params = new HashMap<String, Object>(); // 用于存放查询的map
		if (simpleCriteria != null) {
			params.put("stowageNo", simpleCriteria.get("stowageNo"));// 配载单号
		}

		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		params.put("tenantId", sessionUser.getTenantId()); // 租户id

		return vehicleArriveService.findWayBillGoods(params);
	}
}
