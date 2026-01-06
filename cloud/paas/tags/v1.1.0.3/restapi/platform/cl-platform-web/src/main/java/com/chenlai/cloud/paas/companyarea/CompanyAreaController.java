/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.companyarea;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 公司区域控制层
 * 
 * @author summer.wu
 */
@RestController
@RequestMapping("/companyarea")
public class CompanyAreaController {

	@Autowired
	IDynamicEntityService dynamicEntityService;

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		// 取参数
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		paramsMap.put("tenantId", sessionUser.getTenantId());

		if (simpleCriteria != null) {
			if (simpleCriteria.get("areaCode") != null) {
				paramsMap.put("areaCode", simpleCriteria.get("areaCode"));
			}
			if (simpleCriteria.get("areaName") != null) {
				paramsMap.put("areaName", simpleCriteria.get("areaName"));
			}
			if (simpleCriteria.get("areaLevel") != null) {
				paramsMap.put("areaLevel", simpleCriteria.get("areaLevel"));
			}
		}
		List<IDynamicEntity> companyAreas = new ArrayList<IDynamicEntity>();
		try {
			companyAreas = dynamicEntityService.find(sessionUser.getTenantId(), "pub_companyarea", paramsMap);
		} catch (SQLException e) {
			e.printStackTrace();
			throw new CLException();
		}
		entity.setMain(companyAreas);
		return entity;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Integer tenantId = sessionUser.getTenantId();

		List<? extends IDynamicEntity> datas = entity.getMain();
		try {
			if (datas.size() > 0) {
				dynamicEntityService.save(tenantId, "pub_companyarea", datas);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new CLException();
		}
		return entity;
	}
}
