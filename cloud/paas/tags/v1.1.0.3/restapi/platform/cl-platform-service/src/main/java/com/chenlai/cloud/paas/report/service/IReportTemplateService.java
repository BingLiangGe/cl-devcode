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

	/**
	 * 根据租户ID获取所有的模板
	 * 
	 * @param tenantId
	 * @return
	 */
	public List<ReportTemplate> getTemplatesByTenantId(String tenantId);

	/**
	 * 根据模板ID获取模板的详细信息
	 * 
	 * @param templateId
	 * @return
	 */
	public ReportTemplate getTemplateByTemplateId(String templateId);

	/**
	 * 更新模板
	 * 
	 * @param reportTemplate
	 */
	public void updateTemplate(ReportTemplate reportTemplate);

}
