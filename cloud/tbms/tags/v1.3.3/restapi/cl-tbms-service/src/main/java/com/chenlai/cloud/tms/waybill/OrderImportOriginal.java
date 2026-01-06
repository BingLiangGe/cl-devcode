/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 原始的运单导入模板表
 * 
 * @author wolf.lang
 */
public class OrderImportOriginal extends DynamicEntity {
	private static final long serialVersionUID = -3842416121268850938L;

	/**
	 * 获取模板ID，主键自增长
	 *
	 * @return originalId 模板ID，主键自增长
	 */
	public Integer getOriginalId() {
		return this.getValue("originalId");
	}

	/**
	 * 设置模板ID，主键自增长
	 * 
	 * @param setId 模板ID，主键自增长
	 */
	public void setOriginalId(Integer originalId) {
		this.setValue("originalId", originalId);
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
}
