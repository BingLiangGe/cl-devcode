/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.entity;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 版本变更的实体类
 *
 * @auther Terry.Zhong
 */
public class ChangeVersion extends DynamicEntity {

	private static final long serialVersionUID = 5084520405091689033L;

	/**
	 *
	 * 构造函数
	 *
	 */
	public ChangeVersion() {
		super();
	}

	/**
	 *
	 * 构造函数
	 *
	 * @param entity 动态实体基类
	 */
	public ChangeVersion(IDynamicEntity entity) {
		super(entity);
	}

	/**
	 * 获取租户ID
	 *
	 * @return 租户ID
	 */
	public Integer getTenantId() {
		return getValue("tenantId");
	}

	/**
	 * 设置租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取业务对象编码
	 *
	 * @return 业务对象编码
	 */
	public String getBoCode() {
		return getValue("boCode");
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
	 * 获取版本号
	 *
	 * @return 版本号
	 */
	public Integer getVersion() {
		return getValue("version");
	}

	/**
	 * 设置版本号
	 *
	 * @param version 版本号
	 */
	public void setVersion(Integer version) {
		this.setValue("version", version);
	}

	/**
	 * 获取产品代码
	 *
	 * @return 产品代码
	 */
	public String getProductCode() {
		return getValue("productCode");
	}

	/**
	 * 设置产品代码
	 *
	 * @param productCode 产品代码
	 */
	public void setProductCode(String productCode) {
		this.setValue("productCode", productCode);
	}
}
