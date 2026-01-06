/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.department;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.biztemplate.DepartmentBizTemplate;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 部门（网点）控制层
 *
 * @author wolf.lang
 */
@RestController
@RequestMapping("/department")
public class DepartmentController {
	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private DepartmentBizTemplate departmentBizTemplate;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 查询创建树的数据
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querytreedata", method = RequestMethod.POST)
	public DynamicExchangeEntity query() {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<IDynamicEntity> department = null;
		try {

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
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity) {
		// 从会话中取得用户信息
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 取参数
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", tenantId);

		if (simpleCriteria != null) {
			Object object = simpleCriteria.get("deptCode");
			if (object != null) {
				paramsMap.put("deptCode", object);
			}

			object = simpleCriteria.get("deptName");
			if (object != null) {
				paramsMap.put("deptName", object);
			}

			object = simpleCriteria.get("branchCode");
			if (object != null) {
				paramsMap.put("branchCode", object);
			}
		}

		List<IDynamicEntity> companyAreas = null;
		try {
			companyAreas = dynamicEntityService.find(tenantId, "pub_department", paramsMap);
		} catch (SQLException e) {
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
		String bocode = "pub_department";

		try {
			// 保存的数据及产品编码列表
			List<? extends IDynamicEntity> main = entity.getMain();
			List<String> productCodes = userSession.getProductCodes();

			// 验证列表数据合法性
			main = departmentBizTemplate.validate(tenantId, bocode, main, productCodes);
			dynamicEntityService.save(tenantId, bocode, main);
		} catch (SQLException e) {
			String errorMsg = MessageHelper.getMessage("p2000");
			if (log.isErrorEnabled()) {
				log.error(errorMsg, e);
			}
			throw new CLException("p2000", errorMsg);
		} catch (CLException e) {
			e.printStackTrace();

			entity.setErrorCode(e.getCode());
			entity.setErrorMessage(e.getMessage());
		}

		return entity;
	}
}
