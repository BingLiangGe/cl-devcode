/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.versionmanagement.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 版本管理实体类
 * 
 * @author abin.ge
 */
public class VersionManagement extends AbstractStaticEntity {

	private static final long serialVersionUID = -4427132824552233280L;

	private Integer versionId;

	private Integer tenantId;

	private String tenantName;

	private String productName;

	private String versionNo;

	private String versionContent;

	private String publiser;

	private Date publishTime;

	private String attachName;

	private String attachUrl;

	private String uploder;

	private Date uploadTime;

	private String remark;

	private Date startTime;

	private Date endTime;

	private List<String> tenantIds;

	/**
	 * 获取[版本ID]
	 *
	 * @return versionId [版本ID]
	 */
	public Integer getVersionId() {
		return versionId;
	}

	/**
	 * 设置[版本ID]
	 * 
	 * @param receiverId [版本ID]
	 */
	public void setVersionId(Integer versionId) {
		this.versionId = versionId;
	}

	/**
	 * 
	 * 租户ID
	 *
	 * @return tenantId
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 
	 * 租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 
	 * 产品名称
	 *
	 * @return productName
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * 
	 * 产品名称
	 *
	 * @param productName 产品名称
	 */
	public void setProductName(String productName) {
		this.productName = productName;
	}

	/**
	 * 
	 * 获取版本号
	 * 
	 * @return
	 */
	public String getVersionNo() {
		return versionNo;
	}

	/**
	 * 
	 * 设置版本号
	 * 
	 * @param versionNo
	 */
	public void setVersionNo(String versionNo) {
		this.versionNo = versionNo;
	}

	/**
	 * 
	 * 版本内容
	 *
	 * @return versionContent 版本内容
	 */
	public String getVersionContent() {
		return versionContent;
	}

	/**
	 * 
	 * 版本内容
	 *
	 * @param versionContent 版本内容
	 */
	public void setVersionContent(String versionContent) {
		this.versionContent = versionContent;
	}

	/**
	 * 
	 * 版本发布者
	 *
	 * @return publiser
	 */
	public String getPubliser() {
		return publiser;
	}

	/**
	 * 
	 * 版本发布者
	 * 
	 * @param publiser 版本发布者
	 */
	public void setPubliser(String publiser) {
		this.publiser = publiser;
	}

	/**
	 * 
	 * 发布时间
	 * 
	 * @return
	 */
	public Date getPublishTime() {
		return publishTime;
	}

	/**
	 * 
	 * 发布时间
	 * 
	 * @param publishTime
	 */
	public void setPublishTime(Date publishTime) {
		this.publishTime = publishTime;
	}

	/**
	 * 
	 * 文件名称
	 *
	 * @return attachName
	 */
	public String getAttachName() {
		return attachName;
	}

	/**
	 * 
	 * 文件名称
	 *
	 * @param attachName
	 */
	public void setAttachName(String attachName) {
		this.attachName = attachName;
	}

	/**
	 * 
	 * 文件路径
	 * 
	 * @return attachUrl
	 */
	public String getAttachUrl() {
		return attachUrl;
	}

	/**
	 * 
	 * 文件路径
	 * 
	 * @param attachUrl
	 */
	public void setAttachUrl(String attachUrl) {
		this.attachUrl = attachUrl;
	}

	/**
	 * 
	 * 版本上传者
	 *
	 * @return uploder
	 */
	public String getUploder() {
		return uploder;
	}

	/**
	 * 
	 * 版本上传者
	 * 
	 * @param uploder
	 */
	public void setUploder(String uploder) {
		this.uploder = uploder;
	}

	/**
	 * 
	 * 版本上传时间
	 *
	 * @return uploadTime
	 */
	public Date getUploadTime() {
		return uploadTime;
	}

	/**
	 * 
	 * 版本上传时间
	 * 
	 * @param uploadTime
	 */
	public void setUploadTime(Date uploadTime) {
		this.uploadTime = uploadTime;
	}

	/**
	 * 
	 * 备注信息
	 * 
	 * @return remark
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 
	 * 备注信息
	 * 
	 * @param remark
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 *
	 * 开始时间
	 *
	 * @return startTime
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 
	 * 开始时间
	 * 
	 * @param startTime
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 
	 * 结束时间
	 * 
	 * @return endTime
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 
	 * 结束时间
	 * 
	 * @param endTime
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 
	 * 租户列表集合
	 *
	 * @return
	 */
	public List<String> getTenantIds() {
		return tenantIds;
	}

	/**
	 * 
	 * 租户列表集合
	 *
	 * @param tenantIds
	 */
	public void setTenantIds(List<String> tenantIds) {
		this.tenantIds = tenantIds;
	}

	/**
	 * 
	 * 租户名称
	 * 
	 * @return
	 */
	public String getTenantName() {
		return tenantName;
	}

	/**
	 * 
	 * 租户名称
	 * 
	 * @param tenantName
	 */
	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

}
