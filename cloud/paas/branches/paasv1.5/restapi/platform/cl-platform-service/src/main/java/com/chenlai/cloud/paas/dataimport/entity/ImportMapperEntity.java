/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.dataimport.entity;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 导入字段映射表，用于映射字段和导入文件的列头实体类(动态)
 * 
 * @author Lance.Lin
 */
public class ImportMapperEntity extends DynamicEntity {

	private static final long serialVersionUID = 8000509989669867785L;

	/**
	 * 获取租户编号
	 *
	 * @return tenantId 租户编号
	 */
	public Integer getTenantId() {
		return this.getValue("tenantId");
	}

	/**
	 * 设置租户编号
	 * 
	 * @param tenantId 租户编号
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取导入模板ID
	 *
	 * @return importId 导入模板ID
	 */
	public Integer getImportId() {
		return this.getValue("importId");
	}

	/**
	 * 设置导入模板ID
	 *
	 * @param importId 导入模板ID
	 */
	public void setImportId(Integer importId) {
		this.setValue("importId", importId);
	}

	/**
	 * 获取字段编码
	 *
	 * @return fieldCode 字段编码
	 */
	public String getFieldCode() {
		return this.getValue("fieldCode");
	}

	/**
	 * 设置字段编码
	 *
	 * @param fieldCode 字段编码
	 */
	public void setFieldCode(String fieldCode) {
		this.setValue("fieldCode", fieldCode);
	}

	/**
	 * 获取导入文件列头
	 *
	 * @return importHeader 导入文件列头
	 */
	public String getImportHeader() {
		return this.getValue("importHeader");
	}

	/**
	 * 设置导入文件列头
	 *
	 * @param importHeader 导入文件列头
	 */
	public void setImportHeader(String importHeader) {
		this.setValue("importHeader", importHeader);
	}

	/**
	 * 获取转换器#字段值得转换需在代码里定义好，这里只是配置转换器的名称
	 *
	 * @return converter 转换器#字段值得转换需在代码里定义好，这里只是配置转换器的名称
	 */
	public String getConverter() {
		return this.getValue("converter");
	}

	/**
	 * 设置转换器#字段值得转换需在代码里定义好，这里只是配置转换器的名称
	 *
	 * @param converter 转换器#字段值得转换需在代码里定义好，这里只是配置转换器的名称
	 */
	public void setConverter(String converter) {
		this.setValue("converter", converter);
	}

	/**
	 * 获取#转换器参数#比如：转换日期时日期格式
	 *
	 * @return converterArgs #转换器参数#比如：转换日期时日期格式
	 */
	public String getConverterArgs() {
		return this.getValue("converterArgs");
	}

	/**
	 * 设置#转换器参数#比如：转换日期时日期格式
	 *
	 * @param converterArgs #转换器参数#比如：转换日期时日期格式
	 */
	public void setConverterArgs(String converterArgs) {
		this.setValue("converterArgs", converterArgs);
	}
}
