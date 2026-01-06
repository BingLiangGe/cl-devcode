/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.entity;

import java.util.Date;
import java.util.List;

/**
 * 到货登记实体类
 * 
 * @author abing.ge
 */
public class ArrivalRegistration extends StockInOrder {

	private List<String> orderCodes;

	public Date operateTime;

	private String remark;

	private String contactTel;

	private String contactor;

	private Date arrivingTime;

	/**
	 * 
	 * 获取货物列表
	 * 
	 * @return
	 */
	public List<String> getOrderCodes() {
		return orderCodes;
	}

	/**
	 * 
	 * 设置货物列表
	 * 
	 * @param orderCodes
	 */
	public void setOrderCodes(List<String> orderCodes) {
		this.orderCodes = orderCodes;
	}

	/**
	 * 获取操作时间operateTime
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置操作时间 operateTime
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 
	 * 设置备注
	 * 
	 * @return
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 
	 * 获取备注
	 * 
	 * @param remark
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 *
	 * 获取联系电话
	 * 
	 * @return
	 */
	public String getContactTel() {
		return contactTel;
	}

	/**
	 * 
	 * 设置联系电话
	 * 
	 * @param contactTel
	 */
	public void setContactTel(String contactTel) {
		this.contactTel = contactTel;
	}

	/**
	 * 
	 * 获取联系人
	 * 
	 * @return
	 */
	public String getContactor() {
		return contactor;
	}

	/**
	 * 
	 * 设置联系人
	 * 
	 * @param contactor
	 */
	public void setContactor(String contactor) {
		this.contactor = contactor;
	}

	/**
	 * 
	 * 获取货物预见到时间
	 * 
	 * @return
	 */
	public Date getArrivingTime() {
		return arrivingTime;
	}

	/**
	 * 
	 * 设置货物预到时间
	 *
	 * @param arrivingTime
	 */
	public void setArrivingTime(Date arrivingTime) {
		this.arrivingTime = arrivingTime;
	}

}
