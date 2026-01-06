/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 配载线路动态实体
 * 
 * @author infi.wang
 */
public class StowagEviaRoutesDynamic extends DynamicEntity {

	private static final long serialVersionUID = -7890837850148542259L;

	/**
	 * 获取租户ID
	 *
	 * @return getValue("tenantId 租户ID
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
	 * 获取配载单号
	 *
	 * @return getValue("stowageNo 配载单号
	 */
	public String getStowageNo() {
		return getValue("stowageNo");
	}

	/**
	 * 设置配载单号
	 * 
	 * @param stowageNo 配载单号
	 */
	public void setStowageNo(String stowageNo) {
		this.setValue("stowageNo", stowageNo);
	}

	/**
	 * 获取网点编号
	 *
	 * @return getValue("branchCode 网点编号
	 */
	public String getBranchCode() {
		return getValue("branchCode");
	}

	/**
	 * 设置网点编号
	 * 
	 * @param stowageNo 网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.setValue("branchCode", branchCode);
	}

	/**
	 * 获取支付金额
	 *
	 * @return getValue("needPay 支付金额
	 */
	public String getNeedPay() {
		return getValue("needPay");
	}

	/**
	 * 设置支付金额
	 * 
	 * @param stowageNo 支付金额
	 */
	public void setNeedPay(String needPay) {
		this.setValue("needPay", needPay);
	}
}
