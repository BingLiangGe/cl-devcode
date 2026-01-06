/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

import java.io.Serializable;
import java.util.HashMap;

/**
 * session中用户对象
 *
 * @author Henry.liu
 */
public class SessionUser extends HashMap<String, Object> implements Serializable {
	private static final long serialVersionUID = 1563066265802201380L;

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
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return (Integer) this.get("tenantId");
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.put("tenantId", tenantId);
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
	 * 获取所属网点
	 *
	 * @return branchCode 所属网点
	 */
	public String getBranchCode() {
		return (String) this.get("branchCode");
	}

	/**
	 * 设置所属网点
	 *
	 * @param branchCode 所属网点
	 */
	public void setBranchCode(String branchCode) {
		this.put("branchCode", branchCode);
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
	public void setUserId(Integer userId) {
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
	 * 获取登录用户名
	 *
	 * @return loginUser 登录用户名
	 */
	public String getLoginUser() {
		return (String) this.get("loginUser");
	}

	/**
	 * 设置登录用户名
	 *
	 * @param loginUser 登录用户名
	 */
	public void setLoginUser(String loginUser) {
		this.put("loginUser", loginUser);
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
	 * 获取当前用户所使用的客户端类型
	 *
	 * @return clientType 客户端类型
	 */
	public String getClientType() {
		return (String) this.get("clientType");
	}

	/**
	 * 设置当前用户所使用的客户端类型
	 *
	 * @param clientType 客户端类型
	 */
	public void setClientType(String clientType) {
		this.put("clientType", clientType);
	}

	/**
	 * 获取用户密码
	 *
	 * @return 用户密码
	 */
	public String getPassword() {
		return (String) this.get("password");
	}

	/**
	 * 设置用户密码
	 *
	 * @param 用户密码
	 */
	public void setPassword(String password) {
		this.put("password", password);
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
	 * 
	 * 获取当前用户产品编号
	 *
	 * @return
	 */
	public String getProductCode() {
		return (String) this.get("productCode");
	}

	/**
	 * 
	 * 设置 当前用户产品编号
	 *
	 * @return
	 */
	public void setProductCode(String productCode) {
		this.put("productCode", productCode);
	}

	/**
	 * 获取主单是否作为子单的标识1-是； 0-否
	 *
	 * @return asChildBill 主单是否作为子单的标识1-是； 0-否
	 */
	public Integer getAsChildBill() {
		return (Integer) this.get("asChildBill");
	}

	/**
	 * 设置主单是否作为子单的标识1-是； 0-否
	 *
	 * @param asChildBill 主单是否作为子单的标识1-是； 0-否
	 */
	public void setAsChildBill(Integer asChildBill) {
		this.put("asChildBill", asChildBill);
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
}
