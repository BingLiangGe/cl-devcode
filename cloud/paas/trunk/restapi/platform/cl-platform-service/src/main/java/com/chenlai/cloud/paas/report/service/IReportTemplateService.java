/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.report.service;

import java.util.List;

import com.chenlai.cloud.paas.report.entity.ReportTemplate;

/**
 * 外部应用service接口类
 *
 * @author Bill XU
 *
 */
public interface IReportTemplateService {

	// @@check 缺失tenantid参数 - Tony
	/**
	 * 根据租户ID获取所有的模板
	 *
	 * @param tenantId
	 * @return
	 */
	public List<ReportTemplate> getTemplatesByTenantId(String tenantId);

	// @@check 缺失tenantid参数 - Tony
	/**
	 * 根据模板ID获取模板的详细信息
	 *
	 * @param templateId
	 * @param tenantId
	 * @return
	 */
	public ReportTemplate getTemplateByTemplateId(String templateId, String tenantId);

	/**
	 * 更新模板
	 *
	 * @param reportTemplate
	 */
	public void updateTemplate(ReportTemplate reportTemplate);

	/**
	 * 根据租户ID和模板名称获取模板 --add by summer 2015 08-12
	 *
	 * @param tenantId
	 * @param templateName
	 * @return
	 */
	public ReportTemplate getTemplateByTenantIdAndTemplateName(String tenantId, String templateName);

}
