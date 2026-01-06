/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.report.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

//@@check 注释不规范或缺失（类或者方法） - Tony
/**
 * 模板用户自定义field
 *
 * @author Bill XU
 *
 */
public class UserDefinedField extends AbstractStaticEntity {

	private static final long serialVersionUID = 7015913914032465254L;

	private Integer reportTemplateDetailId;

	private Integer reportTemplateId;

	private String userDefinedFieldName;

	private String userDefinedFieldValue;

	public Integer getReportTemplateDetailId() {
		return reportTemplateDetailId;
	}

	public void setReportTemplateDetailId(Integer reportTemplateDetailId) {
		this.reportTemplateDetailId = reportTemplateDetailId;
	}

	public Integer getReportTemplateId() {
		return reportTemplateId;
	}

	public void setReportTemplateId(Integer reportTemplateId) {
		this.reportTemplateId = reportTemplateId;
	}

	public String getUserDefinedFieldName() {
		return userDefinedFieldName;
	}

	public void setUserDefinedFieldName(String userDefinedFieldName) {
		this.userDefinedFieldName = userDefinedFieldName;
	}

	public String getUserDefinedFieldValue() {
		return userDefinedFieldValue;
	}

	public void setUserDefinedFieldValue(String userDefinedFieldValue) {
		this.userDefinedFieldValue = userDefinedFieldValue;
	}

}
