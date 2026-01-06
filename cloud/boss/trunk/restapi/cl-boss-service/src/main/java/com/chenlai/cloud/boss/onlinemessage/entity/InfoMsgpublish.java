package com.chenlai.cloud.boss.onlinemessage.entity;

import java.io.Serializable;
import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 
 * 群发消息实体类
 * 
 * @author abin.ge
 */
public class InfoMsgpublish extends AbstractStaticEntity implements Serializable {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = -6361058638077142456L;

	private Integer msgId;

	private Integer tenantId;

	private String msgType;

	private String msgTitle;

	private String msgContent;

	private Integer publisher;

	private Date publishTime;

	public Integer senderType;

	private Integer messageType;

	/**
	 * 获取[消息ID]
	 *
	 * @return msgId [消息ID]
	 */
	public Integer getMsgId() {
		return msgId;
	}

	/**
	 * 设置[消息ID]
	 * 
	 * @param msgId [消息ID]
	 */
	public void setMsgId(Integer msgId) {
		this.msgId = msgId;
	}

	/**
	 * 获取[租户ID]
	 *
	 * @return tenantId [租户ID]
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置[租户ID]
	 * 
	 * @param tenantId [租户ID]
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取[消息类型]
	 *
	 * @return msgType [消息类型]
	 */
	public String getMsgType() {
		return msgType;
	}

	/**
	 * 设置[消息类型]
	 * 
	 * @param msgType [消息类型]
	 */
	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	/**
	 * 获取[消息名称]
	 *
	 * @return msgTitle [消息名称]
	 */
	public String getMsgTitle() {
		return msgTitle;
	}

	/**
	 * 设置[消息标题]
	 * 
	 * @param msgTitle [消息标题]
	 */
	public void setMsgTitle(String msgTitle) {
		this.msgTitle = msgTitle;
	}

	/**
	 * 获取[消息内容]
	 *
	 * @return msgContent [消息内容]
	 */
	public String getMsgContent() {
		return msgContent;
	}

	/**
	 * 设置[消息内容]
	 * 
	 * @param msgContent [消息内容]
	 */
	public void setMsgContent(String msgContent) {
		this.msgContent = msgContent;
	}

	/**
	 * 获取[消息发布者]
	 *
	 * @return publisher [消息发布者]
	 */
	public Integer getPublisher() {
		return publisher;
	}

	/**
	 * 设置[消息发布者]
	 * 
	 * @param publisher [消息发布者]
	 */
	public void setPublisher(Integer publisher) {
		this.publisher = publisher;
	}

	/**
	 * 获取[消息发布时间]
	 *
	 * @return publishTime [消息发布时间]
	 */
	public Date getPublishTime() {
		return publishTime;
	}

	/**
	 * 设置[消息发布时间]
	 * 
	 * @param publishTime [消息发布时间]
	 */
	public void setPublishTime(Date publishTime) {
		this.publishTime = publishTime;
	}

	/**
	 * 获取[serialversionuid]
	 *
	 * @return serialversionuid [serialversionuid]
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	/**
	 * 
	 * 获取消息发送方式
	 *
	 * @return senderType
	 */
	public Integer getSenderType() {
		return senderType;
	}

	/**
	 * 
	 * 设置消息发送方送
	 *
	 * @param senderType
	 */
	public void setSenderType(Integer senderType) {
		this.senderType = senderType;
	}

	/**
	 * 
	 * 获取消息类型
	 *
	 * @return messageType
	 */
	public Integer getMessageType() {
		return messageType;
	}

	/**
	 * 
	 * 设置消息类型
	 * 
	 * @param messageType
	 */
	public void setMessageType(Integer messageType) {
		this.messageType = messageType;
	}

}