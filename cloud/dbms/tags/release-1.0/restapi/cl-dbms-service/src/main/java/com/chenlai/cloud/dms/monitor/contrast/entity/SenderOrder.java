/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 发件监控统计实体
 * 
 * @author hardy.cui
 */
public class SenderOrder extends AbstractStaticEntity {

	private Integer senderQuantity;

	private Integer arriveQuantity;

	private Integer onlySenderQuantity;

	private Integer onlyArriveQuantity;

	/**
	 * 获取中心发送件
	 *
	 * @return senderQuantity 中心发送件
	 */
	public Integer getSenderQuantity() {
		return senderQuantity;
	}

	/**
	 * 设置中心发送件
	 *
	 * @param senderQuantity 中心发送件
	 */
	public void setSenderQuantity(Integer senderQuantity) {
		this.senderQuantity = senderQuantity;
	}

	/**
	 * 获取网点到件数
	 *
	 * @return arriveQuantity 网点到件数
	 */
	public Integer getArriveQuantity() {
		return arriveQuantity;
	}

	/**
	 * 设置网点到件数
	 *
	 * @param arriveQuantity 网点到件数
	 */
	public void setArriveQuantity(Integer arriveQuantity) {
		this.arriveQuantity = arriveQuantity;
	}

	/**
	 * 获取发有未到
	 *
	 * @return onlySenderQuantity 发有未到
	 */
	public Integer getOnlySenderQuantity() {
		return onlySenderQuantity;
	}

	/**
	 * 设置发有未到
	 *
	 * @param onlySenderQuantity 发有未到
	 */
	public void setOnlySenderQuantity(Integer onlySenderQuantity) {
		this.onlySenderQuantity = onlySenderQuantity;
	}

	/**
	 * 获取有到未发
	 *
	 * @return onlyArriveQuantity 有到未发
	 */
	public Integer getOnlyArriveQuantity() {
		return onlyArriveQuantity;
	}

	/**
	 * 设置有到未发
	 *
	 * @param onlyArrivQuantity 有到未发
	 */
	public void setOnlyArriveQuantity(Integer onlyArriveQuantity) {
		this.onlyArriveQuantity = onlyArriveQuantity;
	}
}
