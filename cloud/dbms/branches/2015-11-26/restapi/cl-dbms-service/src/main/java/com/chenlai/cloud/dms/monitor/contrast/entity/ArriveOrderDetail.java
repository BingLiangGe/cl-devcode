/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 到件订单扫描详情实体类
 * 
 * @author hardy.cui
 */
public class ArriveOrderDetail extends AbstractStaticEntity {
	private String orderNo;

	private String siteOperator;

	private Date scanDate;

	private String scanType;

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
	 * 获取扫描员
	 *
	 * @return siteOperator 扫描员
	 */
	public String getSiteOperator() {
		return siteOperator;
	}

	/**
	 * 设置扫描员
	 *
	 * @param siteOperator 扫描员
	 */
	public void setSiteOperator(String siteOperator) {
		this.siteOperator = siteOperator;
	}

	/**
	 * 获取扫描时间
	 *
	 * @return scanDate 扫描时间
	 */
	public Date getScanDate() {
		return scanDate;
	}

	/**
	 * 设置扫描时间
	 *
	 * @param scanDate 扫描时间
	 */
	public void setScanDate(Date scanDate) {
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
}
