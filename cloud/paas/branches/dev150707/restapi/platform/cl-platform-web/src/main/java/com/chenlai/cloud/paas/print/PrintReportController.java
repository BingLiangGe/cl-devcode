/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.print;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.report.entity.ReportTemplate;
import com.chenlai.cloud.paas.report.service.IReportTemplateService;

/**
 * 报表打印controller
 * 
 * @author Bill XU
 */

@RestController
@RequestMapping("/report")
public class PrintReportController {

	@Autowired
	private IReportTemplateService reportTemplateService;

	/**
	 * 根据模板ID返回某个具体的模板
	 * 
	 * @param templateId
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querytempalte", method = RequestMethod.POST)
	public StaticExchangeEntity<ReportTemplate> queryTemplateById(String tenantId, String templateName, HttpServletRequest request) {
		StaticExchangeEntity<ReportTemplate> resp = new StaticExchangeEntity<ReportTemplate>();
		ReportTemplate template = reportTemplateService.getTemplateByTenantIdAndTemplateName(tenantId, templateName);
		List<ReportTemplate> ls = new ArrayList<ReportTemplate>();
		ls.add(template);
		resp.setMain(ls);
		return resp;
	}

	/**
	 * 根据租户返回所有的模板信息
	 * 
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/queryalltempalte", method = RequestMethod.POST)
	public StaticExchangeEntity<ReportTemplate> queryAllTemplate(HttpServletRequest request) {

		String tenantId = request.getParameter("tenantId");

		StaticExchangeEntity<ReportTemplate> resp = new StaticExchangeEntity<ReportTemplate>();
		List<ReportTemplate> templates = reportTemplateService.getTemplatesByTenantId((tenantId));

		resp.setMain(templates);
		return resp;
	}

	/**
	 * 更新模板
	 * 
	 * @param request
	 * @param templateId 模板ID
	 * @param templateXml 模板生成的XML
	 * @return
	 */
	@RequestMapping(value = "/updatetempalte", method = RequestMethod.POST)
	public StaticExchangeEntity<ReportTemplate> updateTemplate(HttpServletRequest request, String templateId, String templateXml) {
		StaticExchangeEntity<ReportTemplate> resp = new StaticExchangeEntity<ReportTemplate>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		String tenantId = userSession.getTenantId().toString();
		ReportTemplate template = reportTemplateService.getTemplateByTemplateId(templateId, tenantId);
		template.setTemplateXml(templateXml);
		reportTemplateService.updateTemplate(template);

		List<ReportTemplate> templateList = new ArrayList<ReportTemplate>();
		templateList.add(template);

		resp.setMain(templateList);
		return resp;
	}

}
