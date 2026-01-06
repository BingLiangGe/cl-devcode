/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.gps;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 车辆位置录入控制器
 * 
 * @author wolf.lang
 */
@RestController
@RequestMapping("/vehicleposition")
public class VehiclePositionController {

	@Autowired
	private IGpsBindingService gpsBindingService;

	/**
	 * 保存车辆位置信息（手动录入）
	 * 
	 * @param entity 包含表单中数据entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(@RequestBody DynamicEntity entity, HttpServletRequest request) {
		DynamicExchangeEntity dynamicExchangeEntity = new DynamicExchangeEntity();

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		if (!gpsBindingService.saveVehiclePosition(entity, sessionUser)) {
			dynamicExchangeEntity.setErrorCode("0");
		}

		dynamicExchangeEntity.setMain(new ArrayList<IDynamicEntity>()); // 为了前端能调用回调函数必须这样才能通过jslet的框架验证
		return dynamicExchangeEntity;
	}
}
