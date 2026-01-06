/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 到件监控统计实体
 * 
 * @author hardy.cui
 */
public class ArriveOrder extends AbstractStaticEntity {
	private Integer receiverQuantity;

	private Integer arriveQuantity;

	private Integer onlyReceiverQuantity;

	private Integer onlyArriveQuantity;

	/**
	 * 获取收件扫描数
	 *
	 * @return receiverQuantity 收件扫描数
	 */
	public Integer getReceiverQuantity() {
		return receiverQuantity;
	}

	/**
	 * 设置收件扫描数
	 *
	 * @param receiverQuantity 收件扫描数
	 */
	public void setReceiverQuantity(Integer receiverQuantity) {
		this.receiverQuantity = receiverQuantity;
	}

	/**
	 * 获取到件扫描数
	 *
	 * @return arriveQuantity 到件扫描数
	 */
	public Integer getArriveQuantity() {
		return arriveQuantity;
	}

	/**
	 * 设置到件扫描数
	 *
	 * @param arriveQuantity 到件扫描数
	 */
	public void setArriveQuantity(Integer arriveQuantity) {
		this.arriveQuantity = arriveQuantity;
	}

	/**
	 * 获取有收未到
	 *
	 * @return onlyreceiverQuantity 有收未到
	 */
	public Integer getOnlyReceiverQuantity() {
		return onlyReceiverQuantity;
	}

	/**
	 * 设置有收未到
	 *
	 * @param onlyreceiverQuantity 有收未到
	 */
	public void setOnlyReceiverQuantity(Integer onlyReceiverQuantity) {
		this.onlyReceiverQuantity = onlyReceiverQuantity;
	}

	/**
	 * 获取有到未收
	 *
	 * @return onlyarriveQuantity 有到未收
	 */
	public Integer getOnlyArriveQuantity() {
		return onlyArriveQuantity;
	}

	/**
	 * 设置有到未收
	 *
	 * @param onlyarriveQuantity 有到未收
	 */
	public void setOnlyArriveQuantity(Integer onlyArriveQuantity) {
		this.onlyArriveQuantity = onlyArriveQuantity;
	}
}
