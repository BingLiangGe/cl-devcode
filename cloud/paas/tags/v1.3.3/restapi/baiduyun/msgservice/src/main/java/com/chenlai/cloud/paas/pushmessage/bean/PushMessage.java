/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.bean;

import java.io.Serializable;
import java.util.Date;

/**
 * 消息推送实体
 * 
 * @author gavinzhou
 */
public class PushMessage implements Serializable {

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

	private boolean success;

	private String branchCode;

	private String targetName;

	private String sourceName;

	private String productCode;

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
	 * 目标用户usercode
	 */
	public String getTargetCode() {
		return targetCode;
	}

	/**
	 * 目标用户usercode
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
	 * 设置来源用户名
	 */
	public void setSourceName(String sourceName) {
		this.sourceName = sourceName;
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

	@Override
	public String toString() {
		return "PushMessage [targetCode=" + targetCode + ", messageContent=" + messageContent + ", isRead=" + read + ", sendTime=" + sendTime
				+ ", messageType=" + messageType + ", tenantId=" + tenantId + "]";
	}

	/**
	 * 
	 * 产品编码
	 *
	 * @return
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * 设置产品编码
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
}
