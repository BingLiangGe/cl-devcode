/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.goodstrack;

import java.util.ArrayList;
import java.util.Date;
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
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 跟踪货物信息修改控制器
 *
 * @author wolf.lang
 */
@RestController
@RequestMapping("/goodstrackmodify")
public class GoodsTrackModifyController {

	@Autowired
	private IGoodsTrackService goodsTrackService;

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicEntity entity) {
		DynamicExchangeEntity dynamicExchangeEntity = new DynamicExchangeEntity();

		// 获得传过来的参数
		@SuppressWarnings("unchecked")
		Map<String, Object> simpleCriteria = (Map<String, Object>) entity.getValue("simpleCriteria");
		String vehicleNo = null;
		Date startTrackTime = null;
		Date endTrackTime = null;
		if (simpleCriteria != null) {
			vehicleNo = (String) simpleCriteria.get("vehicleNo");

			@SuppressWarnings("unchecked")
			List<String> trackTime = (List<String>) simpleCriteria.get("trackTime");
			if (trackTime != null && trackTime.size() > 0) {
				String start = trackTime.get(0);
				if (StringUtils.isNotEmpty(start)) {
					startTrackTime = DateUtil.parseISODate(start);
				}

				if (trackTime.size() > 1) {
					String end = trackTime.get(1);
					if (StringUtils.isNotEmpty(end)) {
						endTrackTime = DateUtil.parseISODate(end);
					}
				}
			}
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 调用service的查询方法
		List<IDynamicEntity> result = goodsTrackService.findGoodsTrack(vehicleNo, startTrackTime, endTrackTime, tenantId);
		dynamicExchangeEntity.setMain(result);
		return dynamicExchangeEntity;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity updateGoodsTrack(@RequestBody DynamicExchangeEntity entity) {
		DynamicExchangeEntity dynamicExchangeEntity = new DynamicExchangeEntity();
		List<? extends IDynamicEntity> tableDataList = entity.getMain();

		Map<String, Object> extraInfo = new HashMap<String, Object>();
		// 跟新数据
		boolean isUpdateOk = false;
		goodsTrackService.updateGoodsTrack(tableDataList);
		isUpdateOk = true;

		if (isUpdateOk) {
			extraInfo.put("msg", MessageHelper.getMessage("p-update-success"));
		} else {
			extraInfo.put("msg", MessageHelper.getMessage("p-update-error"));
			extraInfo.put("error", "error"); // 用于标记是否保存成功
		}

		dynamicExchangeEntity.setExtraInfo(extraInfo);
		dynamicExchangeEntity.setMain(new ArrayList<IDynamicEntity>()); // 为了前端能调用回调函数必须这样才能通过jslet的框架验证
		return dynamicExchangeEntity;
	}

	@RequestMapping(value = "/query-vehicle", method = RequestMethod.POST)
	public DynamicExchangeEntity findVehicleNo(HttpServletRequest request) {
		DynamicExchangeEntity dynamicExchangeEntity = new DynamicExchangeEntity();

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// arrivalState 为0是未确认， 为1时是已确认
		int arrivalState = 0;

		List<IDynamicEntity> vehiclenos = goodsTrackService.findvehicleNo(arrivalState, branchCode, tenantId);
		dynamicExchangeEntity.setMain(vehiclenos);
		return dynamicExchangeEntity;
	}

}
