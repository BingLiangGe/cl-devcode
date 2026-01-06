/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.tenant;

import com.chenlai.cloud.ems.basicdata.AbstractModel;

/**
 *  租户-查询条件model
 * 
 * @auther swing.luo	
 */
public class TenantModel extends AbstractModel {
	
	/**
	 * 租户名称
	 */
	private String tenantName;

	/**
	 * 合作状态
	 */
	private Integer status;
	
	public String getTenantName() {
		return tenantName;
	}

	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}
	
}

