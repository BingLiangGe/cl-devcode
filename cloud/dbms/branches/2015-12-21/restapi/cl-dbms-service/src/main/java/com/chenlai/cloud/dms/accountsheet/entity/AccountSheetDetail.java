/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.accountsheet.entity;

import java.util.Date;

/**
 * 对账单明细实体类，是对账单主表的扩展类
 * 
 * @author infi.wang
 */
public class AccountSheetDetail extends AccountSheet {

	private String dispatchBranch;

	private String receiverProvince;

	private String receiverCity;

	private String receiverDistrict;

	private String receiverStreet;

	private String receiverAddress;

	private String siteOperator;

	private double totalFreight;

	private Integer payMethod;

	private Date orderTime;

	/**
	 * 获取派件网点
	 *
	 * @return dispatchBranch 派件网点
	 */
	public String getDispatchBranch() {
		return dispatchBranch;
	}

	/**
	 * 设置派件网点
	 *
	 * @param dispatchBranch 派件网点
	 */
	public void setDispatchBranch(String dispatchBranch) {
		this.dispatchBranch = dispatchBranch;
	}

	/**
	 * 获取收件人省份
	 *
	 * @return receiverProvince 收件人省份
	 */
	@Override
	public String getReceiverProvince() {
		return receiverProvince;
	}

	/**
	 * 设置收件人省份
	 *
	 * @param receiverProvince 收件人省份
	 */
	@Override
	public void setReceiverProvince(String receiverProvince) {
		this.receiverProvince = receiverProvince;
	}

	/**
	 * 获取收件人城市
	 *
	 * @return receiverCity 收件人城市
	 */
	@Override
	public String getReceiverCity() {
		return receiverCity;
	}

	/**
	 * 设置收件人城市
	 *
	 * @param receiverCity 收件人城市
	 */
	@Override
	public void setReceiverCity(String receiverCity) {
		this.receiverCity = receiverCity;
	}

	/**
	 * 获取收集人区县
	 *
	 * @return receiverDistrict 收集人区县
	 */
	@Override
	public String getReceiverDistrict() {
		return receiverDistrict;
	}

	/**
	 * 设置收集人区县
	 *
	 * @param receiverDistrict 收集人区县
	 */
	@Override
	public void setReceiverDistrict(String receiverDistrict) {
		this.receiverDistrict = receiverDistrict;
	}

	/**
	 * 获取收件人街道
	 *
	 * @return receiverStreet 收件人街道
	 */
	@Override
	public String getReceiverStreet() {
		return receiverStreet;
	}

	/**
	 * 设置收件人街道
	 *
	 * @param receiverStreet 收件人街道
	 */
	@Override
	public void setReceiverStreet(String receiverStreet) {
		this.receiverStreet = receiverStreet;
	}

	/**
	 * 获取收件人详细地址
	 *
	 * @return receiverAddress 收件人详细地址
	 */
	@Override
	public String getReceiverAddress() {
		return receiverAddress;
	}

	/**
	 * 设置收件人详细地址
	 *
	 * @param receiverAddress 收件人详细地址
	 */
	@Override
	public void setReceiverAddress(String receiverAddress) {
		this.receiverAddress = receiverAddress;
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
	 * 获取运费
	 *
	 * @return totalFreight 运费
	 */
	@Override
	public double getTotalFreight() {
		return totalFreight;
	}

	/**
	 * 设置运费
	 *
	 * @param totalFreight 运费
	 */
	@Override
	public void setTotalFreight(double totalFreight) {
		this.totalFreight = totalFreight;
	}

	/**
	 * 获取货款支付类型
	 *
	 * @return payMethod 货款支付类型
	 */
	@Override
	public Integer getPayMethod() {
		return payMethod;
	}

	/**
	 * 设置货款支付类型
	 *
	 * @param payMethod 货款支付类型
	 */
	@Override
	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
	}

	/**
	 * 获取订单时间
	 *
	 * @return orderTime 订单时间
	 */
	@Override
	public Date getOrderTime() {
		return orderTime;
	}

	/**
	 * 设置订单时间
	 *
	 * @param orderTime 订单时间
	 */
	@Override
	public void setOrderTime(Date orderTime) {
		this.orderTime = orderTime;
	}
}
