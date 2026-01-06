/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.log.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 登录日志
 * 
 * @author lmiky.lin
 */
public class LoginLog extends AbstractStaticEntity {

	private static final long serialVersionUID = -8705229436619102873L;

	private Integer logId;

	private Integer tenantId;

	private Integer userId;

	private String userName;

	private String userCode;

	private Date loginTime;

	private Date logoutTime;

	private String productCode;

	private String token;

	private String clientIp;

	private String branchCode;

	private String pushAccount;

	private String clientType;

	/**
	 * 获取日志ID#自增长
	 *
	 * @return logId 获取日志ID#自增长
	 */
	public Integer getLogId() {
		return logId;
	}

	/**
	 * 设置 获取日志ID#自增长
	 * 
	 * @param logId 获取日志ID#自增长
	 */
	public void setLogId(Integer logId) {
		this.logId = logId;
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
	 * 获取用户ID
	 *
	 * @return userId 用户ID
	 */
	public Integer getUserId() {
		return userId;
	}

	/**
	 * 设置用户ID
	 * 
	 * @param userId 用户ID
	 */
	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	/**
	 * 获取用户名称
	 *
	 * @return userName 用户名称
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * 设置用户名称
	 * 
	 * @param userName 用户名称
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

	/**
	 * 获取用户编码
	 *
	 * @return userCode 用户编码
	 */
	public String getUserCode() {
		return userCode;
	}

	/**
	 * 设置用户编码
	 * 
	 * @param userCode 用户编码
	 */
	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

	/**
	 * 获取登录时间
	 *
	 * @return loginTime 登录时间
	 */
	public Date getLoginTime() {
		return loginTime;
	}

	/**
	 * 设置登录时间
	 * 
	 * @param loginTime 登录时间
	 */
	public void setLoginTime(Date loginTime) {
		this.loginTime = loginTime;
	}

	/**
	 * 获取退出时间
	 *
	 * @return logoutTime 退出时间
	 */
	public Date getLogoutTime() {
		return logoutTime;
	}

	/**
	 * 设置退出时间
	 * 
	 * @param logoutTime 退出时间
	 */
	public void setLogoutTime(Date logoutTime) {
		this.logoutTime = logoutTime;
	}

	/**
	 * 获取产品编码
	 *
	 * @return productCode 产品编码
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * 设置产品编码
	 * 
	 * @param productCode 产品编码
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	/**
	 * 获取会话令牌
	 *
	 * @return token 会话令牌
	 */
	public String getToken() {
		return token;
	}

	/**
	 * 设置会话令牌
	 * 
	 * @param token 会话令牌
	 */
	public void setToken(String token) {
		this.token = token;
	}

	/**
	 * 获取客户端IP
	 *
	 * @return clientIp 客户端IP
	 */
	public String getClientIp() {
		return clientIp;
	}

	/**
	 * 设置客户端IP
	 * 
	 * @param clientIp 客户端IP
	 */
	public void setClientIp(String clientIp) {
		this.clientIp = clientIp;
	}

	/**
	 * 获取网点编码
	 *
	 * @return branchCode 网点编码
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点编码
	 * 
	 * @param branchCode 网点编码
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取APP云推送唯一值
	 *
	 * @return pushAccount APP云推送唯一值
	 */
	public String getPushAccount() {
		return pushAccount;
	}

	/**
	 * 设置APP云推送唯一值
	 * 
	 * @param pushAccount APP云推送唯一值
	 */
	public void setPushAccount(String pushAccount) {
		this.pushAccount = pushAccount;
	}

	/**
	 * 获取客户端登录类型，B：浏览器，M.I：IOS手机客户端，M.A：Android手机客户端
	 *
	 * @return clientType 客户端登录类型，B：浏览器，M.I：IOS手机客户端，M.A：Android手机客户端
	 */
	public String getClientType() {
		return clientType;
	}

	/**
	 * 设置客户端登录类型，B：浏览器，M.I：IOS手机客户端，M.A：Android手机客户端
	 * 
	 * @param clientType 客户端登录类型，B：浏览器，M.I：IOS手机客户端，M.A：Android手机客户端
	 */
	public void setClientType(String clientType) {
		this.clientType = clientType;
	}

}
