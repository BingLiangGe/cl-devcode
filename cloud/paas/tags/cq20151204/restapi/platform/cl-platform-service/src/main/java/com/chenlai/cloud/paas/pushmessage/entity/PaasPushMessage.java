/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.entity;

import java.io.Serializable;
import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 消息推送实体
 * 
 * @author gavinzhou
 */
public class PaasPushMessage extends AbstractStaticEntity implements Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private Integer messageId;

	private String targetCode;

	private String messageContent;

	private boolean read;

	private Date sendTime;

	private Integer messageType;

	private Integer tenantId;

	private Date startTime;

	private Date endTime;

	private boolean success;

	private String branchName;

	private String branchCode;

	private String targetName;

	private String sourceName;

	private String productName;

	/**
	 * 获取产品名
	 * 
	 * @return
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * 设置产品名
	 * 
	 * @param productName
	 */
	public void setProductName(String productName) {
		this.productName = productName;
	}

	/**
	 * 消息id
	 * 
	 * @return
	 */
	public Integer getMessageId() {
		return messageId;
	}

	/**
	 * 设置消息id
	 * 
	 * @param messageId
	 */
	public void setMessageId(Integer messageId) {
		this.messageId = messageId;
	}

	/**
	 * 目标用户code或者pda串码 demo 2015-03-19 交接piano的工作,百度推送message表与用户user表的关联关系,是message表的targetcode=user表的usercode
	 */
	public String getTargetCode() {
		return targetCode;
	}

	/**
	 * 目标用户code或者pda串码 demo 2015-03-19 交接piano的工作,百度推送message表与用户user表的关联关系,是message表的targetcode=user表的usercode
	 */
	public void setTargetCode(String targetCode) {
		this.targetCode = targetCode;
	}

	/**
	 * 获取消息内容
	 */
	public String getMessageContent() {
		return messageContent;
	}

	/**
	 * 设置消息内容
	 */
	public void setMessageContent(String messageContent) {
		this.messageContent = messageContent;
	}

	/**
	 * 获取发送时间
	 */
	public Date getSendTime() {
		return sendTime;
	}

	/**
	 * 设置发送时间
	 */
	public void setSendTime(Date sendTime) {
		this.sendTime = sendTime;
	}

	/**
	 * 消息类型：0：公告1：重要通知
	 */
	public Integer getMessageType() {
		return messageType;
	}

	/**
	 * 消息类型：0：公告1：重要通知
	 */
	public void setMessageType(Integer messageType) {
		this.messageType = messageType;
	}

	/**
	 * 获取租户id
	 * 
	 * @return
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 * 
	 * @param tenantId
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取开始时间
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置开始时间
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取结束时间
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置结束时间
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 
	 * 网点名称
	 *
	 * @return
	 */
	public String getBranchName() {
		return branchName;
	}

	/**
	 * 
	 * 网点名称
	 *
	 * @param branchName
	 */
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	/**
	 * 网点编码
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 网点编码
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取目标用户名
	 */
	public String getTargetName() {
		return targetName;
	}

	/**
	 * 设置目标用户名
	 */
	public void setTargetName(String targetName) {
		this.targetName = targetName;
	}

	/**
	 * 获取来源用户名
	 */
	public String getSourceName() {
		return sourceName;
	}

	/**
	 * 
	 * 是否已读，true：已读 false：未读
	 *
	 * @return
	 */
	public boolean isRead() {
		return read;
	}

	/**
	 * 
	 * 是否已读，true：已读 false：未读
	 *
	 * @return
	 */
	public void setRead(boolean read) {
		this.read = read;
	}

	/**
	 * 
	 * 是否发送成功，true：发送成功 false：发送失败
	 *
	 * @return
	 */
	public boolean isSuccess() {
		return success;
	}

	/**
	 * 
	 * 是否发送成功，true：发送成功 false：发送失败
	 *
	 * @return
	 */
	public void setSuccess(boolean success) {
		this.success = success;
	}

	/**
	 * 设置来源用户名
	 */
	public void setSourceName(String sourceName) {
		this.sourceName = sourceName;
	}

	@Override
	public String toString() {
		return "PushMessage [targetCode=" + targetCode + ", messageContent=" + messageContent + ", isRead=" + read + ", sendTime=" + sendTime
				+ ", messageType=" + messageType + ", tenantId=" + tenantId + "]";
	}

}
