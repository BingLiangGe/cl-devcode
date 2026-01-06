/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.quote.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 费用报价实体
 * 
 * @author jerry.chen
 */
public class QuotePrice extends AbstractStaticEntity {

	private static final long serialVersionUID = -7076584191451658671L;

	private Integer quoteId;

	private Integer tenantId;

	private String quoteName;

	private String branchCode;

	private Integer calFeeMode;

	private Integer getValueMode;

	private Integer goodsTypeId;

	private Integer transportTypeId;

	private Integer pickupMethodId;

	private Integer shippingMethodId;

	private Integer isPaymentCollect;

	private Integer isBackBill;

	private Integer quoteType;

	private String customerGroup;

	private String senderRegion;

	private String destinationRegion;

	private double minimumCharge;

	private Date startTime;

	private Date endTime;

	private Integer creator;

	private Date createTime;

	private double weight;

	private double volume;

	private Integer counts;

	private boolean isPaymentCollectAndBackBill;

	private List<QuotePriceDetail> details;

	private boolean showAlert;

	/**
	 * 获取是否不弹框提示
	 *
	 * @return showAlert 是否不弹框提示
	 */
	public boolean isShowAlert() {
		return showAlert;
	}

	/**
	 * 设置是否不弹框提示
	 * 
	 * @param showAlert 是否不弹框提示
	 */
	public void setShowAlert(boolean showAlert) {
		this.showAlert = showAlert;
	}

	/**
	 * 获取报价表达式明细
	 *
	 * @return details 报价表达式明细
	 */
	public List<QuotePriceDetail> getDetails() {
		return details;
	}

	/**
	 * 设置报价表达式明细
	 *
	 * @param details 报价表达式明细
	 */
	public void setDetails(List<QuotePriceDetail> details) {
		this.details = details;
	}

	/**
	 * 获取报价ID
	 *
	 * @return quoteId 报价ID
	 */
	public Integer getQuoteId() {
		return quoteId;
	}

	/**
	 * 设置报价ID
	 *
	 * @param quoteId 报价ID
	 */
	public void setQuoteId(Integer quoteId) {
		this.quoteId = quoteId;
	}

	/**
	 * 获取租户ID（必填）
	 *
	 * @return tenantId 租户ID（必填）
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID（必填）
	 *
	 * @param tenantId 租户ID（必填）
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取报价名称
	 *
	 * @return quoteName 报价名称
	 */
	public String getQuoteName() {
		return quoteName;
	}

	/**
	 * 设置报价名称
	 *
	 * @param quoteName 报价名称
	 */
	public void setQuoteName(String quoteName) {
		this.quoteName = quoteName;
	}

	/**
	 * 获取网点编号（必填）
	 *
	 * @return branchCode 网点编号（必填）
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点编号（必填）
	 *
	 * @param branchCode 网点编号（必填）
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取计费方式（必填）
	 *
	 * @return calFeeMode 计费方式（必填）
	 */
	public Integer getCalFeeMode() {
		return calFeeMode;
	}

	/**
	 * 设置计费方式（必填）
	 *
	 * @param calFeeMode 计费方式（必填）
	 */
	public void setCalFeeMode(Integer calFeeMode) {
		this.calFeeMode = calFeeMode;
	}

	/**
	 * 获取取重方式
	 *
	 * @return getValueMode 取重方式
	 */
	public Integer getGetValueMode() {
		return getValueMode;
	}

	/**
	 * 设置取重方式
	 *
	 * @param getValueMode 取重方式
	 */
	public void setGetValueMode(Integer getValueMode) {
		this.getValueMode = getValueMode;
	}

	/**
	 * 获取货物类型
	 *
	 * @return goodsTypeId 货物类型
	 */
	public Integer getGoodsTypeId() {
		return goodsTypeId;
	}

	/**
	 * 设置货物类型
	 *
	 * @param goodsTypeId 货物类型
	 */
	public void setGoodsTypeId(Integer goodsTypeId) {
		this.goodsTypeId = goodsTypeId;
	}

	/**
	 * 获取运输类型
	 *
	 * @return transportTypeId 运输类型
	 */
	public Integer getTransportTypeId() {
		return transportTypeId;
	}

	/**
	 * 设置运输类型
	 *
	 * @param transportTypeId 运输类型
	 */
	public void setTransportTypeId(Integer transportTypeId) {
		this.transportTypeId = transportTypeId;
	}

	/**
	 * 获取收货方式
	 *
	 * @return pickupMethodId 收货方式
	 */
	public Integer getPickupMethodId() {
		return pickupMethodId;
	}

	/**
	 * 设置收货方式
	 *
	 * @param pickupMethodId 收货方式
	 */
	public void setPickupMethodId(Integer pickupMethodId) {
		this.pickupMethodId = pickupMethodId;
	}

	/**
	 * 获取送货方式
	 *
	 * @return shippingMethodId 送货方式
	 */
	public Integer getShippingMethodId() {
		return shippingMethodId;
	}

	/**
	 * 设置送货方式
	 *
	 * @param shippingMethodId 送货方式
	 */
	public void setShippingMethodId(Integer shippingMethodId) {
		this.shippingMethodId = shippingMethodId;
	}

	/**
	 * 获取代收货款 可选值：1-是； 0-否(isPaymentCollectAndBackBill设置为true此条件不起作用)
	 *
	 * @return isPaymentCollect 代收货款 可选值：1-是； 0-否(isPaymentCollectAndBackBill设置为true此条件不起作用)
	 */
	public Integer getIsPaymentCollect() {
		return isPaymentCollect;
	}

	/**
	 * 设置代收货款 可选值：1-是； 0-否(isPaymentCollectAndBackBill设置为true此条件不起作用)
	 *
	 * @param isPaymentCollect 代收货款 可选值：1-是； 0-否(isPaymentCollectAndBackBill设置为true此条件不起作用)
	 */
	public void setIsPaymentCollect(Integer isPaymentCollect) {
		this.isPaymentCollect = isPaymentCollect;
	}

	/**
	 * 获取回单
	 *
	 * @return isBackBill 回单 可选值：1-是； 0-否(isPaymentCollectAndBackBill设置为true此条件不起作用)
	 */
	public Integer getIsBackBill() {
		return isBackBill;
	}

	/**
	 * 设置回单 可选值：1-是； 0-否(isPaymentCollectAndBackBill设置为true此条件不起作用)
	 *
	 * @param isBackBill 回单 可选值：1-是； 0-否(isPaymentCollectAndBackBill设置为true此条件不起作用)
	 */
	public void setIsBackBill(Integer isBackBill) {
		this.isBackBill = isBackBill;
	}

	/**
	 * 获取报价类型（必填）可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
	 *
	 * @return quoteType 报价类型（必填）可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
	 */
	public Integer getQuoteType() {
		return quoteType;
	}

	/**
	 * 设置报价类型（必填）可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
	 *
	 * @param quoteType 报价类型（必填）可选值：1-客户运费报价；2-中转费用报价；3-派件费用报价
	 */
	public void setQuoteType(Integer quoteType) {
		this.quoteType = quoteType;
	}

	/**
	 * 获取客户组
	 *
	 * @return customerGroup 客户组
	 */
	public String getCustomerGroup() {
		return customerGroup;
	}

	/**
	 * 设置客户组
	 *
	 * @param customerGroup 客户组
	 */
	public void setCustomerGroup(String customerGroup) {
		this.customerGroup = customerGroup;
	}

	/**
	 * 获取寄件区域
	 *
	 * @return senderRegion 寄件区域
	 */
	public String getSenderRegion() {
		return senderRegion;
	}

	/**
	 * 设置寄件区域
	 *
	 * @param senderRegion 寄件区域
	 */
	public void setSenderRegion(String senderRegion) {
		this.senderRegion = senderRegion;
	}

	/**
	 * 获取目的区域（必填）
	 *
	 * @return destinationRegion 目的区域（必填）
	 */
	public String getDestinationRegion() {
		return destinationRegion;
	}

	/**
	 * 设置目的区域（必填）
	 *
	 * @param destinationRegion 目的区域（必填）
	 */
	public void setDestinationRegion(String destinationRegion) {
		this.destinationRegion = destinationRegion;
	}

	/**
	 * 获取最低收费
	 *
	 * @return minimumCharge 最低收费
	 */
	public double getMinimumCharge() {
		return minimumCharge;
	}

	/**
	 * 设置最低收费
	 *
	 * @param minimumCharge 最低收费
	 */
	public void setMinimumCharge(double minimumCharge) {
		this.minimumCharge = minimumCharge;
	}

	/**
	 * 获取开始时间
	 *
	 * @return startTime 开始时间
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置开始时间
	 *
	 * @param startTime 开始时间
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取结束时间
	 *
	 * @return endTime 结束时间
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置结束时间
	 *
	 * @param endTime 结束时间
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 获取创建人
	 *
	 * @return creator 创建人
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置创建人
	 *
	 * @param creator 创建人
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取创建时间
	 *
	 * @return createTime 创建时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置创建时间
	 *
	 * @param createTime 创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取重量（重量、体积、件数三者必选其一）
	 *
	 * @return weight 重量（重量、体积、件数三者必选其一）
	 */
	public double getWeight() {
		return weight;
	}

	/**
	 * 设置重量（重量、体积、件数三者必选其一）
	 * 
	 * @param weight 重量（重量、体积、件数三者必选其一）
	 */
	public void setWeight(double weight) {
		this.weight = weight;
	}

	/**
	 * 获取体积（重量、体积、件数三者必选其一）
	 *
	 * @return volume 体积（重量、体积、件数三者必选其一）
	 */
	public double getVolume() {
		return volume;
	}

	/**
	 * 设置体积（重量、体积、件数三者必选其一）
	 * 
	 * @param volume 体积（重量、体积、件数三者必选其一）
	 */
	public void setVolume(double volume) {
		this.volume = volume;
	}

	/**
	 * 获取件数（重量、体积、件数三者必选其一）
	 *
	 * @return counts 件数（重量、体积、件数三者必选其一）
	 */
	public Integer getCounts() {
		return counts;
	}

	/**
	 * 设置件数（重量、体积、件数三者必选其一）
	 * 
	 * @param counts 件数（重量、体积、件数三者必选其一）
	 */
	public void setCounts(Integer counts) {
		this.counts = counts;
	}

	/**
	 * 获取是否开启货款和回单的过虑 可选值：true-开启 ，false-关闭 （必填）DBMS要求不管是否打勾都不做货款和回单过虑
	 *
	 * @return isPaymentCollectAndBackBill 是否开启货款和回单的过虑 可选值：true-开启 ，false-关闭 （必填）DBMS要求不管是否打勾都不做货款和回单过虑
	 */
	public boolean isPaymentCollectAndBackBill() {
		return isPaymentCollectAndBackBill;
	}

	/**
	 * 设置是否开启货款和回单的过虑 可选值：true-开启 ，false-关闭 （必填）DBMS要求不管是否打勾都不做货款和回单过虑
	 * 
	 * @param isPaymentCollectAndBackBill 是否开启货款和回单的过虑 可选值：true-开启 ，false-关闭 （必填）DBMS要求不管是否打勾都不做货款和回单过虑
	 */
	public void setPaymentCollectAndBackBill(boolean isPaymentCollectAndBackBill) {
		this.isPaymentCollectAndBackBill = isPaymentCollectAndBackBill;
	}
}
