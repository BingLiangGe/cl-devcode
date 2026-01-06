/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.sys.entity;

/**
 * 通知
 * 
 * @author swing.luo
 */
public class Notify {

	private String notifyId;

	private String notifyType;

	private String orderNo;

	private String status;

	private java.util.Date createTime;

	private Integer notifyNum;

	private Integer runStatus;

	private java.util.Date notifyTime;

	private java.util.Date nextNotifyTime;

	private String responseText;

	/**
	 * 设置通知Id
	 *
	 * @param notifyId 通知Id
	 */
	public void setNotifyId(String notifyId) {
		this.notifyId = notifyId;
	}

	/**
	 * 获取通知Id
	 *
	 * @return notifyId 通知Id
	 */
	public String getNotifyId() {
		return this.notifyId;
	}

	/**
	 * 设置通知类型 PAY=支付订单，REFUND=退款订单
	 *
	 * @param notifyType 通知类型 PAY=支付订单，REFUND=退款订单
	 */
	public void setNotifyType(String notifyType) {
		this.notifyType = notifyType;
	}

	/**
	 * 获取通知类型 PAY=支付订单，REFUND=退款订单
	 *
	 * @return notifyType 通知类型 PAY=支付订单，REFUND=退款订单
	 */
	public String getNotifyType() {
		return this.notifyType;
	}

	/**
	 * 设置订单编号
	 *
	 * @param orderNo 订单编号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取订单编号
	 *
	 * @return orderNo 订单编号
	 */
	public String getOrderNo() {
		return this.orderNo;
	}

	/**
	 * 状态 CREATE=创建,SUCCESS=成功，FAILED=失败
	 *
	 * @param 状态 CREATE=创建,SUCCESS=成功，FAILED=失败
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * 状态 CREATE=创建,SUCCESS=成功，FAILED=失败
	 *
	 * @return status 状态 CREATE=创建,SUCCESS=成功，FAILED=失败
	 */
	public String getStatus() {
		return this.status;
	}

	/**
	 * 设置通知创建时间
	 *
	 * @param createTime 通知创建时间
	 */
	public void setCreateTime(java.util.Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取通知创建时间
	 *
	 * @return createTime 通知创建时间
	 */
	public java.util.Date getCreateTime() {
		return this.createTime;
	}

	/**
	 * 设置通知次数，最多8次
	 *
	 * @param notifyNum 通知次数，最多8次
	 */
	public void setNotifyNum(Integer notifyNum) {
		this.notifyNum = notifyNum;
	}

	/**
	 * 获取通知次数，最多8次
	 *
	 * @return notifyNum 通知次数，最多8次
	 */
	public Integer getNotifyNum() {
		return this.notifyNum;
	}

	/**
	 * 设置运行状态 0=等待执行，1=正在执行 2=结束
	 *
	 * @param runStatus 状态 0=等待执行，1=正在执行 2=结束
	 */
	public void setRunStatus(Integer runStatus) {
		this.runStatus = runStatus;
	}

	/**
	 * 获取 运行状态 0=等待执行，1=正在执行 2=结束
	 *
	 * @return runStatus 状态 0=等待执行，1=正在执行 2=结束
	 */
	public Integer getRunStatus() {
		return this.runStatus;
	}

	/**
	 * 设置通知时间
	 *
	 * @param notifyTime 通知时间
	 */
	public void setNotifyTime(java.util.Date notifyTime) {
		this.notifyTime = notifyTime;
	}

	/**
	 * 获取通知时间
	 *
	 * @return notifyTime 通知时间
	 */
	public java.util.Date getNotifyTime() {
		return this.notifyTime;
	}

	/**
	 * 设置下次通知时间
	 *
	 * @param nextNotifyTime 下次通知时间
	 */
	public void setNextNotifyTime(java.util.Date nextNotifyTime) {
		this.nextNotifyTime = nextNotifyTime;
	}

	/**
	 * 获取下次通知时间
	 *
	 * @return nextNotifyTime 下次通知时间
	 */
	public java.util.Date getNextNotifyTime() {
		return this.nextNotifyTime;
	}

	/**
	 * 设置响应内容
	 *
	 * @param responseText 响应内容
	 */
	public void setResponseText(String responseText) {
		this.responseText = responseText;
	}

	/**
	 * 获取响应内容
	 *
	 * @return responseText 响应内容
	 */
	public String getResponseText() {
		return this.responseText;
	}

}
