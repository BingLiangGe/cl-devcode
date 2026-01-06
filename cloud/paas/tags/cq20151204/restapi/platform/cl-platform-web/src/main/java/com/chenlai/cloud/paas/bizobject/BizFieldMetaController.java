/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.bizobject.service.IViewBizFieldMetaService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 业务对象属性的操作入口类
 *
 * @auther Terry.Zhong
 */
@RestController
@RequestMapping("/bizfieldmeta")
public class BizFieldMetaController {
	@Autowired
	private IBizFieldMetaService bizFieldMetaService;

	@Autowired
	private IViewBizFieldMetaService viewBizFieldMetaService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<BizFieldMeta> save(@RequestBody StaticExchangeEntity<BizFieldMeta> condition) {
		List<BizFieldMeta> list = condition.getMain();
		boolean result = bizFieldMetaService.save(list);
		if (result) {
			condition.setErrorMessage(MessageHelper.getMessage("p1000"));
		} else {
			condition.setErrorCode("p1001");
			condition.setErrorMessage(MessageHelper.getMessage("p1001"));
		}

		return condition;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<BizFieldMeta> query(@RequestBody StaticExchangeEntity<BizFieldMeta> condition) {
		// 租户ID
		Integer tenantId = 0;
		// 业务对象编码
		String boCode = "";
		// 字段类别，0-业务字段,1-查询条件字段
		Integer fieldType = 0;
		// 产品名称
		String productCode = "";
		if (condition.getSimpleCriteria() != null) {
			boCode = (String) condition.getSimpleCriteria().get("bocode");
			tenantId = (Integer) condition.getSimpleCriteria().get("tenantid");
			fieldType = (Integer) condition.getSimpleCriteria().get("fieldtype");
			productCode = (String) condition.getSimpleCriteria().get("productcode");
		}
		List<BizFieldMeta> rows = bizFieldMetaService.find(tenantId, boCode, fieldType, productCode);

		StaticExchangeEntity<BizFieldMeta> datas = new StaticExchangeEntity<BizFieldMeta>();
		datas.setMain(rows);

		return datas;
	}

	@RequestMapping(value = "/queryfields", method = RequestMethod.POST)
	public StaticExchangeEntity<ViewBizFieldMeta> queryFields(String bocode) {
		// 从会话中获取租户ID
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<ViewBizFieldMeta> rows = viewBizFieldMetaService.find(tenantId, bocode);
		StaticExchangeEntity<ViewBizFieldMeta> datas = new StaticExchangeEntity<ViewBizFieldMeta>();
		datas.setMain(rows);

		return datas;
	}

	@RequestMapping(value = "/queryfields-merge", method = RequestMethod.POST)
	public StaticExchangeEntity<ViewBizFieldMeta> queryFieldsMerge(@RequestBody StaticExchangeEntity<BizFieldMeta> condition, String bocode)
			throws SQLException {
		// 从会话中获取租户ID
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 从控件提交的请求中获取参数
		if (bocode == null && condition.getSimpleCriteria() != null) {
			bocode = (String) condition.getSimpleCriteria().get("bocode");
		}
		List<ViewBizFieldMeta> rows = new ArrayList<ViewBizFieldMeta>();
		if (bocode.contains(",")) { // 兼容多个 bocode
			String[] bocodeArr = bocode.split(",");
			for (int i = 0, len = bocodeArr.length; i < len; i++) {
				List<ViewBizFieldMeta> temp = viewBizFieldMetaService.find(tenantId, bocodeArr[i]);
				rows.addAll(temp);
			}
		} else {
			rows = viewBizFieldMetaService.find(tenantId, bocode);
		}
		StaticExchangeEntity<ViewBizFieldMeta> datas = new StaticExchangeEntity<ViewBizFieldMeta>();
		datas.setMain(rows);

		return datas;
	}
}
