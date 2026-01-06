/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.entity;

import java.util.Date;
import java.util.List;

/**
 * 订单的查询条件
 * 
 * @author swing.luo
 */
public class OrderCondition {

	private Integer tenantId;

	private String orderNos;

	private List<String> orderNoList;

	private Integer senderCustomerId;

	private String sortingBranch;

	private Integer state;

	private String province;

	private String city;

	private String district;

	private Integer timeType;

	private List<String> queryTimes;

	private Date startTime;

	private Date endTime;

	private Integer settlementState;

	private Double paymentGoodsMin;

	private Double paymentGoodsMax;

	private List<String> branchCodes;

	private String branchCode;

	/**
	 * 签收目的地
	 */
	private String receiverDestination;

	/**
	 * 派件网点
	 */
	private String dispatchBranch;

	/**
	 * 签收状态 '0:未签收,1:已签收'
	 */
	private Integer signState;

	/**
	 * 是否货款查询
	 */
	private boolean isCollectQuery = false;

	/**
	 * 货款状态 fin_goodspaymentcollect 字段 0:未登记,1:派件已收,2:网点已返,3:中心已收
	 */
	private Integer collectState;

	/**
	 * 获取 #租户ID
	 *
	 * @return tenantId #租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置#租户ID
	 * 
	 * @param tenantId #租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取[订单编号]
	 *
	 * @return orderNo [订单编号]
	 */
	public String getOrderNos() {
		return orderNos;
	}

	/**
	 * 设置[订单编号] 多个
	 * 
	 * @param orderNo 订单编号
	 */
	public void setOrderNos(String orderNos) {
		this.orderNos = orderNos;
	}

	/**
	 * 将OrderNos字符串转换成List
	 *
	 * @return orderNo [订单编号]
	 */
	public List<String> getOrderNoList() {
		return orderNoList;
	}

	/**
	 * 设置寄件客户ID
	 *
	 * @param senderCustomerId 寄件客户ID
	 */
	public void setSenderCustomerId(Integer senderCustomerId) {
		this.senderCustomerId = senderCustomerId;
	}

	/**
	 * 获取寄件客户ID
	 *
	 * @return senderCustomerId 寄件客户ID
	 */
	public Integer getSenderCustomerId() {
		return this.senderCustomerId;
	}

	/**
	 * 获取[分拣网点编号（根据收件人地址解析出来，也可以输入或选择） ]
	 *
	 * @return sortingBranch [分拣网点编号（根据收件人地址解析出来，也可以输入或选择） ]
	 */
	public String getSortingBranch() {
		return sortingBranch;
	}

	/**
	 * 设置[分拣网点编号（根据收件人地址解析出来，也可以输入或选择） ]
	 * 
	 * @param sortingBranch [分拣网点编号（根据收件人地址解析出来，也可以输入或选择） ]
	 */
	public void setSortingBranch(String sortingBranch) {
		this.sortingBranch = sortingBranch;
	}

	/**
	 * 获取[#订单状态:1:下单; ]
	 *
	 * @return state [#订单状态:1:下单; ]
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置[#订单状态:1:下单; ]
	 * 
	 * @param state [#订单状态:1:下单; ]
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 设置收件省份
	 *
	 * @param Province 收件省份
	 */
	public void setProvince(String province) {
		this.province = province;
	}

	/**
	 * 获取收件省份
	 *
	 * @return Province 收件省份
	 */
	public String getProvince() {
		return this.province;
	}

	/**
	 * 设置收件人城市
	 *
	 * @param City 收件人城市
	 */
	public void setCity(String city) {
		this.city = city;
	}

	/**
	 * 获取收件人城市
	 *
	 * @return City 收件人城市
	 */
	public String getCity() {
		return this.city;
	}

	/**
	 * 设置收件人区县
	 *
	 * @param District 收件人区县
	 */
	public void setDistrict(String district) {
		this.district = district;
	}

	/**
	 * 获取收件人区县
	 *
	 * @return District 收件人区县
	 */
	public String getDistrict() {
		return this.district;
	}

	/**
	 * 
	 * 时间类型 值：1=下单时间，2=分拣时间
	 *
	 * @return
	 */
	public Integer getTimeType() {
		return timeType;
	}

	/**
	 * 时间类型 值：1=下单时间，2=分拣时间
	 *
	 * @param timeType
	 */
	public void setTimeType(Integer timeType) {
		this.timeType = timeType;
	}

	/**
	 * 
	 * 页面的时间控件值
	 *
	 * @return
	 */
	public List<String> getQueryTimes() {
		return queryTimes;
	}

	/**
	 * 
	 * 页面的时间控件值
	 *
	 * @param queryTimes
	 */
	public void setQueryTimes(List<String> queryTimes) {
		this.queryTimes = queryTimes;
	}

	/**
	 * 
	 * 返回开始时间<br>
	 * 在queryTimes中截取
	 * 
	 * @return
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 
	 * 返回结束时间<br>
	 * 在queryTimes中截取
	 *
	 * @return
	 */
	public Date getEndTime() {
		return endTime;
	}

	public void setOrderNoList(List<String> orderNoList) {
		this.orderNoList = orderNoList;
	}

	/**
	 * 
	 * 获取开始时间
	 *
	 * @param startTime
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 
	 * 获取结束时间
	 *
	 * @param endTime
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 设置结算状态 0=未结算，1=已结算
	 *
	 * @param settlementState 结算状态 0=未结算，1=已结算
	 */
	public void setSettlementState(Integer settlementState) {
		this.settlementState = settlementState;
	}

	/**
	 * 获取结算状态 0=未结算，1=已结算
	 *
	 * @return settlementState 结算状态 0=未结算，1=已结算
	 */
	public Integer getSettlementState() {
		return this.settlementState;
	}

	/**
	 * 获取最小金额
	 *
	 * @return paymentGoodsMin [paymentGoodsMin]
	 */
	public Double getPaymentGoodsMin() {
		return paymentGoodsMin;
	}

	/**
	 * 设置最小金额
	 * 
	 * @param paymentGoodsMin [paymentGoodsMin]
	 */
	public void setPaymentGoodsMin(Double paymentGoodsMin) {
		this.paymentGoodsMin = paymentGoodsMin;
	}

	/**
	 * 获取最大金额
	 *
	 * @return paymentGoodsMax [paymentGoodsMax]
	 */
	public Double getPaymentGoodsMax() {
		return paymentGoodsMax;
	}

	/**
	 * 设置最大金额
	 * 
	 * @param paymentGoodsMax [paymentGoodsMax]
	 */
	public void setPaymentGoodsMax(Double paymentGoodsMax) {
		this.paymentGoodsMax = paymentGoodsMax;
	}

	/**
	 * 
	 * 签收目的地
	 *
	 * @return
	 */
	public String getReceiverDestination() {
		return receiverDestination;
	}

	/**
	 * 
	 * 签收目的地
	 *
	 * @param receiverDestination
	 */
	public void setReceiverDestination(String receiverDestination) {
		this.receiverDestination = receiverDestination;
	}

	/**
	 * 
	 * 派送网点
	 *
	 * @return
	 */
	public String getDispatchBranch() {
		return dispatchBranch;
	}

	/**
	 * 
	 * 派送网点
	 *
	 * @param dispatchBranch
	 */
	public void setDispatchBranch(String dispatchBranch) {
		this.dispatchBranch = dispatchBranch;
	}

	/**
	 * 
	 * 签收状态
	 *
	 * @return
	 */
	public Integer getSignState() {
		return signState;
	}

	/**
	 * 
	 * 签收状态
	 *
	 * @param signState
	 */
	public void setSignState(Integer signState) {
		this.signState = signState;
	}

	/**
	 * 
	 * 货款状态
	 *
	 * @return
	 */
	public Integer getCollectState() {
		return collectState;
	}

	/**
	 * 货款状态
	 *
	 * @param collectState
	 */
	public void setCollectState(Integer collectState) {
		this.collectState = collectState;
	}

	/**
	 * 
	 * 是否货款查询
	 *
	 * @return
	 */
	public boolean isCollectQuery() {
		return isCollectQuery;
	}

	/**
	 * 
	 * 是否货款查询
	 *
	 * @param isGoodsPayment
	 */
	public void setCollectQuery(boolean isCollectQuery) {
		this.isCollectQuery = isCollectQuery;
	}

	/**
	 * 获取网点集
	 *
	 * @return branchCodes 网点集
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置网点集
	 * 
	 * @param branchCodes 网点集
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}

	/**
	 * 获取当前网点
	 *
	 * @return branchCode 当前网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置当前网点
	 * 
	 * @param branchCode 当前网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
}
