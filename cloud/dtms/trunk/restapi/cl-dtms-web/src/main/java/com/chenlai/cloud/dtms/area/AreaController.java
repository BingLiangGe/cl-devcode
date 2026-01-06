/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.area;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.area.entity.Area;
import com.chenlai.cloud.paas.area.service.IAreaService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 
 * 省市信息控制器类
 * 
 * @author gavinzhou
 * @version 1.0.0
 * @date：2015年9月1日-下午5:33:30
 */
@RestController
public class AreaController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IAreaService areaService;

	@RequestMapping(value = "/get/areas", method = RequestMethod.POST)
	public StaticExchangeEntity<Area> findArea() {
		StaticExchangeEntity<Area> condition = new StaticExchangeEntity<Area>();
		try {
			UserSession userSession = UserSessionContext.getSessionContext();
			List<Area> areas = areaService.findAreaByTenantId(userSession.getTenantId());
			condition.setMain(areas);
		} catch (Exception e) {
			condition.setErrorCode("dt00003");
			condition.setErrorMessage(MessageHelper.getMessage("dt00003"));
			log.error("获取省市信息异常", e);
		}
		return condition;
	}
}
