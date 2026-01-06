/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 派件监控统计实体
 * 
 * @author hardy.cui
 */
public class DispatchOrder extends AbstractStaticEntity {
	private Integer arriveQuantity;

	private Integer dispatchQuantity;

	private Integer onlyArriveQuantity;

	private Integer onlyDispatchQuantity;

	/**
	 * 获取到件数量
	 *
	 * @return arriveQuantity 到件数量
	 */
	public Integer getArriveQuantity() {
		return arriveQuantity;
	}

	/**
	 * 设置到件数量
	 *
	 * @param arriveQuantity 到件数量
	 */
	public void setArriveQuantity(Integer arriveQuantity) {
		this.arriveQuantity = arriveQuantity;
	}

	/**
	 * 获取派件数量
	 *
	 * @return dispatchQuantity 派件数量
	 */
	public Integer getDispatchQuantity() {
		return dispatchQuantity;
	}

	/**
	 * 设置派件数量
	 *
	 * @param dispatchQuantity 派件数量
	 */
	public void setDispatchQuantity(Integer dispatchQuantity) {
		this.dispatchQuantity = dispatchQuantity;
	}

	/**
	 * 获取有到无派
	 *
	 * @return onlyArriveQuantity 有到无派
	 */
	public Integer getOnlyArriveQuantity() {
		return onlyArriveQuantity;
	}

	/**
	 * 设置有到无派
	 *
	 * @param onlyArriveQuantity 有到无派
	 */
	public void setOnlyArriveQuantity(Integer onlyArriveQuantity) {
		this.onlyArriveQuantity = onlyArriveQuantity;
	}

	/**
	 * 获取有派无到
	 *
	 * @return onlyDispatchQuantity 有派无到
	 */
	public Integer getOnlyDispatchQuantity() {
		return onlyDispatchQuantity;
	}

	/**
	 * 设置有派无到
	 *
	 * @param onlyDispatchQuantity 有派无到
	 */
	public void setOnlyDispatchQuantity(Integer onlyDispatchQuantity) {
		this.onlyDispatchQuantity = onlyDispatchQuantity;
	}
}
