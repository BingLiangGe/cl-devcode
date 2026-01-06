/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.contrast.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 签收监控，统计表实体
 * 
 * @author infi.wang
 */
public class SignOrder extends AbstractStaticEntity {

	private String siteCode;

	private Integer accountQuantity;

	private Integer transitQuantity;

	private Integer signedQuantity;

	private Integer unsignedQuantity;

	/**
	 * 获取 扫描网点
	 *
	 * @return siteCode 扫描网点
	 */
	public String getSiteCode() {
		return siteCode;
	}

	/**
	 * 设置 扫描网点
	 *
	 * @param siteCode 扫描网点
	 */
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	/**
	 * 获取 账单数量
	 *
	 * @return accountQuantity 账单数量
	 */
	public Integer getAccountQuantity() {
		return accountQuantity;
	}

	/**
	 * 设置 账单数量
	 *
	 * @param accountQuantity 账单数量
	 */
	public void setAccountQuantity(Integer accountQuantity) {
		this.accountQuantity = accountQuantity;
	}

	/**
	 * 获取 账单数量
	 *
	 * @return transitQuantity 账单数量
	 */
	public Integer getTransitQuantity() {
		return transitQuantity;
	}

	/**
	 * 设置 账单数量
	 *
	 * @param transitQuantity 账单数量
	 */
	public void setTransitQuantity(Integer transitQuantity) {
		this.transitQuantity = transitQuantity;
	}

	/**
	 * 获取 已签收数量
	 *
	 * @return signedQuantity 已签收数量
	 */
	public Integer getSignedQuantity() {
		return signedQuantity;
	}

	/**
	 * 设置 已签收数量
	 *
	 * @param signedQuantity 已签收数量
	 */
	public void setSignedQuantity(Integer signedQuantity) {
		this.signedQuantity = signedQuantity;
	}

	/**
	 * 获取 未签收数量
	 *
	 * @return unsignedQuantity 未签收数量
	 */
	public Integer getUnsignedQuantity() {
		return unsignedQuantity;
	}

	/**
	 * 设置 未签收数量
	 *
	 * @param unsignedQuantity 未签收数量
	 */
	public void setUnsignedQuantity(Integer unsignedQuantity) {
		this.unsignedQuantity = unsignedQuantity;
	}
}
