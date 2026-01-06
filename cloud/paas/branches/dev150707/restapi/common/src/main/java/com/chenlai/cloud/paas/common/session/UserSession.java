/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.session;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/**
 * 用于存放用户的Session数据
 *
 * @author Tony.Tong
 */
public class UserSession extends HashMap<String, Object> implements Serializable {

	private static final long serialVersionUID = 3978303522071012869L;

	/**
	 * 获取用户session Id
	 *
	 * @return sessionId 用户session Id
	 */
	public String getSessionId() {
		return (String) this.get("sessionId");
	}

	/**
	 * 设置用户session Id
	 *
	 * @param sessionId 用户session Id
	 */
	public void setSessionId(String sessionId) {
		this.put("sessionId", sessionId);
	}

	/**
	 *
	 * 获取前端传入的产品编码
	 *
	 * @return
	 */
	public String getProductCode() {
		return (String) this.get("productCode");
	}

	/**
	 *
	 * 设置前端传入的产品编码
	 *
	 * @param productCode 前端传入的产品编码
	 */
	public void setProductCode(String productCode) {
		this.put("productCode", productCode);
	}

	/**
	 *
	 * 获取当前用户产品编号列表
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public List<String> getProductCodes() {
		return (List<String>) this.get("productCodes");
	}

	/**
	 *
	 * 设置 当前用户产品编号列表
	 *
	 * @return
	 */
	public void setProductCodes(List<String> productCodes) {
		this.put("productCodes", productCodes);
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return (Integer) this.get("tenantId");
	}

	/**
	 * 设置租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(int tenantId) {
		this.put("tenantId", tenantId);
	}

	/**
	 * 获取租户代号
	 *
	 * @return tenantCode 租户代号
	 */
	public String getTenantCode() {
		return (String) this.get("tenantCode");
	}

	/**
	 * 设置租户名称
	 *
	 * @param tenantName 租户名称
	 */
	public void setTenantCode(String tenantCode) {
		this.put("tenantCode", tenantCode);
	}

	/**
	 * 设置租户代号
	 *
	 * @param tenantShortCode 租户代号
	 */
	public void setTenantShortCode(String tenantShortCode) {
		this.put("tenantShortCode", tenantShortCode);
	}

	/**
	 * 获取租户简称
	 *
	 * @return tenantShortCode 租户简称
	 */
	public String getTenantShortCode() {
		return (String) this.get("tenantShortCode");
	}

	/**
	 * 获取租户名称
	 *
	 * @return tenantName 租户名称
	 */
	public String getTenantName() {
		return (String) this.get("tenantName");
	}

	/**
	 * 设置租户名称
	 *
	 * @param tenantName 租户名称
	 */
	public void setTenantName(String tenantName) {
		this.put("tenantName", tenantName);
	}

	/**
	 * 获取用户ID
	 *
	 * @return userId 用户ID
	 */
	public Integer getUserId() {
		return (Integer) this.get("userId");
	}

	/**
	 * 设置用户ID
	 *
	 * @param userId 用户ID
	 */
	public void setUserId(int userId) {
		this.put("userId", userId);
	}

	/**
	 * 获取用户编码
	 *
	 * @return userCode 用户编码
	 */
	public String getUserCode() {
		return (String) this.get("userCode");
	}

	/**
	 * 设置用户编码
	 *
	 * @param userCode 用户编码
	 */
	public void setUserCode(String userCode) {
		this.put("userCode", userCode);
	}

	/**
	 * 获取租户用户名
	 *
	 * @return userName 租户用户名
	 */
	public String getUserName() {
		return (String) this.get("userName");
	}

	/**
	 * 设置租户用户名
	 *
	 * @param userName 租户用户名
	 */
	public void setUserName(String userName) {
		this.put("userName", userName);
	}

	/**
	 * 获取是否超级管理员
	 *
	 * @return isAdmin 是否超级管理员
	 */
	public boolean isAdmin() {
		return (Boolean) this.get("isAdmin");
	}

	/**
	 * 设置是否超级管理员
	 *
	 * @param isAdmin 是否超级管理员
	 */
	public void setAdmin(boolean isAdmin) {
		this.put("isAdmin", isAdmin);
	}

	/**
	 * 获取用户类别
	 *
	 * @return userType [userType]
	 */
	public Integer getUserType() {
		return (Integer) this.get("userType");
	}

	/**
	 * 设置用户类别
	 *
	 * @param userType [userType]
	 */
	public void setUserType(Integer userType) {
		this.put("userType", userType);
	}

	/**
	 * 获取客户ID
	 *
	 * @return customerId [customerId]
	 */
	public Integer getCustomerId() {
		return (Integer) this.get("customerId");
	}

	/**
	 * 设置客户ID
	 *
	 * @param customerId [customerId]
	 */
	public void setCustomerId(Integer customerId) {
		this.put("customerId", customerId);
	}

	/**
	 * 获取员工id
	 *
	 * @return staffId 员工id
	 */
	public Integer getStaffId() {
		return (Integer) this.get("staffId");
	}

	/**
	 * 设置员工id
	 *
	 * @param staffId 员工id
	 */
	public void setStaffId(Integer staffId) {
		this.put("staffId", staffId);
	}

	/**
	 * 获取应用编码
	 *
	 * @return appCode 应用编码
	 */
	public String getAppCode() {
		return (String) this.get("appCode");
	}

	/**
	 * 设置应用编码
	 *
	 * @param appCode 应用编码
	 */
	public void setAppCode(String appCode) {
		this.put("appCode", appCode);
	}

	/**
	 * 获取分支机构编码
	 *
	 * @return branchCode 分支机构编码
	 */
	public String getBranchCode() {
		return (String) this.get("branchCode");
	}

	/**
	 * 设置分支机构编码
	 *
	 * @param branchCode 分支机构编码
	 */
	public void setBranchCode(String branchCode) {
		this.put("branchCode", branchCode);
	}

	/**
	 * 获取所属网点名称
	 *
	 * @return branchCode 所属网点名称
	 */
	public String getBranchName() {
		return (String) this.get("branchName");
	}

	/**
	 * 设置所属网点名称
	 *
	 * @param branchName 所属网点名称
	 */
	public void setBranchName(String branchName) {
		this.put("branchName", branchName);
	}

	/**
	 * 获取是否为财务中心
	 *
	 * @return isSettlementCenter 是否为财务中心
	 */
	public Integer getIsSettlementCenter() {
		return (Integer) this.get("isSettlementCenter");
	}

	/**
	 * 设置是否为财务中心
	 *
	 * @param isSettlementCenter 是否为财务中心
	 */
	public void setIsSettlementCenter(Integer isSettlementCenter) {
		this.put("isSettlementCenter", isSettlementCenter);
	}

	/**
	 * 获取财务网点编码
	 *
	 * @return settlementCenter 内部网点编码
	 */
	public String getSettlementCenter() {
		return (String) this.get("settlementCenter");
	}

	/**
	 * 设置财务网点编码
	 *
	 * @param settlementCenter 财务网点编码
	 */
	public void setSettlementCenter(String settlementCenter) {
		this.put("settlementCenter", settlementCenter);
	}

	/**
	 * 获取内部网点编码
	 *
	 * @return innerCode 内部网点编码
	 */
	public String getInnerCode() {
		return (String) this.get("innerCode");
	}

	/**
	 * 设置内部网点编码
	 *
	 * @param innerCode 内部网点编码
	 */
	public void setInnerCode(String innerCode) {
		this.put("innerCode", innerCode);
	}

	/**
	 * 获取网点类型 1- 总部 2- 中心；3- 一级网点；4- 二级网点；9- 同行
	 *
	 * @return branchType 网点类型 1- 总部 2- 中心；3- 一级网点；4- 二级网点；9- 同行
	 */
	public Integer getBranchType() {
		return (Integer) this.get("branchType");
	}

	/**
	 * 设置网点类型 1- 总部 2- 中心；3- 一级网点；4- 二级网点；9- 同行
	 *
	 * @param branchType 网点类型 1- 总部 2- 中心；3- 一级网点；4- 二级网点；9- 同行
	 */
	public void setBranchType(Integer branchType) {
		this.put("branchType", branchType);
	}

	/**
	 * 获取客户端类型
	 *
	 * @return clientType 客户端类型
	 */
	public String getClientType() {
		return (String) this.get("clientType");
	}

	/**
	 * 设置客户端类型
	 *
	 * @param clientType 客户端类型
	 */
	public void setClientType(String clientType) {
		this.put("clientType", clientType);
	}

	/**
	 * 获取PDA登录图标地址
	 *
	 * @return loginLogo PDA登录图标地址
	 */
	public String getLoginLogo() {
		return (String) this.get("loginLogo");
	}

	/**
	 * 设置PDA登录图标地址
	 *
	 * @param loginLogo PDA登录图标地址
	 */
	public void setLoginLogo(String loginLogo) {
		this.put("loginLogo", loginLogo);
	}

	/**
	 * 
	 * 设置文件上传地址
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年10月26日-下午4:14:06
	 * @param upAddress
	 */
	public void setFileUpAddress(String upAddress) {
		this.put("ofsserver", upAddress);
	}

	/**
	 * 获取文件上传地址
	 *
	 * @return ofsserver 文件上传地址
	 */
	public String getFileUpAddress() {
		return (String) this.get("ofsserver");
	}

	/**
	 * 
	 * 设置消息服务器地址
	 * 
	 * @param domainName 消息服务器地址
	 */
	public void setDomainName(String domainName) {
		this.put("domainName", domainName);
	}

	/**
	 * 获取消息服务器地址
	 *
	 * @return domainName 消息服务器地址
	 */
	public String getDomainName() {
		return (String) this.get("domainName");
	}

	/**
	 * 设置Mqtt连接的端口号
	 * 
	 * @param tcpPort Mqtt连接的端口号
	 */
	public void setTcpPort(Integer tcpPort) {
		this.put("tcpPort", tcpPort);
	}

	/**
	 * 获取Mqtt连接的端口号
	 *
	 * @return tcpPort Mqtt连接的端口号
	 */
	public Integer getTcpPort() {
		return (Integer) this.get("tcpPort");
	}

	/**
	 * 设置Http连接的端口号
	 * 
	 * @param httpPort Http连接的端口号
	 */
	public void setHttpPort(Integer httpPort) {
		this.put("httpPort", httpPort);
	}

	/**
	 * 获取Http连接的端口号
	 *
	 * @return httpPort Http连接的端口号
	 */
	public Integer getHttpPort() {
		return (Integer) this.get("httpPort");
	}

	/**
	 * 设置设备类型，如M.I、M.A等
	 * 
	 * @param deviceType 设备类型
	 */
	public void setDeviceType(String deviceType) {
		this.put("deviceType", deviceType);
	}

	/**
	 * 获取设备类型，如M.I、M.A等
	 *
	 * @return deviceType 设备类型
	 */
	public String getDeviceType() {
		return (String) this.get("deviceType");
	}

	/**
	 * 设置APP的推送设备号
	 * 
	 * @param pushAccount APP的推送设备号
	 */
	public void setPushAccount(String pushAccount) {
		this.put("pushAccount", pushAccount);
	}

	/**
	 * 获取APP的推送设备号
	 *
	 * @return pushAccount APP的推送设备号
	 */
	public String getPushAccount() {
		return (String) this.get("pushAccount");
	}
}
