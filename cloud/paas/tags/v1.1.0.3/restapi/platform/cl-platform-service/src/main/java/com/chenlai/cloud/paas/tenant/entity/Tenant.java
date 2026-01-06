/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.entity;

import java.sql.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 公司实体类
 * 
 * @author Lance.Lin
 *
 */
public class Tenant extends AbstractStaticEntity {

	private Integer tenantId;

	private String tenantCode;

	private String tenantShortCode;

	private String tenantName;

	private String shortName;

	private Date startDate;

	private Date endDate;

	private Integer status;

	private String contactman;

	private String legalPerson;

	private String officePhone;

	private String email;

	private String province;

	private String city;

	private String registedAddress;

	private String officeAddress;

	private String address;

	private String remark;

	private Integer appVersion;

	private String appLink;

	private String expressTraceUrl;

	private Integer manageDevice;

	private Integer ruleVersion;

	private String interfaceType;

	private String loginLogo;

	private String statusBarLogo;

	/**
	 * 获取公司ID主键（唯一）
	 *
	 * @return tenantId 公司ID主键（唯一）
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置公司ID主键（唯一）
	 * 
	 * @param tenantId 公司ID主键（唯一）
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取公司编号（严禁重复）
	 *
	 * @return tenantCode 公司编号（严禁重复）
	 */
	public String getTenantCode() {
		return tenantCode;
	}

	/**
	 * 设置公司编号（严禁重复）
	 * 
	 * @param tenantCode 公司编号（严禁重复）
	 */
	public void setTenantCode(String tenantCode) {
		this.tenantCode = tenantCode;
	}

	/**
	 * 获取公司名称（严禁重复）
	 *
	 * @return tenantName 公司名称（严禁重复）
	 */
	public String getTenantName() {
		return tenantName;
	}

	/**
	 * 设置公司名称（严禁重复）
	 * 
	 * @param tenantName 公司名称（严禁重复）
	 */
	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

	/**
	 * 获取简称
	 *
	 * @return shortName 简称
	 */
	public String getShortName() {
		return shortName;
	}

	/**
	 * 设置简称
	 * 
	 * @param shortName 简称
	 */
	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	/**
	 * 获取开始服务时间
	 *
	 * @return startDate 开始服务时间
	 */
	public Date getStartDate() {
		return startDate;
	}

	/**
	 * 设置开始服务时间
	 * 
	 * @param startDate 开始服务时间
	 */
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	/**
	 * 获取结束服务时间
	 *
	 * @return endDate 结束服务时间
	 */
	public Date getEndDate() {
		return endDate;
	}

	/**
	 * 设置结束服务时间
	 * 
	 * @param endDate 结束服务时间
	 */
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	/**
	 * 获取状态
	 *
	 * @return status 状态
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * 设置状态
	 * 
	 * @param status 状态
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * 获取联系人
	 *
	 * @return contactman 联系人
	 */
	public String getContactman() {
		return contactman;
	}

	/**
	 * 设置联系人
	 * 
	 * @param contactman 联系人
	 */
	public void setContactman(String contactman) {
		this.contactman = contactman;
	}

	/**
	 * 获取法人代表
	 *
	 * @return legalPerson 法人代表
	 */
	public String getLegalPerson() {
		return legalPerson;
	}

	/**
	 * 设置法人代表
	 * 
	 * @param legalPerson 法人代表
	 */
	public void setLegalPerson(String legalPerson) {
		this.legalPerson = legalPerson;
	}

	/**
	 * 获取办公电话
	 *
	 * @return officePhone 办公电话
	 */
	public String getOfficePhone() {
		return officePhone;
	}

	/**
	 * 设置办公电话
	 * 
	 * @param officePhone 办公电话
	 */
	public void setOfficePhone(String officePhone) {
		this.officePhone = officePhone;
	}

	/**
	 * 获取电子邮件
	 *
	 * @return email 电子邮件
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * 设置电子邮件
	 * 
	 * @param email 电子邮件
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * 获取省份编码
	 *
	 * @return province 省份编码
	 */
	public String getProvince() {
		return province;
	}

	/**
	 * 设置省份编码
	 * 
	 * @param province 省份编码
	 */
	public void setProvince(String province) {
		this.province = province;
	}

	/**
	 * 获取城市编码
	 *
	 * @return city 城市编码
	 */
	public String getCity() {
		return city;
	}

	/**
	 * 设置城市编码
	 * 
	 * @param city 城市编码
	 */
	public void setCity(String city) {
		this.city = city;
	}

	/**
	 * 获取注册地址
	 *
	 * @return registedAddress 注册地址
	 */
	public String getRegistedAddress() {
		return registedAddress;
	}

	/**
	 * 设置注册地址
	 * 
	 * @param registedAddress 注册地址
	 */
	public void setRegistedAddress(String registedAddress) {
		this.registedAddress = registedAddress;
	}

	/**
	 * 获取办公地址
	 *
	 * @return officeAddress 办公地址
	 */
	public String getOfficeAddress() {
		return officeAddress;
	}

	/**
	 * 设置办公地址
	 * 
	 * @param officeAddress 办公地址
	 */
	public void setOfficeAddress(String officeAddress) {
		this.officeAddress = officeAddress;
	}

	/**
	 * 获取地址
	 *
	 * @return address 地址
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * 设置地址
	 * 
	 * @param address 地址
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * 获取备注信息
	 *
	 * @return remark 备注信息
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注信息
	 * 
	 * @param remark 备注信息
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取租户代号： 用于系统单号的生成。 2-3位，仅英文字母组成。
	 *
	 * @return tenantShortCode 租户代号： 用于系统单号的生成。 2-3位，仅英文字母组成。
	 */
	public String getTenantShortCode() {
		return tenantShortCode;
	}

	/**
	 * 设置租户代号： 用于系统单号的生成。 2-3位，仅英文字母组成。
	 * 
	 * @param tenantShortCode 租户代号： 用于系统单号的生成。 2-3位，仅英文字母组成。
	 */
	public void setTenantShortCode(String tenantShortCode) {
		this.tenantShortCode = tenantShortCode;
	}

	/**
	 * 获取App版本信息
	 *
	 * @return appVersion App版本信息
	 */
	public Integer getAppVersion() {
		return appVersion;
	}

	/**
	 * 设置App版本信息
	 *
	 * @param appVersion App版本信息
	 */
	public void setAppVersion(Integer appVersion) {
		this.appVersion = appVersion;
	}

	/**
	 * 获取App升级版本地址
	 *
	 * @return appLink App升级版本地址
	 */
	public String getAppLink() {
		return appLink;
	}

	/**
	 * 设置App升级版本地址
	 *
	 * @param appLink App升级版本地址
	 */
	public void setAppLink(String appLink) {
		this.appLink = appLink;
	}

	/**
	 * 获取快件跟踪web service地址
	 *
	 * @return expressTraceUrl 快件跟踪web service地址
	 */
	public String getExpressTraceUrl() {
		return expressTraceUrl;
	}

	/**
	 * 设置快件跟踪web service地址
	 *
	 * @param expressTraceUrl 快件跟踪web service地址
	 */
	public void setExpressTraceUrl(String expressTraceUrl) {
		this.expressTraceUrl = expressTraceUrl;
	}

	/**
	 * 获取1：租户
	 *
	 * @return manageDevice 1：租户
	 */
	public Integer getManageDevice() {
		return manageDevice;
	}

	/**
	 * 设置1：租户
	 *
	 * @param manageDevice 1：租户
	 */
	public void setManageDevice(Integer manageDevice) {
		this.manageDevice = manageDevice;
	}

	/**
	 * 获取运单规则版本号
	 *
	 * @return ruleVersion 运单规则版本号
	 */
	public Integer getRuleVersion() {
		return ruleVersion;
	}

	/**
	 * 设置运单规则版本号
	 *
	 * @param ruleVersion 运单规则版本号
	 */
	public void setRuleVersion(Integer ruleVersion) {
		this.ruleVersion = ruleVersion;
	}

	/**
	 * 获取接口类:
	 *
	 * @return interfaceType 接口类:
	 */
	public String getInterfaceType() {
		return interfaceType;
	}

	/**
	 * 设置接口类:
	 *
	 * @param interfaceType 接口类:
	 */
	public void setInterfaceType(String interfaceType) {
		this.interfaceType = interfaceType;
	}

	/**
	 * 获取登录的图标地址
	 *
	 * @return loginLogo 登录的图标地址
	 */
	public String getLoginLogo() {
		return loginLogo;
	}

	/**
	 * 设置登录的图标地址
	 * 
	 * @param loginLogo 登录的图标地址
	 */
	public void setLoginLogo(String loginLogo) {
		this.loginLogo = loginLogo;
	}

	/**
	 * 获取状态栏图标地址
	 *
	 * @return statusBarLogo 状态栏图标地址
	 */
	public String getStatusBarLogo() {
		return statusBarLogo;
	}

	/**
	 * 设置状态栏图标地址
	 * 
	 * @param statusBarLogo 状态栏图标地址
	 */
	public void setStatusBarLogo(String statusBarLogo) {
		this.statusBarLogo = statusBarLogo;
	}

	@Override
	public String toString() {
		return "Tenant [tenantId=" + tenantId + ", tenantCode=" + tenantCode + ", status=" + status + "]";
	}
}
