/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.report.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

//@@check 注释不规范或缺失（类或者方法） - Tony
/**
 * 报表模板使用的table
 *
 * @author Bill XU
 *
 */
public class ReportTemplateTable extends AbstractStaticEntity {

	private static final long serialVersionUID = 576671426076692806L;

	private Integer userDefinedFieldId;

	private Integer reportTemplateId;

	private String tableName;

	private String alias;

	private boolean isMaster;

	public Integer getUserDefinedFieldId() {
		return userDefinedFieldId;
	}

	public void setUserDefinedFieldId(Integer userDefinedFieldId) {
		this.userDefinedFieldId = userDefinedFieldId;
	}

	public Integer getReportTemplateId() {
		return reportTemplateId;
	}

	public void setReportTemplateId(Integer reportTemplateId) {
		this.reportTemplateId = reportTemplateId;
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public boolean isMaster() {
		return isMaster;
	}

	public void setMaster(boolean isMaster) {
		this.isMaster = isMaster;
	}

}
