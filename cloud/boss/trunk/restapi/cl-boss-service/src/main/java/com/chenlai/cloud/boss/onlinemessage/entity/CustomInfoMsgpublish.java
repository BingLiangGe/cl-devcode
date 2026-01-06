/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.onlinemessage.entity;

import java.util.Date;
import java.util.List;

/**
 * 自定义消息发送类
 * 
 * @author abin.ge
 */
public class CustomInfoMsgpublish extends InfoMsgpublish {

	private static final long serialVersionUID = 1L;

	private Boolean jobTask;

	private String tenantUser;

	private String tenantAdmin;

	private Integer receiverId;

	private List<Integer> receiverIds;

	private Integer msgDetailId;

	private Integer receiverType;

	private Date sendTime;

	private Integer userId;

	private String userName;

	/**
	 * 
	 * 获取用户名和称
	 *
	 * @return
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * 
	 * 设置用户名称
	 *
	 * @param userName 用户名称
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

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
	 * 获取[消息接收者]
	 *
	 * @return receiverIds [消息接收者]
	 */
	public List<Integer> getReceiverIds() {
		return receiverIds;
	}

	/**
	 * 设置[消息接收者]
	 * 
	 * @param receiverId [消息接收者]
	 */
	public void setReceiverIds(List<Integer> receiverIds) {
		this.receiverIds = receiverIds;
	}

	/**
	 * 获取[消息接收者]
	 *
	 * @return receiverId [消息接收者]
	 */
	public Integer getReceiverId() {
		return receiverId;
	}

	/**
	 * 设置[消息接收者]
	 * 
	 * @param receiverId [消息接收者]
	 */
	public void setReceiverId(Integer receiverId) {
		this.receiverId = receiverId;
	}

	/**
	 * 获取[定时任务]
	 *
	 * @return jobTask [定时任务]
	 */
	public Boolean getJobTask() {
		return jobTask;
	}

	/**
	 * 设置[定时任务]
	 * 
	 * @param jobTask [定时任务]
	 */
	public void setJobTask(Boolean jobTask) {
		this.jobTask = jobTask;
	}

	/**
	 * 获取[租户下的用户]
	 *
	 * @return tenantUser [租户下的用户]
	 */
	public String getTenantUser() {
		return tenantUser;
	}

	/**
	 * 设置[租户下的用户]
	 * 
	 * @param tenantUser [租户下的用户]
	 */
	public void setTenantUser(String tenantUser) {
		this.tenantUser = tenantUser;
	}

	/**
	 * 获取[租户管理员]
	 *
	 * @return tenantAdmin [租户管理员]
	 */
	public String getTenantAdmin() {
		return tenantAdmin;
	}

	/**
	 * 设置[租户管理员]
	 * 
	 * @param tenantAdmin [租户管理员]
	 */
	public void setTenantAdmin(String tenantAdmin) {
		this.tenantAdmin = tenantAdmin;
	}

	/**
	 * 获取[消息明细ID]
	 *
	 * @return msgDetailId [消息明细ID]
	 */
	public Integer getMsgDetailId() {
		return msgDetailId;
	}

	/**
	 * 设置[消息明细ID]
	 * 
	 * @param msgDetailId [消息明细ID]
	 */
	public void setMsgDetailId(Integer msgDetailId) {
		this.msgDetailId = msgDetailId;
	}

	/**
	 * 获取[消息接收者类型]
	 *
	 * @return receiverType [消息接收者类型]
	 */
	public Integer getReceiverType() {
		return receiverType;
	}

	/**
	 * 设置[消息接收者类型]
	 * 
	 * @param receiverType [消息接收者类型]
	 */
	public void setReceiverType(Integer receiverType) {
		this.receiverType = receiverType;
	}

	/**
	 * 获取[发送时间]
	 *
	 * @return sendTime [发送时间]
	 */
	public Date getSendTime() {
		return sendTime;
	}

	/**
	 * 设置[发送时间]
	 * 
	 * @param sendTime [发送时间]
	 */
	public void setSendTime(Date sendTime) {
		this.sendTime = sendTime;
	}

}
