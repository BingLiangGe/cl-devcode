/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.push;

import java.util.Date;

import com.chenlai.cloud.ems.entity.AbstractStaticEntity;

/**
 * 消息推送实体
 * 
 * @auther piano.pi
 */
public class PushMessage extends AbstractStaticEntity {

	private Integer messageId;

	/**
	 * 目标用户code或者pda串码
	 */
	private String targetCode;

	/**
	 * 目标用户Code或者pda串码集合字符串
	 */
	private String targetCodes;

	/**
	 * 消息内容
	 */
	private String messageContent;

	/**
	 * 是否已读0：未读1：已读
	 */
	private Integer isRead;

	/**
	 * 发送时间
	 */
	private Date sendTime;

	/**
	 * 消息类型：0：公告1：重要通知
	 */
	private Integer messageType;

	/**
	 * 发送用户code或者pda串码
	 */
	private String tenantId;

	/**
	 * 开始时间
	 */
	private Date startTime;

	/**
	 * 结束时间
	 */
	private Date endTime;

	/**
	 * 0:失败 1:成功
	 */
	private Integer isSuccess;

	/**
	 * 网点名称
	 */
	private String siteName;

	/**
	 * 网点
	 */
	private String siteCode;

	/**
	 * 目标用户名
	 */
	private String targetName;

	/**
	 * 来源用户名
	 */
	private String sourceName;
   /**
    * 产品名称
    */
	private String productName;
	
	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Integer getMessageId() {
		return messageId;
	}

	public void setMessageId(Integer messageId) {
		this.messageId = messageId;
	}

	public String getTargetCode() {
		return targetCode;
	}

	public void setTargetCode(String targetCode) {
		this.targetCode = targetCode;
	}

	public String getMessageContent() {
		return messageContent;
	}

	public void setMessageContent(String messageContent) {
		this.messageContent = messageContent;
	}

	public Integer getIsRead() {
		return isRead;
	}

	public void setIsRead(Integer isRead) {
		this.isRead = isRead;
	}

	public Date getSendTime() {
		return sendTime;
	}

	public void setSendTime(Date sendTime) {
		this.sendTime = sendTime;
	}

	public Integer getMessageType() {
		return messageType;
	}

	public void setMessageType(Integer messageType) {
		this.messageType = messageType;
	}



	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndTime() {
		return endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public String getTargetCodes() {
		return targetCodes;
	}

	public void setTargetCodes(String targetCodes) {
		this.targetCodes = targetCodes;
	}

	public String getSiteCode() {
		return siteCode;
	}

	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public Integer getIsSuccess() {
		return isSuccess;
	}

	public void setIsSuccess(Integer isSuccess) {
		this.isSuccess = isSuccess;
	}

	public String getTargetName() {
		return targetName;
	}

	public void setTargetName(String targetName) {
		this.targetName = targetName;
	}

	public String getTenantId() {
		return tenantId;
	}

	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}

	public String getSourceName() {
		return sourceName;
	}

	public void setSourceName(String sourceName) {
		this.sourceName = sourceName;
	}

	@Override
	public String toString() {
		return "PushMessage [targetCode=" + targetCode + ", messageContent=" + messageContent + ", isRead=" + isRead + ", sendTime=" + sendTime
				+ ", messageType=" + messageType + ", sourceCode=" + tenantId + "]";
	}

}
