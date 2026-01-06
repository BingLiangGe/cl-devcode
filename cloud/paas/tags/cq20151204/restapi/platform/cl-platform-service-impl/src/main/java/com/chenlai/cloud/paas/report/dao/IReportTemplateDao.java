/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.report.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.report.entity.ReportTemplate;

/**
 * 报表模板DAO
 *
 * @author Bill XU
 *
 */
public interface IReportTemplateDao extends IPaasMarker {

	/**
	 * 根据租户获取模板
	 *
	 * @param tenantId
	 * @return
	 */
	public List<ReportTemplate> getReportTemplateByTenantId(@Param(value = "tenantId") String tenantId);

	// @@check 缺失tenantid参数 - Tony
	/**
	 * 根据模板ID获取模板
	 *
	 * @param templateId
	 * @return
	 */
	public ReportTemplate getReportTemplateById(@Param(value = "templateId") String templateId);

	/**
	 * 更新模板
	 *
	 * @param reportTemplate
	 */
	public void updateReportTemplate(@Param(value = "reportTemplate") ReportTemplate reportTemplate);

	/**
	 * 根据租户ID和模板名称去查找模板ID--add by summer 2015 08-12
	 *
	 * @param tenantId
	 * @param templateName
	 * @return
	 */
	public String findByTenantIdAndTemplateName(@Param(value = "tenantId") String tenantId, @Param(value = "templateName") String templateName);
}
