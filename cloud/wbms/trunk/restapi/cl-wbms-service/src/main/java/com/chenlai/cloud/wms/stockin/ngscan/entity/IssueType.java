/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.ngscan.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

public class IssueType extends AbstractStaticEntity {
	private Integer isSueId;

	private Integer tenantId;

	private String isSueCode;

	private String isSueDesc;

	/**
	 * 获取主键
	 *
	 * @return isSueId [主键]
	 */
	public Integer getIsSueId() {
		return isSueId;
	}

	/**
	 * 设置主键
	 *
	 * @param isSueId [主键]
	 */
	public void setIsSueId(Integer isSueId) {
		this.isSueId = isSueId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId [租户id]
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId [租户id]
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取问题码
	 *
	 * @return isSueCode [问题码]
	 */
	public String getIsSueCode() {
		return isSueCode;
	}

	/**
	 * 设置问题码
	 *
	 * @param isSueCode [问题码]
	 */
	public void setIsSueCode(String isSueCode) {
		this.isSueCode = isSueCode;
	}

	/**
	 * 获取问题原因
	 *
	 * @return isSueDesc [问题原因]
	 */
	public String getIsSueDesc() {
		return isSueDesc;
	}

	/**
	 * 设置问题原因
	 *
	 * @param isSueDesc [问题原因]
	 */
	public void setIsSueDesc(String isSueDesc) {
		this.isSueDesc = isSueDesc;
	}
}