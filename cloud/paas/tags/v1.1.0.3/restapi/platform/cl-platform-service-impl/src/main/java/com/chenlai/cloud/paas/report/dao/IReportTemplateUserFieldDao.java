/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.report.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.report.entity.UserDefinedField;

/**
 * 用户自定义字段DAO
 *
 * @author Bill XU
 *
 */
public interface IReportTemplateUserFieldDao extends IPaasMarker {

	public List<UserDefinedField> getUserDefinedFieldByTemplateId(@Param(value = "templateId") String templateId);

}
