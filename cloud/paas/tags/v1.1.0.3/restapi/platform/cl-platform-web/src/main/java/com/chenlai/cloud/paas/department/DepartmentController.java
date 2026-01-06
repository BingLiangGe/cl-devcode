/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.department;

import java.sql.SQLException;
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
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 部门（网点）控制层
 *
 * @author wolf.lang
 */
@RestController
@RequestMapping("/department")
public class DepartmentController {
	@Autowired
	IDynamicEntityService dynamicEntityService;

	@SuppressWarnings("unused")
	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 查询创建树的数据
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querytreedata", method = RequestMethod.POST)
	public DynamicExchangeEntity query(HttpServletRequest request) {
		List<IDynamicEntity> department = null;
		try {
			// 得到登录用户的信息
			SessionUser sessionUser = RedisCacheUtils.getUser(request);
			Integer tenantId = sessionUser.getTenantId();

			// 添加查询参数
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("tenantId", tenantId);

			department = dynamicEntityService.find(tenantId, "pub_department", paramsMap);
		} catch (SQLException e) {
			throw new CLException();
		}
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		entity.setMain(department);
		return entity;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 从会话中取得用户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		// 取参数
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", sessionUser.getTenantId());

		if (simpleCriteria != null) {
			if (simpleCriteria.get("deptCode") != null) {
				paramsMap.put("deptCode", simpleCriteria.get("deptCode"));
			}
			if (simpleCriteria.get("deptName") != null) {
				paramsMap.put("deptName", simpleCriteria.get("deptName"));
			}
			if (simpleCriteria.get("branchCode") != null) {
				paramsMap.put("branchCode", simpleCriteria.get("branchCode"));
			}
		}

		List<IDynamicEntity> companyAreas = null;
		try {
			companyAreas = dynamicEntityService.find(sessionUser.getTenantId(), "pub_department", paramsMap);
		} catch (SQLException e) {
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

		try {
			List<? extends IDynamicEntity> main = entity.getMain();
			for (IDynamicEntity tempEntity : main) {
				Object parentIdObj = tempEntity.getValue("parentId");
				if (parentIdObj != null) {
					String parentId = parentIdObj.toString();
					if (parentId.contains("branchCode_")) {
						tempEntity.remove("parentId");
					}
				}
			}
			dynamicEntityService.save(tenantId, "pub_department", main);
		} catch (SQLException e) {
			throw new CLException();
		}
		return entity;
	}
}
