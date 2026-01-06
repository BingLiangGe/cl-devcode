/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.user;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 用户实体类
 *
 * @author Henry.liu
 */
public class User extends AbstractStaticEntity {
	private static final long serialVersionUID = -4144168507536812078L;

	/* 用户类别 */
	public static final int USER_TYPE_USER = 0; // 租户内部用户

	public static final int USER_TYPE_CONSUMER = 1; // 租户客户用户

	private Integer userId;

	private Integer tenantId;

	private Integer userType;

	private Integer staffId;

	private Integer customerId;

	private String userCode;

	private String userName;

	private String password;

	private String branchCode;

	private String tel;

	private String computerMarkup;

	private Integer computerMarkupEnabled;

	private String remark;

	private Integer isEnabled;

	private String innerCode;

	private Integer isAdmin;

	private String oldPassword;

	private String confirmPassword;

	private String pushAccount;

	/**
	 * 获取内部区域编码
	 *
	 * @return innerCode 内部区域编码
	 */
	public String getInnerCode() {
		return innerCode;
	}

	/**
	 * 设置内部区域编码
	 *
	 * @param innerCode 内部区域编码
	 */
	public void setInnerCode(String innerCode) {
		this.innerCode = innerCode;
	}

	/**
	 * 获取用户自增长ID
	 *
	 * @return userId 用户自增长ID
	 */
	public Integer getUserId() {
		return userId;
	}

	/**
	 * 设置用户自增长ID
	 *
	 * @param userId 用户自增长ID
	 */
	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	/**
	 * 获取公司ID
	 *
	 * @return tenantId 公司ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置公司ID
	 *
	 * @param tenantId 公司ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取用户类别
	 *
	 * @return userType [userType]
	 */
	public Integer getUserType() {
		return userType;
	}

	/**
	 * 设置用户类别
	 * 
	 * @param userType [userType]
	 */
	public void setUserType(Integer userType) {
		this.userType = userType;
	}

	/**
	 * 获取员工ID
	 *
	 * @return staffId 员工ID
	 */
	public Integer getStaffId() {
		return staffId;
	}

	/**
	 * 设置员工ID
	 *
	 * @param staffId 员工ID
	 */
	public void setStaffId(Integer staffId) {
		this.staffId = staffId;
	}

	/**
	 * 获取客户ID
	 *
	 * @return customerId [customerId]
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置客户ID
	 * 
	 * @param customerId [customerId]
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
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
	 * 获取用户名
	 *
	 * @return userName 用户名
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * 设置用户名
	 *
	 * @param userName 用户名
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

	/**
	 * 获取密码
	 *
	 * @return password 密码
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * 设置密码
	 *
	 * @param password 密码
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * 获取所属网点
	 *
	 * @return branchCode 所属网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置所属网点
	 *
	 * @param branchCode 所属网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取电话号码
	 *
	 * @return tel 电话号码
	 */
	public String getTel() {
		return tel;
	}

	/**
	 * 设置电话号码
	 *
	 * @param tel 电话号码
	 */
	public void setTel(String tel) {
		this.tel = tel;
	}

	/**
	 * 获取计算机标识
	 *
	 * @return computerMarkup 计算机标识
	 */
	public String getComputerMarkup() {
		return computerMarkup;
	}

	/**
	 * 设置计算机标识
	 *
	 * @param computerMarkup 计算机标识
	 */
	public void setComputerMarkup(String computerMarkup) {
		this.computerMarkup = computerMarkup;
	}

	/**
	 * 获取计算机启用标识
	 *
	 * @return computerMarkupEnabled 计算机启用标识
	 */
	public Integer getComputerMarkupEnabled() {
		return computerMarkupEnabled;
	}

	/**
	 * 设置计算机启用标识 1- 已启用；0- 未启用。 默认为0
	 *
	 * @param computerMarkupEnabled 计算机启用标识
	 */
	public void setComputerMarkupEnabled(Integer computerMarkupEnabled) {
		this.computerMarkupEnabled = computerMarkupEnabled;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注
	 *
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取是否启用
	 *
	 * @return isEnabled 是否启用
	 */
	public Integer getIsEnabled() {
		return isEnabled;
	}

	/**
	 * 设置是否启用
	 *
	 * @param isEnabled 是否启用
	 */
	public void setIsEnabled(Integer isEnabled) {
		this.isEnabled = isEnabled;
	}

	/**
	 * 获取是否管理员#可选值：0-普通用户，1-管理员，管理员可创建用户，授权
	 *
	 * @return isAdmin 是否管理员#可选值：0-普通用户，1-管理员，管理员可创建用户，授权
	 */
	public Integer getIsAdmin() {
		return isAdmin;
	}

	/**
	 * 设置是否管理员#可选值：0-普通用户，1-管理员，管理员可创建用户，授权
	 *
	 * @param isAdmin 是否管理员#可选值：0-普通用户，1-管理员，管理员可创建用户，授权
	 */
	public void setIsAdmin(Integer isAdmin) {
		this.isAdmin = isAdmin;
	}

	/**
	 * 获取旧密码
	 *
	 * @return oldPassword 旧密码
	 */
	public String getOldPassword() {
		return oldPassword;
	}

	/**
	 * 设置旧密码
	 * 
	 * @param oldPassword 旧密码
	 */
	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}

	/**
	 * 获取确认密码
	 *
	 * @return confirmPassword 确认密码
	 */
	public String getConfirmPassword() {
		return confirmPassword;
	}

	/**
	 * 设置确认密码
	 * 
	 * @param confirmPassword 确认密码
	 */
	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	/**
	 * 
	 * APP云推送百度userId
	 *
	 * @return
	 */
	public String getPushAccount() {
		return pushAccount;
	}

	/**
	 * 
	 * APP云推送百度userId
	 *
	 * @param pushAccount
	 */
	public void setPushAccount(String pushAccount) {
		this.pushAccount = pushAccount;
	}

	@Override
	public String toString() {
		return "User [userId=" + userId + ", tenantId=" + tenantId + ", staffId=" + staffId + ", userCode=" + userCode + ", userName=" + userName
				+ ", password=" + password + ", branchCode=" + branchCode + ", tel=" + tel + ", computerMarkup=" + computerMarkup
				+ ", computerMarkupEnabled=" + computerMarkupEnabled + ", remark=" + remark + ", isEnabled=" + isEnabled + "]";
	}
}
