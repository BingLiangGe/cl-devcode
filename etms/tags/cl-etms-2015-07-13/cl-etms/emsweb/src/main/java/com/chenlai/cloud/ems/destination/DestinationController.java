/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.destination;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.basicdata.SessionUser;
import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.util.CacheUtils;

/**
 * 目的地控制类
 * 
 * @auther piano.pi
 */
@RestController
public class DestinationController {

	@Autowired
	private IDestinationService destinationService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 
	 * 目的地查询.
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/destination/findAllDestination")
	public StaticExchangeEntity<Destination> findAllDestination(@RequestBody StaticExchangeEntity<Destination> condition, HttpServletRequest request) {
		StaticExchangeEntity<Destination> resp = new StaticExchangeEntity<Destination>();
		if (log.isInfoEnabled()) {
			log.info("目的地查询参数:Destination:" + condition.toString());
		}
		Integer tenantId = null;
		String destinationName = null;
		SessionUser sessionUser = CacheUtils.getUser(request);
		tenantId = sessionUser.getTenantId();
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();

			if (map.get("tenantId") != null) {
				tenantId = Integer.parseInt(map.get("tenantId").toString());
			}
			destinationName = (String) map.get("destinationName");
		}
		List<Destination> list = destinationService.findDestinationsForView(destinationName, tenantId);
		resp.setMain(list);
		return resp;
	}
}
