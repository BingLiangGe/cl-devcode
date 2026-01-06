/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.entity;

import java.io.Serializable;

/**
 * 消息推送查询的实体类
 * 
 * @author Terry.Zhong
 */
public class QueryMessage implements Serializable {

	private static final long serialVersionUID = 5509067628702507211L;

	private Integer tenantId;

	private String branchCode;

	private String receiverId;

	private Integer messageType;

	private Integer messageSource;

	private String startSendTime;

	private String endSendTime;

	private Integer state;

	private Integer success;

	private String title;

	private Integer fetchSize = -1;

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
	 * 获取起始发送时间
	 *
	 * @return startSendTime 起始发送时间
	 */
	public String getStartSendTime() {
		return startSendTime;
	}

	/**
	 * 设置起始发送时间
	 * 
	 * @param startSendTime 起始发送时间
	 */
	public void setStartSendTime(String startSendTime) {
		this.startSendTime = startSendTime;
	}

	/**
	 * 获取截止发送时间
	 *
	 * @return endSendTime 截止发送时间
	 */
	public String getEndSendTime() {
		return endSendTime;
	}

	/**
	 * 设置截止发送时间
	 * 
	 * @param endSendTime 截止发送时间
	 */
	public void setEndSendTime(String endSendTime) {
		this.endSendTime = endSendTime;
	}

	/**
	 * 获取消息状态，0：未阅 1：已阅
	 *
	 * @return state 消息状态，0：未阅 1：已阅
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置消息状态，0：未阅 1：已阅
	 * 
	 * @param state 消息状态，0：未阅 1：已阅
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取是否发送成功，-1：未发送，0：发送失败 1：发送成功
	 *
	 * @return success 是否发送成功，-1：未发送，0：发送失败 1：发送成功
	 */
	public Integer getSuccess() {
		return success;
	}

	/**
	 * 设置是否发送成功，-1：未发送，0：发送失败 1：发送成功
	 * 
	 * @param success 是否发送成功，-1：未发送，0：发送失败 1：发送成功
	 */
	public void setSuccess(Integer success) {
		this.success = success;
	}

	/**
	 * 获取标题信息
	 *
	 * @return title 标题信息
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * 设置标题信息
	 * 
	 * @param title 标题信息
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * 获取每页大小
	 *
	 * @return fetchSize 每页大小
	 */
	public Integer getFetchSize() {
		return fetchSize;
	}

	/**
	 * 设置每页大小
	 * 
	 * @param fetchSize 每页大小
	 */
	public void setFetchSize(Integer fetchSize) {
		this.fetchSize = fetchSize;
	}
}
