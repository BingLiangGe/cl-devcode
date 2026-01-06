/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.companyarea;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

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
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 取参数
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", tenantId);

		if (simpleCriteria != null) {
			Object areaCode = simpleCriteria.get("areaCode");
			if (areaCode != null && !"".equals(areaCode)) {
				paramsMap.put("areaCode", areaCode);
			}
			Object areaName = simpleCriteria.get("areaName");
			if (areaName != null && !"".equals(areaName)) {
				paramsMap.put("areaName", areaName);
			}
			Object areaLevel = simpleCriteria.get("areaLevel");
			if (areaLevel != null) {
				paramsMap.put("areaLevel", areaLevel);
			}
		}
		List<IDynamicEntity> companyAreas = new ArrayList<IDynamicEntity>();
		try {
			companyAreas = dynamicEntityService.find(tenantId, "pub_companyarea", paramsMap);
		} catch (SQLException e) {
			e.printStackTrace();
			throw new CLException();
		}
		entity.setMain(companyAreas);
		return entity;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(@RequestBody DynamicExchangeEntity entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 返回错误消息
		entity.setErrorCode("p2002");
		entity.setErrorMessage(MessageHelper.getMessage("p2002"));

		// 动态数据
		List<? extends IDynamicEntity> datas = entity.getMain();
		try {
			if (datas != null && datas.size() > 0) {
				// 新增的数据
				List<IDynamicEntity> insertList = new ArrayList<IDynamicEntity>();
				for (IDynamicEntity dynamicEntity : datas) {
					if (dynamicEntity.inserted()) {
						insertList.add(dynamicEntity);
					}
				}

				// 是否可新增检测
				if (insertList.size() > 0) {
					boolean result = dynamicEntityService.exists(tenantId, "pub_companyarea", insertList);
					if (result) {
						entity.setErrorCode("p1034");
						entity.setErrorMessage(MessageHelper.getMessage("p1034"));

						return entity;
					}
				}

				// 调用接口保存数据
				boolean result = dynamicEntityService.save(tenantId, "pub_companyarea", datas);
				if (result) {
					entity.setErrorCode(null);
					entity.setErrorMessage(MessageHelper.getMessage("p2001"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return entity;
	}
}
