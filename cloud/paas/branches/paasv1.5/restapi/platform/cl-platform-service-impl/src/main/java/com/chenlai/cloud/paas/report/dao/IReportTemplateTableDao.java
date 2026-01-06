/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.report.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.report.entity.ReportTemplateTable;

/**
 * 报表模板DAO
 *
 * @author Bill XU
 *
 */
public interface IReportTemplateTableDao extends IPaasMarker {

	// @@check 缺失tenantid参数 - Tony
	public List<ReportTemplateTable> getReportTemplateTableByTenantId(@Param(value = "templateId") String templateId);

}
