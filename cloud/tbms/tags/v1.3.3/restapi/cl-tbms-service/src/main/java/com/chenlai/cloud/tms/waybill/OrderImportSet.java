/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.Date;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 运单导入设置实体类
 * 
 * @author wolf.lang
 */
public class OrderImportSet extends DynamicEntity {
	private static final long serialVersionUID = -4260622672546598640L;

	/**
	 * 获取模板ID，主键自增长
	 *
	 * @return setId 模板ID，主键自增长
	 */
	public Integer getSetId() {
		return this.getValue("setId");
	}

	/**
	 * 设置模板ID，主键自增长
	 * 
	 * @param setId 模板ID，主键自增长
	 */
	public void setSetId(Integer setId) {
		this.setValue("setId", setId);
	}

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
	 * 获取客户编号
	 *
	 * @return customerId 客户编号
	 */
	public Integer getCustomerId() {
		return this.getValue("customerId");
	}

	/**
	 * 设置客户编号
	 * 
	 * @param customerId 客户编号
	 */
	public void setCustomerId(Integer customerId) {
		this.setValue("customerId", customerId);
	}

	/**
	 * 获取单据类型：1-订单； 2-运单 注：与基础资料中的单据类型无关
	 *
	 * @return orderType 单据类型：1-订单； 2-运单 注：与基础资料中的单据类型无关
	 */
	public Integer getOrderType() {
		return this.getValue("orderType");
	}

	/**
	 * 设置单据类型：1-订单； 2-运单 注：与基础资料中的单据类型无关
	 * 
	 * @param orderType 单据类型：1-订单； 2-运单 注：与基础资料中的单据类型无关
	 */
	public void setOrderType(Integer orderType) {
		this.setValue("orderType", orderType);
	}

	/**
	 * 获取表头名称
	 *
	 * @return headName 表头名称
	 */
	public String getHeadName() {
		return this.getValue("headName");
	}

	/**
	 * 设置表头名称
	 * 
	 * @param headName 表头名称
	 */
	public void setHeadName(String headName) {
		this.setValue("headName", headName);
	}

	/**
	 * 获取字段名称
	 *
	 * @return fieldName 字段名称
	 */
	public String getFieldName() {
		return this.getValue("fieldName");
	}

	/**
	 * 设置字段名称
	 * 
	 * @param fieldName 字段名称
	 */
	public void setFieldName(String fieldName) {
		this.setValue("fieldName", fieldName);
	}

	/**
	 * 获取操作人编号
	 *
	 * @return creator 操作人编号
	 */
	public Integer getCreator() {
		return this.getValue("creator");
	}

	/**
	 * 设置操作人编号
	 * 
	 * @param creator 操作人编号
	 */
	public void setCreator(Integer creator) {
		this.setValue("creator", creator);
	}

	/**
	 * 获取操作时间
	 *
	 * @return createTime 操作时间
	 */
	public Date getCreateTime() {
		return this.getValue("createTime");
	}

	/**
	 * 设置操作时间
	 * 
	 * @param createTime 操作时间
	 */
	public void setCreateTime(Date createTime) {
		this.setValue("createTime", createTime);
	}
}
