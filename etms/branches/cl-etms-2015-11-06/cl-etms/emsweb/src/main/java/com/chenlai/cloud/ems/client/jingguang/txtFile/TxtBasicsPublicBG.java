/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.client.jingguang.txtFile;

import java.util.Date;

/**
 * TXT基础资料公共实体类
 * 
 * @author lance.lin
 */
public class TxtBasicsPublicBG {

	private Integer tenantId;

	private String userCode;

	private String password;

	private Date updateTime;

	private String siteCode;

	private String siteName;

	private String payCenter;

	private String userName;

	private Integer isBarUser;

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
	 * 获取用户编号
	 *
	 * @return userCode 用户编号
	 */
	public String getUserCode() {
		return userCode;
	}

	/**
	 * 设置用户编号
	 * 
	 * @param userCode 用户编号
	 */
	public void setUserCode(String userCode) {
		this.userCode = userCode;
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
	 * 获取最后更新时间
	 *
	 * @return updateTime 最后更新时间
	 */
	public Date getUpdateTime() {
		return updateTime;
	}

	/**
	 * 设置最后更新时间
	 * 
	 * @param updateTime 最后更新时间
	 */
	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	/**
	 * 获取网点编号
	 *
	 * @return siteCode 网点编号
	 */
	public String getSiteCode() {
		return siteCode;
	}

	/**
	 * 设置网点编号
	 * 
	 * @param siteCode 网点编号
	 */
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	/**
	 * 获取网点名称
	 *
	 * @return siteName 网点名称
	 */
	public String getSiteName() {
		return siteName;
	}

	/**
	 * 设置网点名称
	 * 
	 * @param siteName 网点名称
	 */
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	/**
	 * 获取所属账务中心
	 *
	 * @return payCenter 所属账务中心
	 */
	public String getPayCenter() {
		return payCenter;
	}

	/**
	 * 设置所属账务中心
	 * 
	 * @param payCenter 所属账务中心
	 */
	public void setPayCenter(String payCenter) {
		this.payCenter = payCenter;
	}

	/**
	 * 获取人员名称（用户名）
	 *
	 * @return userName 人员名称（用户名）
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * 设置人员名称（用户名）
	 * 
	 * @param userName 人员名称（用户名）
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

	/**
	 * 获取巴枪用户标识:1是,0否
	 *
	 * @return isBarUser 巴枪用户标识:1是,0否
	 */
	public Integer getIsBarUser() {
		return isBarUser;
	}

	/**
	 * 设置巴枪用户标识:1是,0否
	 * 
	 * @param isBarUser 巴枪用户标识:1是,0否
	 */
	public void setIsBarUser(Integer isBarUser) {
		this.isBarUser = isBarUser;
	}
}
