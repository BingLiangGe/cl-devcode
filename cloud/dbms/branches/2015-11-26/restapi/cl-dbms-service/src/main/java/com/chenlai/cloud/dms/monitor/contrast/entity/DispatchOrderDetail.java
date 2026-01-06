/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 派件订单扫描详情实体类
 * 
 * @author hardy.cui
 */
public class DispatchOrderDetail extends AbstractStaticEntity {
	private String orderNo;

	private String siteOperator;

	private Date scanDate;

	private String scanType;

	private String preOrNextStation;

	/**
	 * 获取 订单编号
	 *
	 * @return orderNo 订单编号
	 */
	public String getOrderNo() {
		return orderNo;
	}

	/**
	 * 设置 订单编号
	 *
	 * @param orderNo 订单编号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取 扫描员
	 *
	 * @return siteOperator 扫描员
	 */
	public String getSiteOperator() {
		return siteOperator;
	}

	/**
	 * 设置 扫描员
	 *
	 * @param siteOperator 扫描员
	 */
	public void setSiteOperator(String siteOperator) {
		this.siteOperator = siteOperator;
	}

	/**
	 * 获取 扫描时间
	 *
	 * @return scanDate 扫描时间
	 */
	public Date getScanDate() {
		return scanDate;
	}

	/**
	 * 设置 扫描时间
	 *
	 * @param scanDate 扫描时间
	 */
	public void setScanDate(Date scanDate) {
		this.scanDate = scanDate;
	}

	/**
	 * 获取 扫描类型
	 *
	 * @return scanType 扫描类型
	 */
	public String getScanType() {
		return scanType;
	}

	/**
	 * 设置 扫描类型
	 *
	 * @param scanType 扫描类型
	 */
	public void setScanType(String scanType) {
		this.scanType = scanType;
	}

	/**
	 * 获取/ 派件员/上一站
	 *
	 * @return preOrNextStation / 派件员/上一站
	 */
	public String getPreOrNextStation() {
		return preOrNextStation;
	}

	/**
	 * 设置/ 派件员/上一站
	 *
	 * @param preorNextStation / 派件员/上一站
	 */
	public void setPreOrNextStation(String preOrNextStation) {
		this.preOrNextStation = preOrNextStation;
	}
}
