/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.goodstrack;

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
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 跟踪货物信息查询控制器
 *
 * @author wolf.lang
 */
@RestController
@RequestMapping("/goodstrackquery")
public class GoodsTrackQueryController {

	@Autowired
	private IGoodsTrackService goodsTrackService;

	/**
	 * 查询运单的当前状态
	 *
	 * @param entity 携带查询条件的entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicEntity entity) {
		DynamicExchangeEntity dynamicExchangeEntity = new DynamicExchangeEntity();

		// 获得传过来的参数
		@SuppressWarnings("unchecked")
		Map<String, Object> simpleCriteria = (Map<String, Object>) entity.getValue("simpleCriteria");
		String wayBillNos = null;
		String[] wayBillNosArr = null;
		if (simpleCriteria != null) {
			wayBillNos = (String) simpleCriteria.get("wayBillNos");
			if (StringUtils.isNotEmpty(wayBillNos)) {
				wayBillNosArr = wayBillNos.split("\n");
			}
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 调用service的查询方法
		List<IDynamicEntity> result = goodsTrackService.findCurrentState(tenantId, wayBillNosArr);
		dynamicExchangeEntity.setMain(result);

		return dynamicExchangeEntity;
	}

	/**
	 * 查询货物跟踪记录详情
	 *
	 * @param entity 携带查询条件的entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querydetail", method = RequestMethod.POST)
	public DynamicExchangeEntity queryDetail(@RequestBody DynamicEntity entity) {
		DynamicExchangeEntity dynamicExchangeEntity = new DynamicExchangeEntity();
		// {simpleCriteria={"waybillno":"NO10001"}}
		// 获得传过来的参数
		@SuppressWarnings("unchecked")
		Map<String, Object> simpleCriteria = (Map<String, Object>) entity.getValue("simpleCriteria");
		String waybillno = null;
		if (simpleCriteria != null) {
			waybillno = (String) simpleCriteria.get("waybillno");
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 调用service的查询方法
		List<IDynamicEntity> result = goodsTrackService.findStateDetail(tenantId, waybillno);
		dynamicExchangeEntity.setMain(result);

		return dynamicExchangeEntity;
	}
}
