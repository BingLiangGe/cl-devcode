/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.onlinemessage.entity;

import java.io.Serializable;
import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 消息明细实体类
 * 
 * @author abin.ge
 */
public class MessageQueryInfo extends AbstractStaticEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer recordId;

	private Integer tenantId;

	private String branchCode;

	private String productCode;

	private String senderId;

	private String senderName;

	private String receiverId;

	private String receiverName;

	private String messageId;

	private Integer messageType;

	private Integer messageSource;

	private String keyword;

	private String title;

	private String messageContent;

	private Integer isSuccess;

	private Date sendTime;

	private Integer isRead;

	private Date readTime;

	private Date startSendTime;

	private Date endSendTime;

	private Integer state;

	private Integer success;

	/**
	 * 获取记录ID
	 *
	 * @return recordId 记录ID
	 */
	public Integer getRecordId() {
		return recordId;
	}

	/**
	 * 设置记录ID
	 * 
	 * @param recordId 记录ID
	 */
	public void setRecordId(Integer recordId) {
		this.recordId = recordId;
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
	 * 获取发送方用户账号
	 *
	 * @return senderId 发送方用户账号
	 */
	public String getSenderId() {
		return senderId;
	}

	/**
	 * 设置发送方用户账号
	 * 
	 * @param senderId 发送方用户账号
	 */
	public void setSenderId(String senderId) {
		this.senderId = senderId;
	}

	/**
	 * 获取发送方用户名称
	 *
	 * @return senderName 发送方用户名称
	 */
	public String getSenderName() {
		return senderName;
	}

	/**
	 * 设置发送方用户名称
	 * 
	 * @param senderName 发送方用户名称
	 */
	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}

	/**
	 * 获取接收方用户账号或者pda串码
	 *
	 * @return receiverId 接收方用户账号或者pda串码
	 */
	public String getReceiverId() {
		return receiverId;
	}

	/**
	 * 设置接收方用户账号或者pda串码
	 * 
	 * @param receiverId 接收方用户账号或者pda串码
	 */
	public void setReceiverId(String receiverId) {
		this.receiverId = receiverId;
	}

	/**
	 * 获取接收方用户名称
	 *
	 * @return receiverName 接收方用户名称
	 */
	public String getReceiverName() {
		return receiverName;
	}

	/**
	 * 设置接收方用户名称
	 * 
	 * @param receiverName 接收方用户名称
	 */
	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}

	/**
	 * 获取消息ID
	 *
	 * @return messageId 消息ID
	 */
	public String getMessageId() {
		return messageId;
	}

	/**
	 * 设置消息ID
	 * 
	 * @param messageId 消息ID
	 */
	public void setMessageId(String messageId) {
		this.messageId = messageId;
	}

	/**
	 * 获取消息类型：0：公告1：重要通知
	 *
	 * @return messageType 消息类型：0：公告1：重要通知
	 */
	public Integer getMessageType() {
		return messageType;
	}

	/**
	 * 设置消息类型：0：公告1：重要通知
	 * 
	 * @param messageType 消息类型：0：公告1：重要通知
	 */
	public void setMessageType(Integer messageType) {
		this.messageType = messageType;
	}

	/**
	 * 获取消息来源，1：百度消息 2：MQTT消息
	 *
	 * @return messageSource 消息来源，1：百度消息 2：MQTT消息
	 */
	public Integer getMessageSource() {
		return messageSource;
	}

	/**
	 * 设置消息来源，1：百度消息 2：MQTT消息
	 * 
	 * @param messageSource 消息来源，1：百度消息 2：MQTT消息
	 */
	public void setMessageSource(Integer messageSource) {
		this.messageSource = messageSource;
	}

	/**
	 * 获取关键词，由用户自定义，用于标识消息的类型
	 *
	 * @return keyword 关键词，由用户自定义，用于标识消息的类型
	 */
	public String getKeyword() {
		return keyword;
	}

	/**
	 * 设置关键词，由用户自定义，用于标识消息的类型
	 * 
	 * @param keyword 关键词，由用户自定义，用于标识消息的类型
	 */
	public void setKeyword(String keyword) {
		this.keyword = keyword;
	}

	/**
	 * 获取消息标题
	 *
	 * @return title 消息标题
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * 设置消息标题
	 * 
	 * @param title 消息标题
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * 获取消息内容
	 *
	 * @return messageContent 消息内容
	 */
	public String getMessageContent() {
		return messageContent;
	}

	/**
	 * 设置消息内容
	 * 
	 * @param messageContent 消息内容
	 */
	public void setMessageContent(String messageContent) {
		this.messageContent = messageContent;
	}

	/**
	 * 获取发送时间
	 *
	 * @return sendTime 发送时间
	 */
	public Date getSendTime() {
		return sendTime;
	}

	/**
	 * 设置发送时间
	 * 
	 * @param sendTime 发送时间
	 */
	public void setSendTime(Date sendTime) {
		this.sendTime = sendTime;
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
	 * 
	 * 获取查询条件的开始时间
	 *
	 * @return
	 */
	public Date getStartSendTime() {
		return startSendTime;
	}

	/**
	 * 
	 * 设置查询条件的开始时间
	 *
	 * @param startSendTime
	 */
	public void setStartSendTime(Date startSendTime) {
		this.startSendTime = startSendTime;
	}

	/**
	 * 
	 * 获取查询条件的结束时间
	 *
	 * @return
	 */
	public Date getEndSendTime() {
		return endSendTime;
	}

	/**
	 * 
	 * 设置查询条件的结束时间
	 *
	 * @param endSendTime
	 */
	public void setEndSendTime(Date endSendTime) {
		this.endSendTime = endSendTime;
	}

	/**
	 * 
	 * 获取阅读状态
	 *
	 * @return
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 
	 * 设置阅读状态
	 *
	 * @param state
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 
	 * 获取是否发送世功
	 *
	 * @return
	 */
	public Integer getSuccess() {
		return success;
	}

	/**
	 * 
	 * 设置是否发送成功
	 *
	 * @param success
	 */
	public void setSuccess(Integer success) {
		this.success = success;
	}

	/**
	 * 获取是否发送成功值，0：失败 1：成功
	 * 
	 * @return
	 */
	public Integer getIsSuccess() {
		return isSuccess;
	}

	/**
	 * 设置是否发送成功 0：失败 1：成功
	 * 
	 * @param isSuccess
	 */
	public void setIsSuccess(Integer isSuccess) {
		this.isSuccess = isSuccess;
	}

	/**
	 * 获取 是否已读，0：未读 1：已读
	 * 
	 * @return
	 */
	public Integer getIsRead() {
		return isRead;
	}

	/**
	 * 
	 * 设置是否 是否已读，0：未读 1：已读
	 * 
	 * @param isRead
	 */
	public void setIsRead(Integer isRead) {
		this.isRead = isRead;
	}

	@Override
	public String toString() {
		return "MessageQueryInfo [recordId=" + recordId + ", tenantId=" + tenantId + ", branchCode=" + branchCode + ", productCode=" + productCode
				+ ", senderId=" + senderId + ", senderName=" + senderName + ", receiverId=" + receiverId + ", receiverName=" + receiverName
				+ ", messageId=" + messageId + ", messageType=" + messageType + ", messageSource=" + messageSource + ", keyword=" + keyword
				+ ", title=" + title + ", messageContent=" + messageContent + ", isSuccess=" + isSuccess + ", sendTime=" + sendTime + ", isRead="
				+ isRead + ", readTime=" + readTime + ", startSendTime=" + startSendTime + ", endSendTime=" + endSendTime + ", state=" + state
				+ ", success=" + success + "]";
	}

}
