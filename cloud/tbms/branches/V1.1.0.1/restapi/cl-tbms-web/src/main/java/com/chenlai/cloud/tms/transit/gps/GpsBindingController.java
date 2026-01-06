/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.gps;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.StringUtil;

/**
 * GPS绑定设置控制器
 *
 * @author Henry.liu
 */
@RestController
@RequestMapping("/gps")
public class GpsBindingController {

	private static Logger log = LoggerFactory.getLogger(GpsBindingController.class);

	@Autowired
	private IGpsBindingService gpsBindingService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<GpsBinding> save(@RequestBody StaticExchangeEntity<GpsBinding> condition) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();

		List<GpsBinding> gpsBindings = condition.getMain();
		Map<String, Object> resultMap = new HashMap<String, Object>();
		boolean result = gpsBindingService.save(gpsBindings, userId, tenantId);
		if (result) {
			resultMap.put("status", "success");// 返回状态
			resultMap.put("msg", MessageHelper.getMessage("t3016"));// 车辆GPS绑定信息已存在
			condition.setExtraInfo(resultMap);
			condition.setMain(null);
			return condition;// 保存成功
		} else {
			resultMap.put("msg", MessageHelper.getMessage("t3015"));// GPS或车牌号绑定信息已存在！
			resultMap.put("status", "no");// 返回状态
			condition.setExtraInfo(resultMap);
			condition.setMain(null);
			return condition;
		}
	}

	/**
	 *
	 * 查询gps绑定设置
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<GpsBinding> query(HttpServletRequest request, @RequestBody StaticExchangeEntity<GpsBinding> condition) {
		if (log.isInfoEnabled()) {
			log.info("gps绑定设置查询");
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 查询实体对象
		GpsBinding gpsBinding = new GpsBinding();
		gpsBinding.setTenantId(tenantId);
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> criteria = condition.getSimpleCriteria();
			String vehicleNo = (String) criteria.get("vehicleNo");
			if (log.isInfoEnabled()) {
				log.info("gps绑定设置查询参数：" + vehicleNo);
			}
			gpsBinding.setVehicleNo(StringUtil.escapeSql(vehicleNo));
		}

		List<GpsBinding> gpsBindings = gpsBindingService.findGpsBinding(gpsBinding);
		StaticExchangeEntity<GpsBinding> result = new StaticExchangeEntity<GpsBinding>();
		result.setMain(gpsBindings);
		return result;
	}
}
