/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.collectionfee;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 代收货款登记实体类
 * 
 * @author jerry.chen
 */
public class GoodsPaymentCollect extends AbstractStaticEntity {

	private static final long serialVersionUID = -8541339215177707250L;

	private Integer collectId;

	private Integer tenantId;

	private String branchCode;

	private String waybillNo;

	private Double collectAmount;

	private Date collectDate;

	private Integer collector;

	private String collectDifference;

	private Integer paymentState;

	private String senderConfirm;

	private Integer payMethod;

	private Date updateTime;

	private Integer updateUser;

	private String orderNo;

	private Integer collectState;

	private String dispatchBranch;

	/**
	 * 
	 * 货款状态# 可选值：0-未登记；1-派件已收；2-网点已返；3-中心已收；
	 * 
	 * @author swing.luo
	 */
	public enum CollectState {
		/**
		 * 0-未登记
		 */
		NOT_REGIST(0, "未登记"),
		/**
		 * 1-派件(网点)已收
		 */
		SITE_RECEIVED(1, "派件(网点)已收"),
		/**
		 * 2-网点已返
		 */
		SITE_RETURN(2, "网点已返"),
		/**
		 * 3-中心已收
		 */
		CENTER_RECEIVED(3, "中心已收");

		private int value;

		private String name;

		private CollectState(Integer value, String name) {
			this.value = value;
			this.name = name;
		}

		public Integer getValue() {
			return value;
		}

		public String getName() {
			return name;
		}
	}

	/**
	 * 获取#登记ID
	 *
	 * @return collectId #登记ID
	 */
	public Integer getCollectId() {
		return collectId;
	}

	/**
	 * 设置#登记ID
	 *
	 * @param collectId #登记ID
	 */
	public void setCollectId(Integer collectId) {
		this.collectId = collectId;
	}

	/**
	 * 获取#租户ID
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
	 * 获取#操作网点
	 *
	 * @return branchCode #操作网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置#操作网点
	 *
	 * @param branchCode #操作网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取#运单编号
	 *
	 * @return waybillNo #运单编号
	 */
	public String getWaybillNo() {
		return waybillNo;
	}

	/**
	 * 设置#运单编号
	 *
	 * @param waybillNo #运单编号
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
	}

	/**
	 * 获取#实收货款
	 *
	 * @return collectAmount #实收货款
	 */
	public Double getCollectAmount() {
		return collectAmount;
	}

	/**
	 * 设置#实收货款
	 *
	 * @param collectAmount #实收货款
	 */
	public void setCollectAmount(Double collectAmount) {
		this.collectAmount = collectAmount;
	}

	/**
	 * 获取#收款日期
	 *
	 * @return collectDate #收款日期
	 */
	public Date getCollectDate() {
		return collectDate;
	}

	/**
	 * 设置#收款日期
	 *
	 * @param collectDate #收款日期
	 */
	public void setCollectDate(Date collectDate) {
		this.collectDate = collectDate;
	}

	/**
	 * 获取#收款人
	 *
	 * @return collector #收款人
	 */
	public Integer getCollector() {
		return collector;
	}

	/**
	 * 设置#收款人
	 *
	 * @param collector #收款人
	 */
	public void setCollector(Integer collector) {
		this.collector = collector;
	}

	/**
	 * 获取#差异原因
	 *
	 * @return collectDifference #差异原因
	 */
	public String getCollectDifference() {
		return collectDifference;
	}

	/**
	 * 设置#差异原因
	 *
	 * @param collectDifference #差异原因
	 */
	public void setCollectDifference(String collectDifference) {
		this.collectDifference = collectDifference;
	}

	/**
	 * 获取#货款状态
	 *
	 * @return paymentState #货款状态
	 */
	public Integer getPaymentState() {
		return paymentState;
	}

	/**
	 * 设置#货款状态
	 *
	 * @param paymentState #货款状态
	 */
	public void setPaymentState(Integer paymentState) {
		this.paymentState = paymentState;
	}

	/**
	 * 获取#寄方确认说明
	 *
	 * @return senderConfirm #寄方确认说明
	 */
	public String getSenderConfirm() {
		return senderConfirm;
	}

	/**
	 * 设置#寄方确认说明
	 *
	 * @param senderConfirm #寄方确认说明
	 */
	public void setSenderConfirm(String senderConfirm) {
		this.senderConfirm = senderConfirm;
	}

	/**
	 * 获取#收款支付方式ID
	 *
	 * @return payMethod #收款支付方式ID
	 */
	public Integer getPayMethod() {
		return payMethod;
	}

	/**
	 * 设置#收款支付方式ID
	 *
	 * @param payMethod #收款支付方式ID
	 */
	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
	}

	/**
	 * 获取#更新时间
	 *
	 * @return updateTime #更新时间
	 */
	public Date getUpdateTime() {
		return updateTime;
	}

	/**
	 * 设置#更新时间
	 *
	 * @param updateTime #更新时间
	 */
	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	/**
	 * 获取#更新人
	 *
	 * @return updateUser #更新人
	 */
	public Integer getUpdateUser() {
		return updateUser;
	}

	/**
	 * 设置#更新人
	 *
	 * @param updateUser #更新人
	 */
	public void setUpdateUser(Integer updateUser) {
		this.updateUser = updateUser;
	}

	/**
	 * 设置货款状态#可选值：0-未登记；1-派件已收；2-网点已返；3-中心已收；
	 *
	 * @param collectState 货款状态#可选值：0-未登记；1-派件已收；2-网点已返；3-中心已收；
	 */
	public void setCollectState(Integer collectState) {
		this.collectState = collectState;
	}

	/**
	 * 获取货款状态#可选值：0-未登记；1-派件已收；2-网点已返；3-中心已收；
	 *
	 * @return collectState 货款状态#可选值：0-未登记；1-派件已收；2-网点已返；3-中心已收；
	 */
	public Integer getCollectState() {
		return this.collectState;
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
	 * 获取订单编号
	 *
	 * @return orderNo 订单编号
	 */
	public String getOrderNo() {
		return this.orderNo;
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
	 * 获取派件网点
	 *
	 * @return dispatchBranch 派件网点
	 */
	public String getDispatchBranch() {
		return this.dispatchBranch;
	}

	/**
	 * 签收状态
	 * 
	 * @author infi.wang 2015-09-06
	 */
	public enum SignStatus {

		/**
		 * 签收状态
		 */
		SIGNED(1, "已签收"), UNSIGNED(0, "未签收");

		private int value;

		private String name;

		private SignStatus(int value, String name) {
			this.value = value;
			this.name = name;
		}

		public int getValue() {
			return value;
		}

		public String getName() {
			return name;
		}
	}
}
