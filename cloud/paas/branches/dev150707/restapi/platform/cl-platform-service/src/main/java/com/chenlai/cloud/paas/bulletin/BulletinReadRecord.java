/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.bulletin;

/**
 * 公告阅读记录实体类
 * 
 * @author summer.wu
 */
import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

public class BulletinReadRecord extends AbstractStaticEntity {
	private static final long serialVersionUID = 7094133661860991937L;

	private Integer recordId;

	private Integer tenantId;

	private Integer bulletinId;

	private Integer userId;

	private Date readTime;

	private String branchCode;

	/**
	 * 获取公告阅读记录ID
	 *
	 * @return recordId 公告阅读记录ID
	 */
	public Integer getRecordId() {
		return recordId;
	}

	/**
	 * 设置公告阅读记录ID
	 * 
	 * @param recordId 公告阅读记录ID
	 */
	public void setRecordId(Integer recordId) {
		this.recordId = recordId;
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
	 * 获取公告ID
	 *
	 * @return bulletinId 公告ID
	 */
	public Integer getBulletinId() {
		return bulletinId;
	}

	/**
	 * 设置公告ID
	 * 
	 * @param bulletinId 公告ID
	 */
	public void setBulletinId(Integer bulletinId) {
		this.bulletinId = bulletinId;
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
	 * 获取阅读时间
	 *
	 * @return readTime 阅读时间
	 */
	public Date getReadTime() {
		return readTime;
	}

	/**
	 * 设置阅读时间
	 * 
	 * @param readTime 阅读时间
	 */
	public void setReadTime(Date readTime) {
		this.readTime = readTime;
	}

	/**
	 * 获取阅读网点
	 *
	 * @return branchCode 阅读网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置阅读网点
	 *
	 * @param branchCode 阅读网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

}
