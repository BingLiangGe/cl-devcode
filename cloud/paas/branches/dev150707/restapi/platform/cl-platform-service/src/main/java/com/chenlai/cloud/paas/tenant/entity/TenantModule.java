/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.entity;

/**
 * 租户模块，已购买的业务对象和动作
 * 
 * @author swing.luo
 */
public class TenantModule {

	private Integer moduleId;

	private Integer tenantId;

	private String boCode;

	private String ActionCode;

	/**
	 * 获取模块主键
	 *
	 * @return moduleid 模块主键
	 */
	public Integer getModuleId() {
		return moduleId;
	}

	/**
	 * 设置模块主键
	 *
	 * @param moduleid 模块主键
	 */
	public void setModuleid(Integer moduleId) {
		this.moduleId = moduleId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantid 租户id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantid 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取业务对象编号
	 *
	 * @return boCode 业务对象编号
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置业务对象编号
	 *
	 * @param boCode 业务对象编号
	 */
	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	/**
	 * 获取业务动作编号
	 *
	 * @return ActionCode 业务动作编号
	 */
	public String getActionCode() {
		return ActionCode;
	}

	/**
	 * 设置业务动作编号
	 *
	 * @param ActionCode 业务动作编号
	 */
	public void setActionCode(String ActionCode) {
		this.ActionCode = ActionCode;
	}
}
