/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 签收监控明细表实体
 * 
 * @author infi.wang
 */
public class SignOrderDetail extends AbstractStaticEntity {

	private String orderNo;

	private String siteOperator;

	private String scanDate;

	private String scanType;

	private String signName;

	private String signDate;

	/**
	 * 获取订单编号
	 *
	 * @return orderNo 订单编号
	 */
	public String getOrderNo() {
		return orderNo;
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
	 * 获取扫描人
	 *
	 * @return siteOperator 扫描人
	 */
	public String getSiteOperator() {
		return siteOperator;
	}

	/**
	 * 设置扫描人
	 *
	 * @param siteOperator 扫描人
	 */
	public void setSiteOperator(String siteOperator) {
		this.siteOperator = siteOperator;
	}

	/**
	 * 获取扫描时间
	 *
	 * @return scanDate 扫描时间
	 */
	public String getScanDate() {
		return scanDate;
	}

	/**
	 * 设置扫描时间
	 *
	 * @param scanDate 扫描时间
	 */
	public void setScanDate(String scanDate) {
		this.scanDate = scanDate;
	}

	/**
	 * 获取扫描类型
	 *
	 * @return scanType 扫描类型
	 */
	public String getScanType() {
		return scanType;
	}

	/**
	 * 设置扫描类型
	 *
	 * @param scanType 扫描类型
	 */
	public void setScanType(String scanType) {
		this.scanType = scanType;
	}

	/**
	 * 获取签收人
	 *
	 * @return signName 签收人
	 */
	public String getSignName() {
		return signName;
	}

	/**
	 * 设置签收人
	 *
	 * @param signName 签收人
	 */
	public void setSignName(String signName) {
		this.signName = signName;
	}

	/**
	 * 获取签收时间
	 *
	 * @return signDate 签收时间
	 */
	public String getSignDate() {
		return signDate;
	}

	/**
	 * 设置签收时间
	 *
	 * @param signDate 签收时间
	 */
	public void setSignDate(String signDate) {
		this.signDate = signDate;
	}
}
