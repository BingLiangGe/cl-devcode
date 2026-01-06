/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.export;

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

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 数据导出模板控制层
 * 
 * @author arvin.yang
 */
@RestController
@RequestMapping("/export")
public class ExportTemplateController {
	Logger log = LoggerFactory.getLogger(ExportTemplateController.class);

	@Autowired
	private IExportTemplateService exportTemplateService;

	/**
	 * 
	 * 获取数据导出模板的名称集合数据
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/templatename/byauth/find", method = RequestMethod.POST)
	public StaticExchangeEntity<ExportTemplate> findExportTemplateName(@RequestBody StaticExchangeEntity<ExportTemplate> condition,
			HttpServletRequest request) {

		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		List<ExportTemplate> templates = null;
		if (sessionUser != null) {
			int tenantId = sessionUser.getTenantId();// 设置租户ID
			int userId = sessionUser.getUserId();// 设置用户ID
			Map<String, Object> simMap = condition.getSimpleCriteria();
			String boCode = null;
			if (simMap != null && simMap.size() > 0) {
				boCode = (String) simMap.get("boCode");
			}
			templates = exportTemplateService.findTemplatetName(boCode, tenantId, String.valueOf(userId));
		}
		StaticExchangeEntity<ExportTemplate> datas = new StaticExchangeEntity<ExportTemplate>();
		datas.setMain(templates);
		return datas;
	}

	/**
	 * 
	 * 保存或者更新数据导出模板
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/exportTemplate/add", method = RequestMethod.POST)
	public StaticExchangeEntity<ExportTemplate> updateExportTemplate(@RequestBody StaticExchangeEntity<ExportTemplate> condition,
			HttpServletRequest request) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<ExportTemplate> exportTemplateList = condition.getMain();
		String templateName = (String) condition.getExtraInfo().get("templateName");
		String boCode = (String) condition.getExtraInfo().get("boCode");
		if (exportTemplateList != null && exportTemplateList.size() > 0) {
			// 得到登录用户的信息
			SessionUser sessionUser = RedisCacheUtils.getUser(request);

			if (sessionUser != null) {
				int tenantId = sessionUser.getTenantId();// 设置租户ID
				int userId = sessionUser.getUserId();// 设置用户ID
				try {
					exportTemplateService.updateExportTemplate(exportTemplateList, boCode, tenantId, 1, String.valueOf(userId), templateName);
				} catch (CLException e) {
					log.error("保存模板出错:", e);
					resultMap.put("result", "保存模板出错!");
					condition.setExtraInfo(resultMap);
				}
			}
		} else {
			log.error("保存模板出错:");
			resultMap.put("result", "保存模板出错!");
			condition.setExtraInfo(resultMap);
			return condition;
		}
		resultMap.put("result", "保存模板成功!");
		condition.setExtraInfo(resultMap);
		return condition;
	}
}
