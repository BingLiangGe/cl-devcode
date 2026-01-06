/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.tenantsetting;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 租户参数设置实体类
 * 
 * @author jerry.chen
 */
public class TenantSetting extends AbstractStaticEntity {

	private static final long serialVersionUID = 7448775633284673496L;

	private Integer tenantId;

	private Integer scanChildBillType;

	private Integer goodsArrivalType;

	private Integer ruleVersion;

	private String expressTraceUrl;

	private Integer manageDevice;

	private String interfaceType;

	private Integer asChildBill;

	private Integer appVersion;

	private String appLink;

	/**
	 * 获取 租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取 子单扫描设置
	 *
	 * @return scanChildBillType 子单扫描设置
	 */
	public Integer getScanChildBillType() {
		return scanChildBillType;
	}

	/**
	 * 设置 子单扫描设置
	 *
	 * @param scanChildBillType 子单扫描设置
	 */
	public void setScanChildBillType(Integer scanChildBillType) {
		this.scanChildBillType = scanChildBillType;
	}

	/**
	 * 获取 先到货确认
	 *
	 * @return goodsArrivalType 先到货确认
	 */
	public Integer getGoodsArrivalType() {
		return goodsArrivalType;
	}

	/**
	 * 设置 先到货确认
	 *
	 * @param goodsArrivalType 先到货确认
	 */
	public void setGoodsArrivalType(Integer goodsArrivalType) {
		this.goodsArrivalType = goodsArrivalType;
	}

	/**
	 * 获取 运单规则版本号
	 *
	 * @return ruleVersion 运单规则版本号
	 */
	public Integer getRuleVersion() {
		return ruleVersion;
	}

	/**
	 * 设置 运单规则版本号
	 *
	 * @param ruleVersion 运单规则版本号
	 */
	public void setRuleVersion(Integer ruleVersion) {
		this.ruleVersion = ruleVersion;
	}

	/**
	 * 获取 快件跟踪web service地址
	 *
	 * @return expressTraceUrl 快件跟踪web service地址
	 */
	public String getExpressTraceUrl() {
		return expressTraceUrl;
	}

	/**
	 * 设置 快件跟踪web service地址
	 *
	 * @param expressTraceUrl 快件跟踪web service地址
	 */
	public void setExpressTraceUrl(String expressTraceUrl) {
		this.expressTraceUrl = expressTraceUrl;
	}

	/**
	 * 获取 设备管理状态：1启用 0禁用
	 *
	 * @return manageDevice 设备管理状态：1启用 0禁用
	 */
	public Integer getManageDevice() {
		return manageDevice;
	}

	/**
	 * 设置 设备管理状态：1启用 0禁用
	 *
	 * @param manageDevice 设备管理状态：1启用 0禁用
	 */
	public void setManageDevice(Integer manageDevice) {
		this.manageDevice = manageDevice;
	}

	/**
	 * 获取 接口类型
	 *
	 * @return interfaceType 接口类型
	 */
	public String getInterfaceType() {
		return interfaceType;
	}

	/**
	 * 设置 接口类型
	 *
	 * @param interfaceType 接口类型
	 */
	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	/**
	 * 获取 主单作为子单
	 *
	 * @return asChildBill 主单作为子单
	 */
	public Integer getAsChildBill() {
		return asChildBill;
	}

	/**
	 * 设置 主单作为子单
	 *
	 * @param asChildBill 主单作为子单
	 */
	public void setAsChildBill(Integer asChildBill) {
		this.asChildBill = asChildBill;
	}

	/**
	 * 获取 App版本信息
	 *
	 * @return appVersion App版本信息
	 */
	public Integer getAppVersion() {
		return appVersion;
	}

	/**
	 * 设置 App版本信息
	 *
	 * @param appVersion App版本信息
	 */
	public void setAppVersion(Integer appVersion) {
		this.appVersion = appVersion;
	}

	/**
	 * 获取 App升级版本地址
	 *
	 * @return appLink App升级版本地址
	 */
	public String getAppLink() {
		return appLink;
	}

	/**
	 * 设置 App升级版本地址
	 *
	 * @param appLink App升级版本地址
	 */
	public void setAppLink(String appLink) {
		this.appLink = appLink;
	}
}
