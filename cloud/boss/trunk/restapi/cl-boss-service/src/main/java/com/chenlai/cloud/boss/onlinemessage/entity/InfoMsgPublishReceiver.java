/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.onlinemessage.entity;

import java.io.Serializable;
import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 消息发布对象实体类
 * 
 * @author abin.ge
 */
public class InfoMsgPublishReceiver extends AbstractStaticEntity implements Serializable {

	private static final long serialVersionUID = 67646357041785398L;

	private Integer msgDetailId;

	private Integer msgId;

	private Integer receiverType;

	private Integer receiverId;

	private Date sendTime;

	private Integer userId;

	/**
	 * 获取[用户ID]
	 *
	 * @return userId [userId]
	 */
	public Integer getUserId() {
		return userId;
	}

	/**
	 * 设置用户id
	 * 
	 * @param userId 用户id
	 */
	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	/**
	 * 获取[消息明细ID]
	 *
	 * @return msgDetailId [msgDetailId]
	 */
	public Integer getMsgDetailId() {
		return msgDetailId;
	}

	/**
	 * 设置[消息明细ID]
	 * 
	 * @param msgDetailId [msgDetailId]
	 */
	public void setMsgDetailId(Integer msgDetailId) {
		this.msgDetailId = msgDetailId;
	}

	/**
	 * 获取[消息ID]
	 *
	 * @return msgId [msgId]
	 */
	public Integer getMsgId() {
		return msgId;
	}

	/**
	 * 设置[消息ID]
	 * 
	 * @param msgId [msgId]
	 */
	public void setMsgId(Integer msgId) {
		this.msgId = msgId;
	}

	/**
	 * 获取[接收类型 #接收者类型#可选值：1-租户；2-用户',]
	 *
	 * @return receiverType [接收类型 #接收者类型#可选值：1-租户；2-用户',]
	 */
	public Integer getReceiverType() {
		return receiverType;
	}

	/**
	 * 设置[接收类型 #接收者类型#可选值：1-租户；2-用户',]
	 * 
	 * @param receiverType [接收类型 #接收者类型#可选值：1-租户；2-用户',]
	 */
	public void setReceiverType(Integer receiverType) {
		this.receiverType = receiverType;
	}

	/**
	 * 获取[receiverId]
	 *
	 * @return receiverId [receiverId]
	 */
	public Integer getReceiverId() {
		return receiverId;
	}

	/**
	 * 设置[receiverId]
	 * 
	 * @param receiverId [receiverId]
	 */
	public void setReceiverId(Integer receiverId) {
		this.receiverId = receiverId;
	}

	/**
	 * 获取[sendTime]
	 *
	 * @return sendTime [sendTime]
	 */
	public Date getSendTime() {
		return sendTime;
	}

	/**
	 * 设置[sendTime]
	 * 
	 * @param sendTime [sendTime]
	 */
	public void setSendTime(Date sendTime) {
		this.sendTime = sendTime;
	}
}
