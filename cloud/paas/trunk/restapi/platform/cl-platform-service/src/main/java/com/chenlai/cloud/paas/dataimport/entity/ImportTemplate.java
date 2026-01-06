/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.dataimport.entity;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 导入模板设置表实体类（动态）
 * 
 * @author Lance.Lin
 */
public class ImportTemplate extends DynamicEntity {

	private static final long serialVersionUID = 379357256592585391L;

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
	 * 获取业务对象编码
	 *
	 * @return boCode 业务对象编码
	 */
	public String getBoCode() {
		return this.getValue("boCode");
	}

	/**
	 * 设置业务对象编码
	 *
	 * @param boCode 业务对象编码
	 */
	public void setBoCode(String boCode) {
		this.setValue("boCode", boCode);
	}

	/**
	 * 获取附加字段1
	 *
	 * @return addfield1 附加字段1
	 */
	public String getAddfield1() {
		return this.getValue("addfield1");
	}

	/**
	 * 设置附加字段1
	 *
	 * @param addfield1 附加字段1
	 */
	public void setAddfield1(String addfield1) {
		this.setValue("addfield1", addfield1);
	}

	/**
	 * 获取附加字段2
	 *
	 * @return addfield2 附加字段2
	 */
	public String getAddfield2() {
		return this.getValue("addfield2");
	}

	/**
	 * 设置附加字段2
	 *
	 * @param addfield2 附加字段2
	 */
	public void setAddfield2(String addfield2) {
		this.setValue("addfield2", addfield2);
	}

	/**
	 * 获取附加字段3
	 *
	 * @return addfield3 附加字段3
	 */
	public String getAddfield3() {
		return this.getValue("addfield3");
	}

	/**
	 * 设置附加字段3
	 *
	 * @param addfield3 附加字段3
	 */
	public void setAddfield3(String addfield3) {
		this.setValue("addfield3", addfield3);
	}

	/**
	 * 获取业务对象编码集合
	 *
	 * @return boCodes 业务对象编码集合
	 */
	public List<String> getBoCodes() {
		return this.getValue("boCodes");
	}

	/**
	 * 设置业务对象编码集合
	 * 
	 * @param boCodes 业务对象编码集合
	 */
	public void setBoCodes(List<String> boCodes) {
		this.setValue("boCodes", boCodes);
	}
}
