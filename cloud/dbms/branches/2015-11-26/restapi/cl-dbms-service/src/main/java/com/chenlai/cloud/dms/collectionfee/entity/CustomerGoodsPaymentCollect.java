/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.collectionfee.entity;

import java.util.List;

import com.chenlai.cloud.dms.collectionfee.GoodsPaymentCollect;

/**
 * 代收货款登记自定义实体类
 * 
 * @author abin.ge
 */
@SuppressWarnings("serial")
public class CustomerGoodsPaymentCollect extends GoodsPaymentCollect {

	private List goodspayments;

	private Integer signstatus;

	private Integer customerId;

	private String belongCenter;

	/**
	 * 获取[代收货款登记集合]
	 *
	 * @return goodspayments [代收货款登记集合]
	 */
	public List getGoodspayments() {
		return goodspayments;
	}

	/**
	 * 设置[代收货款登记集合]
	 * 
	 * @param goodspayments [代收货款登记集合]
	 */
	public void setGoodspayments(List goodspayments) {
		this.goodspayments = goodspayments;
	}

	/**
	 * 获取[签收状态]
	 *
	 * @return signstatus [签收状态]
	 */
	public Integer getSignstatus() {
		return signstatus;
	}

	/**
	 * 设置[签收状态]
	 * 
	 * @param signstatus [签收状态]
	 */
	public void setSignstatus(Integer signstatus) {
		this.signstatus = signstatus;
	}

	/**
	 * 获取[客户ID]
	 *
	 * @return customerId [客户ID]
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置[客户ID]
	 * 
	 * @param customerId [customerId]
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取[寄件中心]
	 *
	 * @return belongCenter [寄件中心]
	 */
	public String getBelongCenter() {
		return belongCenter;
	}

	/**
	 * 设置[寄件中心]
	 * 
	 * @param belongCenter [寄件中心]
	 */
	public void setBelongCenter(String belongCenter) {
		this.belongCenter = belongCenter;
	}

}
