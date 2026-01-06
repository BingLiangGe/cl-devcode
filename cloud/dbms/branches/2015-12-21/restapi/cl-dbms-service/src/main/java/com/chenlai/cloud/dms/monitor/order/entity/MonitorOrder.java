/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.monitor.order.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 订单监控实体类
 * 
 * @author infi.wang
 */
public class MonitorOrder extends AbstractStaticEntity {

	private String senderCustomerId;

	private String senderCustomer;

	private Integer countNum;

	private Integer placeOrderQuantity;

	private Integer placeReceivQuantity;

	private Integer placeArriveQuantity;

	private Integer distributionQuantity;

	private Integer placeSignQuantity;

	private Integer problemQuantity;

	private Integer bounceQuantity;

	private Integer sortedQuantity;

	private Integer deliveringQuantity;

	private Integer inwarehouseQuantity;

	private Integer canceledQuantity;

	/**
	 * 获取已分捡数量
	 *
	 * @return sortedQuantity 已分捡数量
	 */
	public Integer getSortedQuantity() {
		return sortedQuantity;
	}

	/**
	 * 设置已分捡数量
	 *
	 * @param sortedQuantity 已分捡数量
	 */
	public void setSortedQuantity(Integer sortedQuantity) {
		this.sortedQuantity = sortedQuantity;
	}

	/**
	 * 获取派件中数量
	 *
	 * @return deliveringQuantity 派件中数量
	 */
	public Integer getDeliveringQuantity() {
		return deliveringQuantity;
	}

	/**
	 * 设置派件中数量
	 *
	 * @param deliveringQuantity 派件中数量
	 */
	public void setDeliveringQuantity(Integer deliveringQuantity) {
		this.deliveringQuantity = deliveringQuantity;
	}

	/**
	 * 获取留仓件数量
	 *
	 * @return inwarehouseQuantity 留仓件数量
	 */
	public Integer getInwarehouseQuantity() {
		return inwarehouseQuantity;
	}

	/**
	 * 设置留仓件数量
	 *
	 * @param inwarehouseQuantity 留仓件数量
	 */
	public void setInwarehouseQuantity(Integer inwarehouseQuantity) {
		this.inwarehouseQuantity = inwarehouseQuantity;
	}

	/**
	 * 获取已取消数量
	 *
	 * @return canceledQuantity 已取消数量
	 */
	public Integer getCanceledQuantity() {
		return canceledQuantity;
	}

	/**
	 * 设置已取消数量
	 *
	 * @param canceledQuantity 已取消数量
	 */
	public void setCanceledQuantity(Integer canceledQuantity) {
		this.canceledQuantity = canceledQuantity;
	}

	/**
	 * 获取寄件客户ID
	 *
	 * @return senderCustomerId 寄件客户ID
	 */
	public String getSenderCustomerId() {
		return senderCustomerId;
	}

	/**
	 * 设置寄件客户ID
	 *
	 * @param senderCustomerId 寄件客户ID
	 */
	public void setSenderCustomerId(String senderCustomerId) {
		this.senderCustomerId = senderCustomerId;
	}

	/**
	 * 获取寄件客户姓名
	 *
	 * @return senderCustomer 寄件客户姓名
	 */
	public String getSenderCustomer() {
		return senderCustomer;
	}

	/**
	 * 设置寄件客户姓名
	 *
	 * @param senderCustomer 寄件客户姓名
	 */
	public void setSenderCustomer(String senderCustomer) {
		this.senderCustomer = senderCustomer;
	}

	/**
	 * 获取票数
	 *
	 * @return countNum 票数
	 */
	public Integer getCountNum() {
		return countNum;
	}

	/**
	 * 设置票数
	 *
	 * @param countNum 票数
	 */
	public void setCountNum(Integer countNum) {
		this.countNum = countNum;
	}

	/**
	 * 获取已下单
	 *
	 * @return placeOrderQuantity 已下单
	 */
	public Integer getPlaceOrderQuantity() {
		return placeOrderQuantity;
	}

	/**
	 * 设置已下单
	 *
	 * @param placeOrderQuantity 已下单
	 */
	public void setPlaceOrderQuantity(Integer placeOrderQuantity) {
		this.placeOrderQuantity = placeOrderQuantity;
	}

	/**
	 * 获取已收货
	 *
	 * @return placeReceivQuantity 已收货
	 */
	public Integer getPlaceReceivQuantity() {
		return placeReceivQuantity;
	}

	/**
	 * 设置已收货
	 *
	 * @param placeReceivQuantity 已收货
	 */
	public void setPlaceReceivQuantity(Integer placeReceivQuantity) {
		this.placeReceivQuantity = placeReceivQuantity;
	}

	/**
	 * 获取已到件
	 *
	 * @return placeArriveQuantity 已到件
	 */
	public Integer getPlaceArriveQuantity() {
		return placeArriveQuantity;
	}

	/**
	 * 设置已到件
	 *
	 * @param placeArriveQuantity 已到件
	 */
	public void setPlaceArriveQuantity(Integer placeArriveQuantity) {
		this.placeArriveQuantity = placeArriveQuantity;
	}

	/**
	 * 获取配送中
	 *
	 * @return distributionQuantity 配送中
	 */
	public Integer getDistributionQuantity() {
		return distributionQuantity;
	}

	/**
	 * 设置配送中
	 *
	 * @param distributionQuantity 配送中
	 */
	public void setDistributionQuantity(Integer distributionQuantity) {
		this.distributionQuantity = distributionQuantity;
	}

	/**
	 * 获取已签收
	 *
	 * @return placeSignQuantity 已签收
	 */
	public Integer getPlaceSignQuantity() {
		return placeSignQuantity;
	}

	/**
	 * 设置已签收
	 *
	 * @param placeSignQuantity 已签收
	 */
	public void setPlaceSignQuantity(Integer placeSignQuantity) {
		this.placeSignQuantity = placeSignQuantity;
	}

	/**
	 * 获取问题件
	 *
	 * @return problemQuantity 问题件
	 */
	public Integer getProblemQuantity() {
		return problemQuantity;
	}

	/**
	 * 设置问题件
	 *
	 * @param problemQuantity 问题件
	 */
	public void setProblemQuantity(Integer problemQuantity) {
		this.problemQuantity = problemQuantity;
	}

	/**
	 * 获取退件数
	 *
	 * @return bounceQuantity 退件数
	 */
	public Integer getBounceQuantity() {
		return bounceQuantity;
	}

	/**
	 * 设置退件数
	 *
	 * @param bounceQuantity 退件数
	 */
	public void setBounceQuantity(Integer bounceQuantity) {
		this.bounceQuantity = bounceQuantity;
	}
}
