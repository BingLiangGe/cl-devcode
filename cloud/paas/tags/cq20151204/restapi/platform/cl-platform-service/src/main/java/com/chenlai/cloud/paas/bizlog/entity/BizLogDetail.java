/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizlog.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 操作日志实体对象
 * 
 * @author vincent.deng
 */
public class BizLogDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = -7014960623546745553L;

	private Integer tenantId;

	private Integer logId;

	private String fieldCode;

	private String fieldValue;

	private String oldValue;

	/**
	 * 获取[oldValue]旧值
	 *
	 * @return oldValue [oldValue]旧值
	 */
	public String getOldValue() {
		return oldValue;
	}

	/**
	 * 设置[oldValue]旧值
	 * 
	 * @param oldValue [oldValue]旧值
	 */
	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	/**
	 * 获取tenantId#租户ID
	 *
	 * @return tenantId tenantId#租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置tenantId#租户ID
	 *
	 * @param tenantId tenantId#租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取logId# 操作日志ID
	 *
	 * @return logId logId#操作日志ID
	 */
	public Integer getLogId() {
		return logId;
	}

	/**
	 * 设置logId#操作日志ID
	 *
	 * @param logId logId#操作日志ID
	 */
	public void setLogId(Integer logId) {
		this.logId = logId;
	}

	/**
	 * 获取fieldcode#字段名
	 *
	 * @return fieldcode fieldcode#字段名
	 */

	public String getFieldCode() {
		return fieldCode;
	}

	/**
	 * 设置fieldcode#字段名
	 *
	 * @param fieldcode fieldcode#字段名
	 */
	public void setFieldCode(String fieldCode) {
		this.fieldCode = fieldCode;
	}

	/**
	 * 获取fieldvalue#租户ID
	 *
	 * @return fieldvalue fieldvalue#租户ID
	 */
	public String getFieldValue() {
		return fieldValue;
	}

	/**
	 * 设置fieldvalue#字段值
	 *
	 * @param fieldvalue fieldvalue#字段值
	 */
	public void setFieldValue(String fieldValue) {
		this.fieldValue = fieldValue;
	}

}
