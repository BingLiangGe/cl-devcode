/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.report.entity;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

//@@check 注释不规范或缺失（类或者方法） - Tony
/**
 * 报表模板实体类
 *
 * @author Bill XU
 *
 */
public class ReportTemplate extends AbstractStaticEntity {

	private static final long serialVersionUID = 5535829235663966031L;

	private Integer reportTemplateId;

	private Integer tenantId;

	private String templateName;

	private String masterDataSet;

	private String tableRelationShip;

	private Integer createdBy;

	private Date createTime;

	private String templateXml;

	private List<String> tableNames;

	private Map<String, List<DBDataField>> tableAndColumsn;

	private Map<String, String> userDefinedColums = new HashMap<String, String>();

	public Integer getReportTemplateId() {
		return reportTemplateId;
	}

	public void setReportTemplateId(Integer reportTemplateId) {
		this.reportTemplateId = reportTemplateId;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getTemplateName() {
		return templateName;
	}

	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}

	public String getMasterDataSet() {
		return masterDataSet;
	}

	public void setMasterDataSet(String masterDataSet) {
		this.masterDataSet = masterDataSet;
	}

	public String getTableRelationShip() {
		return tableRelationShip;
	}

	public void setTableRelationShip(String tableRelationShip) {
		this.tableRelationShip = tableRelationShip;
	}

	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	public String getTemplateXml() {
		return templateXml;
	}

	public void setTemplateXml(String templateXml) {
		this.templateXml = templateXml;
	}

	public List<String> getTableNames() {
		return tableNames;
	}

	public void setTableNames(List<String> tableNames) {
		this.tableNames = tableNames;
	}

	public Map<String, List<DBDataField>> getTableAndColumsn() {
		return tableAndColumsn;
	}

	public void setTableAndColumsn(Map<String, List<DBDataField>> tableAndColumsn) {
		this.tableAndColumsn = tableAndColumsn;
	}

	public Map<String, String> getUserDefinedColums() {
		return userDefinedColums;
	}

	public void setUserDefinedColums(Map<String, String> userDefinedColums) {
		this.userDefinedColums = userDefinedColums;
	}

}
