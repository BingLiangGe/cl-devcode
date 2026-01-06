/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bulletin;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 公告实体类
 * 
 * @author summer.wu
 */
public class Bulletin extends AbstractStaticEntity {

	private static final long serialVersionUID = 5058657128915357416L;

	private Integer bulletinId;

	private String bulletinContent;

	private Integer tenantId;

	private String publishBranchCode;

	private String receiveBranchCode;

	private String bulletinName;

	private String attachUrl;

	private String attachName;

	private Integer state;

	private Date createTime;

	private Integer creator;

	private String creatorName;

	private Date queryTimeStart;

	private Date queryTimeEnd;

	/**
	 * 获取查询开始时间
	 *
	 * @return queryTimeStart 查询开始时间
	 */
	public Date getQueryTimeStart() {
		return queryTimeStart;
	}

	/**
	 * 设置查询开始时间
	 * 
	 * @param queryTimeStart 查询开始时间
	 */
	public void setQueryTimeStart(Date queryTimeStart) {
		this.queryTimeStart = queryTimeStart;
	}

	/**
	 * 获取查询结束时间
	 *
	 * @return queryTimeEnd 查询结束时间
	 */
	public Date getQueryTimeEnd() {
		return queryTimeEnd;
	}

	/**
	 * 设置查询结束时间
	 * 
	 * @param queryTimeEnd 查询结束时间
	 */
	public void setQueryTimeEnd(Date queryTimeEnd) {
		this.queryTimeEnd = queryTimeEnd;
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
	 * 获取公告内容
	 *
	 * @return bulletinContent 公告内容
	 */
	public String getBulletinContent() {
		return bulletinContent;
	}

	/**
	 * 设置公告内容
	 * 
	 * @param bulletinContent 公告内容
	 */
	public void setBulletinContent(String bulletinContent) {
		this.bulletinContent = bulletinContent;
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
	 * 获取消息创建时间
	 *
	 * @return createTime 消息创建时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置消息创建时间
	 * 
	 * @param createTime 消息创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取消息创建者员工ID
	 *
	 * @return creator 消息创建者员工ID
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置消息创建者员工ID
	 * 
	 * @param creator 消息创建者员工ID
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取消息创建者姓名
	 *
	 * @return creatorName 消息创建者姓名
	 */
	public String getCreatorName() {
		return creatorName;
	}

	/**
	 * 设置消息创建者姓名
	 * 
	 * @param creatorName 消息创建者姓名
	 */
	public void setCreatorName(String creatorName) {
		this.creatorName = creatorName;
	}

	/**
	 * 获取发布网点
	 *
	 * @return publishBranchCode 发布网点
	 */
	public String getPublishBranchCode() {
		return publishBranchCode;
	}

	/**
	 * 设置发布网点
	 *
	 * @param publishBrachCode 发布网点
	 */
	public void setPublishBranchCode(String publishBranchCode) {
		this.publishBranchCode = publishBranchCode;
	}

	/**
	 * 获取接收网点
	 *
	 * @return receiveBranchCode 接收网点
	 */
	public String getReceiveBranchCode() {
		return receiveBranchCode;
	}

	/**
	 * 设置接收网点
	 *
	 * @param receiveBranChcode 接收网点
	 */
	public void setReceiveBranchCode(String receiveBranchCode) {
		this.receiveBranchCode = receiveBranchCode;
	}

	/**
	 * 获取公告名称
	 *
	 * @return bulletinName 公告名称
	 */
	public String getBulletinName() {
		return bulletinName;
	}

	/**
	 * 设置公告名称
	 *
	 * @param bulletinName 公告名称
	 */
	public void setBulletinName(String bulletinName) {
		this.bulletinName = bulletinName;
	}

	/**
	 * 获取附件
	 *
	 * @return attachUrl 附件
	 */
	public String getAttachUrl() {
		return attachUrl;
	}

	/**
	 * 设置附件
	 *
	 * @param attachUrl 附件
	 */
	public void setAttachUrl(String attachUrl) {
		this.attachUrl = attachUrl;
	}

	/**
	 * 获取附件
	 *
	 * @return state 附件
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置附件
	 *
	 * @param state 附件
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取[附件名称]
	 *
	 * @return attachName [附件名称]
	 */
	public String getAttachName() {
		return attachName;
	}

	/**
	 * 设置[附件名称]
	 * 
	 * @param attachName [附件名称]
	 */
	public void setAttachName(String attachName) {
		this.attachName = attachName;
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((bulletinId == null) ? 0 : bulletinId.hashCode());
		return result;
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Bulletin other = (Bulletin) obj;
		if (bulletinId == null) {
			if (other.bulletinId != null)
				return false;
		} else if (!bulletinId.equals(other.bulletinId))
			return false;
		return true;
	}

}
