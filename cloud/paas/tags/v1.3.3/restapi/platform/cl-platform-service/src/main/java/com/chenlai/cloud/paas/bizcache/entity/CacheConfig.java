/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 保存缓存配置表的实体对象
 *
 * @auther Terry.Zhong
 */
public class CacheConfig extends AbstractStaticEntity {

	private static final long serialVersionUID = -4444277299938984714L;

	private Integer tenantId;

	private String boCode;

	private String location;

	private Integer updateAlone;

	private String includeFields;

	private String excludeFields;

	public CacheConfig() {
		super();
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取业务对象编码
	 *
	 * @return boCode 业务对象编码
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置业务对象编码
	 *
	 * @param boCode 业务对象编码
	 */
	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	/**
	 * 获取Cache的位置：0-Server端，1-Browser端，2-Android端
	 *
	 * @return location Cache的位置：0-Server端，1-Browser端，2-Android端
	 */
	public String getLocation() {
		return location;
	}

	/**
	 * 设置Cache的位置：0-Server端，1-Browser端，2-Android端
	 *
	 * @param location Cache的位置：0-Server端，1-Browser端，2-Android端
	 */
	public void setLocation(String location) {
		this.location = location;
	}

	/**
	 * 获取是否需要单独更新，多个字段之间用逗号分隔
	 *
	 * @return updateAlone 是否需要单独更新
	 */
	public Integer getUpdateAlone() {
		return updateAlone;
	}

	/**
	 * 设置是否需要单独更新，多个字段之间用逗号分隔
	 *
	 * @param updateAlone 是否需要单独更新
	 */
	public void setUpdateAlone(Integer updateAlone) {
		this.updateAlone = updateAlone;
	}

	/**
	 * 获取需缓存的字段列表，多个字段之间用逗号分隔
	 *
	 * @return includeFields 需缓存的字段列表
	 */
	public final String getIncludeFields() {
		return includeFields;
	}

	/**
	 * 设置需缓存的字段列表，多个字段之间用逗号分隔
	 *
	 * @param includeFields 需缓存的字段列表
	 */
	public final void setIncludeFields(String includeFields) {
		this.includeFields = includeFields;
	}

	/**
	 * 获取无需缓存的字段列表，多个字段之间用逗号分隔
	 *
	 * @return excludeFields 无需缓存的字段列表
	 */
	public final String getExcludeFields() {
		return excludeFields;
	}

	/**
	 * 设置无需缓存的字段列表，多个字段之间用逗号分隔
	 *
	 * @param excludeFields 无需缓存的字段列表
	 */
	public final void setExcludeFields(String excludeFields) {
		this.excludeFields = excludeFields;
	}

}
