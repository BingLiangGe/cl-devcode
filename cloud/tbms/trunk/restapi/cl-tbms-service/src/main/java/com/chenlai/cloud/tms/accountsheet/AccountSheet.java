/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.accountsheet;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 中心对账实体类
 * 
 * @author jerry.chen
 */
public class AccountSheet extends AbstractStaticEntity {

	private static final long serialVersionUID = 7494734354440514118L;

	private Integer sheetId;

	private Integer tenantId;

	private String sheetNo;

	private Integer sheetState;

	private Date createTime;

	private String branchCode;

	private String center;

	private String waybillNo;

	private String senderBranch;

	private String receiverDestination;

	private Integer quantity;

	private double weight;

	private double volume;

	private Integer pickupMethodId;

	private Integer shippingMethodId;

	private Integer transportTypeId;

	private Integer goodsTypeId;

	private double goodsPayment;

	private double collectAmount;

	private String backBillRemark;

	private String preSiteCode;

	private String preSiteCenter;

	private String nextSiteCode;

	private String nextSiteCenter;

	private double arTransferFee;

	private double arCollectFee;

	private double arGoodsPaymentFee;

	private double arOtherFee;

	private double apDeliveryFee;

	private double apCollectFee;

	private double apGoodsPaymentFee;

	private double apOtherFee;

	private Integer signState;

	private String signBranch;

	private Date signDate;

	private Integer lastModifier;

	private Date lastModifyTime;

	private String lastModifyBranch;

	private Integer confirmState;

	private Integer confirmer;

	private Date confirmTime;

	private Integer manual;

	private Date createTimeStart;

	private Date createTimeEnd;

	private List<String> waybillNos;

	private String arTransferFeeIsNull;

	private String apDeliveryFeeIsNull;

	private String dataFrom;

	private Integer calFeeMode;

	private String receiverBranch;

	private Integer version;

	/**
	 * 获取[货物类型]
	 *
	 * @return goodsTypeId [货物类型]
	 */
	public Integer getGoodsTypeId() {
		return goodsTypeId;
	}

	/**
	 * 设置[货物类型]
	 * 
	 * @param goodsTypeId [货物类型]
	 */
	public void setGoodsTypeId(Integer goodsTypeId) {
		this.goodsTypeId = goodsTypeId;
	}

	/**
	 * 获取[版本号]
	 *
	 * @return version 版本号
	 */
	public Integer getVersion() {
		return version;
	}

	/**
	 * 设置版本号
	 * 
	 * @param version 版本号
	 */
	public void setVersion(Integer version) {
		this.version = version;
	}

	/**
	 * 获取目的网点
	 *
	 * @return receiverBranch 目的网点
	 */
	public String getReceiverBranch() {
		return receiverBranch;
	}

	/**
	 * 设置目的网点
	 *
	 * @param receiverBranch 目的网点
	 */
	public void setReceiverBranch(String receiverBranch) {
		this.receiverBranch = receiverBranch;
	}

	/**
	 * 获取来源,记录账单产生的环节，包括：录单、中心到货、签收
	 *
	 * @return dataFrom 来源,记录账单产生的环节，包括：录单、中心到货、签收
	 */
	public String getDataFrom() {
		return dataFrom;
	}

	/**
	 * 设置来源,记录账单产生的环节，包括：录单、中心到货、签收
	 *
	 * @param dataFrom 来源,记录账单产生的环节，包括：录单、中心到货、签收
	 */
	public void setDataFrom(String dataFrom) {
		this.dataFrom = dataFrom;
	}

	/**
	 * 获取计费方式
	 *
	 * @return calFeeMode 计费方式
	 */
	public Integer getCalFeeMode() {
		return calFeeMode;
	}

	/**
	 * 设置计费方式
	 *
	 * @param calFeeMode 计费方式
	 */
	public void setCalFeeMode(Integer calFeeMode) {
		this.calFeeMode = calFeeMode;
	}

	/**
	 * 获取中转费为空
	 *
	 * @return arTransferFeeIsNull 中转费为空
	 */
	public String getArTransferFeeIsNull() {
		return arTransferFeeIsNull;
	}

	/**
	 * 设置中转费为空
	 *
	 * @param arTransferFeeIsNull 中转费为空
	 */
	public void setArTransferFeeIsNull(String arTransferFeeIsNull) {
		this.arTransferFeeIsNull = arTransferFeeIsNull;
	}

	/**
	 * 获取派件费为空
	 *
	 * @return apDeliveryFeeIsNull 派件费为空
	 */
	public String getApDeliveryFeeIsNull() {
		return apDeliveryFeeIsNull;
	}

	/**
	 * 设置派件费为空
	 *
	 * @param apDeliveryFeeIsNull 派件费为空
	 */
	public void setApDeliveryFeeIsNull(String apDeliveryFeeIsNull) {
		this.apDeliveryFeeIsNull = apDeliveryFeeIsNull;
	}

	/**
	 * 获取批量单号
	 *
	 * @return waybillNos 批量单号
	 */
	public List<String> getWaybillNos() {
		return waybillNos;
	}

	/**
	 * 设置批量单号
	 *
	 * @param waybillNos 批量单号
	 */
	public void setWaybillNos(List<String> waybillNos) {
		this.waybillNos = waybillNos;
	}

	/**
	 * 获取账单开始时间
	 *
	 * @return createTimeStart 账单开始时间
	 */
	public Date getCreateTimeStart() {
		return createTimeStart;
	}

	/**
	 * 设置账单开始时间
	 *
	 * @param createTimeStart 账单开始时间
	 */
	public void setCreateTimeStart(Date createTimeStart) {
		this.createTimeStart = createTimeStart;
	}

	/**
	 * 获取账单结束时间
	 *
	 * @return createTimeEnd 账单结束时间
	 */
	public Date getCreateTimeEnd() {
		return createTimeEnd;
	}

	/**
	 * 设置账单结束时间
	 *
	 * @param createTimeEnd 账单结束时间
	 */
	public void setCreateTimeEnd(Date createTimeEnd) {
		this.createTimeEnd = createTimeEnd;
	}

	/**
	 * 获取 对账单ID
	 *
	 * @return sheetId 对账单ID
	 */
	public Integer getSheetId() {
		return sheetId;
	}

	/**
	 * 设置 对账单ID
	 *
	 * @param sheetId 对账单ID
	 */
	public void setSheetId(Integer sheetId) {
		this.sheetId = sheetId;
	}

	/**
	 * 获取 租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取 账单编号
	 *
	 * @return sheetNo 账单编号
	 */
	public String getSheetNo() {
		return sheetNo;
	}

	/**
	 * 设置 账单编号
	 *
	 * @param sheetNo 账单编号
	 */
	public void setSheetNo(String sheetNo) {
		this.sheetNo = sheetNo;
	}

	/**
	 * 获取 批带状态
	 *
	 * @return sheetState 批带状态
	 */
	public Integer getSheetState() {
		return sheetState;
	}

	/**
	 * 设置 批带状态
	 *
	 * @param sheetState 批带状态
	 */
	public void setSheetState(Integer sheetState) {
		this.sheetState = sheetState;
	}

	/**
	 * 获取 账单时间
	 *
	 * @return createTime 账单时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置 账单时间
	 *
	 * @param createTime 账单时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取 当前所在网点
	 *
	 * @return branchCode 当前所在网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 当前所在网点
	 *
	 * @param branchCode 当前所在网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 当前所在网点中心
	 *
	 * @return center 当前所在网点中心
	 */
	public String getCenter() {
		return center;
	}

	/**
	 * 设置 当前所在网点中心
	 *
	 * @param center 当前所在网点中心
	 */
	public void setCenter(String center) {
		this.center = center;
	}

	/**
	 * 获取 运单编号
	 *
	 * @return waybillNo 运单编号
	 */
	public String getWaybillNo() {
		return waybillNo;
	}

	/**
	 * 设置 运单编号
	 *
	 * @param waybillNo 运单编号
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
	}

	/**
	 * 获取 寄件网点编号
	 *
	 * @return senderBranch 寄件网点编号
	 */
	public String getSenderBranch() {
		return senderBranch;
	}

	/**
	 * 设置 寄件网点编号
	 *
	 * @param senderBranch 寄件网点编号
	 */
	public void setSenderBranch(String senderBranch) {
		this.senderBranch = senderBranch;
	}

	/**
	 * 获取 目的地编号
	 *
	 * @return receiverDestination 目的地编号
	 */
	public String getReceiverDestination() {
		return receiverDestination;
	}

	/**
	 * 设置 目的地编号
	 *
	 * @param receiverDestination 目的地编号
	 */
	public void setReceiverDestination(String receiverDestination) {
		this.receiverDestination = receiverDestination;
	}

	/**
	 * 获取 件数
	 *
	 * @return quantity 件数
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置 件数
	 *
	 * @param quantity 件数
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取 重量
	 *
	 * @return weight 重量
	 */
	public double getWeight() {
		return weight;
	}

	/**
	 * 设置 重量
	 *
	 * @param weight 重量
	 */
	public void setWeight(double weight) {
		this.weight = weight;
	}

	/**
	 * 获取 体积
	 *
	 * @return volume 体积
	 */
	public double getVolume() {
		return volume;
	}

	/**
	 * 设置 体积
	 *
	 * @param volume 体积
	 */
	public void setVolume(double volume) {
		this.volume = volume;
	}

	/**
	 * 获取 收货方式ID
	 *
	 * @return pickupMethodId 收货方式ID
	 */
	public Integer getPickupMethodId() {
		return pickupMethodId;
	}

	/**
	 * 设置 收货方式ID
	 *
	 * @param pickupMethodId 收货方式ID
	 */
	public void setPickupMethodId(Integer pickupMethodId) {
		this.pickupMethodId = pickupMethodId;
	}

	/**
	 * 获取 送货方式ID
	 *
	 * @return shippingMethodId 送货方式ID
	 */
	public Integer getShippingMethodId() {
		return shippingMethodId;
	}

	/**
	 * 设置 送货方式ID
	 *
	 * @param shippingMethodId 送货方式ID
	 */
	public void setShippingMethodId(Integer shippingMethodId) {
		this.shippingMethodId = shippingMethodId;
	}

	/**
	 * 获取 运输类型ID
	 *
	 * @return transportTypeId 运输类型ID
	 */
	public Integer getTransportTypeId() {
		return transportTypeId;
	}

	/**
	 * 设置 运输类型ID
	 *
	 * @param transportTypeId 运输类型ID
	 */
	public void setTransportTypeId(Integer transportTypeId) {
		this.transportTypeId = transportTypeId;
	}

	/**
	 * 获取 代收货款
	 *
	 * @return goodsPayment 代收货款
	 */
	public double getGoodsPayment() {
		return goodsPayment;
	}

	/**
	 * 设置 代收货款
	 *
	 * @param goodsPayment 代收货款
	 */
	public void setGoodsPayment(double goodsPayment) {
		this.goodsPayment = goodsPayment;
	}

	/**
	 * 获取 到付款
	 *
	 * @return collectAmount 到付款
	 */
	public double getCollectAmount() {
		return collectAmount;
	}

	/**
	 * 设置 到付款
	 *
	 * @param collectAmount 到付款
	 */
	public void setCollectAmount(double collectAmount) {
		this.collectAmount = collectAmount;
	}

	/**
	 * 获取 回单备注
	 *
	 * @return backBillRemark 回单备注
	 */
	public String getBackBillRemark() {
		return backBillRemark;
	}

	/**
	 * 设置 回单备注
	 *
	 * @param backBillRemark 回单备注
	 */
	public void setBackBillRemark(String backBillRemark) {
		this.backBillRemark = backBillRemark;
	}

	/**
	 * 获取 上一站
	 *
	 * @return preSiteCode 上一站
	 */
	public String getPreSiteCode() {
		return preSiteCode;
	}

	/**
	 * 设置 上一站
	 *
	 * @param preSiteCode 上一站
	 */
	public void setPreSiteCode(String preSiteCode) {
		this.preSiteCode = preSiteCode;
	}

	/**
	 * 获取 上一站财务中心
	 *
	 * @return preSiteCenter 上一站财务中心
	 */
	public String getPreSiteCenter() {
		return preSiteCenter;
	}

	/**
	 * 设置 上一站财务中心
	 *
	 * @param preSiteCenter 上一站财务中心
	 */
	public void setPreSiteCenter(String preSiteCenter) {
		this.preSiteCenter = preSiteCenter;
	}

	/**
	 * 获取 下一站
	 *
	 * @return nextSiteCode 下一站
	 */
	public String getNextSiteCode() {
		return nextSiteCode;
	}

	/**
	 * 设置 下一站
	 *
	 * @param nextSiteCode 下一站
	 */
	public void setNextSiteCode(String nextSiteCode) {
		this.nextSiteCode = nextSiteCode;
	}

	/**
	 * 获取 下一站财务中心
	 *
	 * @return nextSiteCenter 下一站财务中心
	 */
	public String getNextSiteCenter() {
		return nextSiteCenter;
	}

	/**
	 * 设置 下一站财务中心
	 *
	 * @param nextSiteCenter 下一站财务中心
	 */
	public void setNextSiteCenter(String nextSiteCenter) {
		this.nextSiteCenter = nextSiteCenter;
	}

	/**
	 * 获取 应收中转费
	 *
	 * @return arTransferFee 应收中转费
	 */
	public double getArTransferFee() {
		return arTransferFee;
	}

	/**
	 * 设置 应收中转费
	 *
	 * @param arTransferFee 应收中转费
	 */
	public void setArTransferFee(double arTransferFee) {
		this.arTransferFee = arTransferFee;
	}

	/**
	 * 获取 应收到付手续费
	 *
	 * @return arCollectFee 应收到付手续费
	 */
	public double getArCollectFee() {
		return arCollectFee;
	}

	/**
	 * 设置 应收到付手续费
	 *
	 * @param arCollectFee 应收到付手续费
	 */
	public void setArCollectFee(double arCollectFee) {
		this.arCollectFee = arCollectFee;
	}

	/**
	 * 获取 应收货款手续费
	 *
	 * @return arGoodsPaymentFee 应收货款手续费
	 */
	public double getArGoodsPaymentFee() {
		return arGoodsPaymentFee;
	}

	/**
	 * 设置 应收货款手续费
	 *
	 * @param arGoodsPaymentFee 应收货款手续费
	 */
	public void setArGoodsPaymentFee(double arGoodsPaymentFee) {
		this.arGoodsPaymentFee = arGoodsPaymentFee;
	}

	/**
	 * 获取 其他应收费
	 *
	 * @return arOtherFee 其他应收费
	 */
	public double getArOtherFee() {
		return arOtherFee;
	}

	/**
	 * 设置 其他应收费
	 *
	 * @param arOtherFee 其他应收费
	 */
	public void setArOtherFee(double arOtherFee) {
		this.arOtherFee = arOtherFee;
	}

	/**
	 * 获取 应付派件费
	 *
	 * @return apDeliveryFee 应付派件费
	 */
	public double getApDeliveryFee() {
		return apDeliveryFee;
	}

	/**
	 * 设置 应付派件费
	 *
	 * @param apDeliveryFee 应付派件费
	 */
	public void setApDeliveryFee(double apDeliveryFee) {
		this.apDeliveryFee = apDeliveryFee;
	}

	/**
	 * 获取 应付到付手续费
	 *
	 * @return apCollectFee 应付到付手续费
	 */
	public double getApCollectFee() {
		return apCollectFee;
	}

	/**
	 * 设置 应付到付手续费
	 *
	 * @param apCollectFee 应付到付手续费
	 */
	public void setApCollectFee(double apCollectFee) {
		this.apCollectFee = apCollectFee;
	}

	/**
	 * 获取 应付货款手续费
	 *
	 * @return apGoodsPaymentFee 应付货款手续费
	 */
	public double getApGoodsPaymentFee() {
		return apGoodsPaymentFee;
	}

	/**
	 * 设置 应付货款手续费
	 *
	 * @param apGoodsPaymentFee 应付货款手续费
	 */
	public void setApGoodsPaymentFee(double apGoodsPaymentFee) {
		this.apGoodsPaymentFee = apGoodsPaymentFee;
	}

	/**
	 * 获取 其他应付费
	 *
	 * @return apOtherFee 其他应付费
	 */
	public double getApOtherFee() {
		return apOtherFee;
	}

	/**
	 * 设置 其他应付费
	 *
	 * @param apOtherFee 其他应付费
	 */
	public void setApOtherFee(double apOtherFee) {
		this.apOtherFee = apOtherFee;
	}

	/**
	 * 获取 签收状态
	 *
	 * @return signState 签收状态
	 */
	public Integer getSignState() {
		return signState;
	}

	/**
	 * 设置 签收状态
	 *
	 * @param signState 签收状态
	 */
	public void setSignState(Integer signState) {
		this.signState = signState;
	}

	/**
	 * 获取 签收网点
	 *
	 * @return signBranch 签收网点
	 */
	public String getSignBranch() {
		return signBranch;
	}

	/**
	 * 设置 签收网点
	 *
	 * @param signBranch 签收网点
	 */
	public void setSignBranch(String signBranch) {
		this.signBranch = signBranch;
	}

	/**
	 * 获取 签收时间
	 *
	 * @return signDate 签收时间
	 */
	public Date getSignDate() {
		return signDate;
	}

	/**
	 * 设置 签收时间
	 *
	 * @param signDate 签收时间
	 */
	public void setSignDate(Date signDate) {
		this.signDate = signDate;
	}

	/**
	 * 获取 最后修改人
	 *
	 * @return lastModifier 最后修改人
	 */
	public Integer getLastModifier() {
		return lastModifier;
	}

	/**
	 * 设置 最后修改人
	 *
	 * @param lastModifier 最后修改人
	 */
	public void setLastModifier(Integer lastModifier) {
		this.lastModifier = lastModifier;
	}

	/**
	 * 获取 最后修改时间
	 *
	 * @return lastModifyTime 最后修改时间
	 */
	public Date getLastModifyTime() {
		return lastModifyTime;
	}

	/**
	 * 设置 最后修改时间
	 *
	 * @param lastModifyTime 最后修改时间
	 */
	public void setLastModifyTime(Date lastModifyTime) {
		this.lastModifyTime = lastModifyTime;
	}

	/**
	 * 获取 最后修改网点
	 *
	 * @return lastModifyBranch 最后修改网点
	 */
	public String getLastModifyBranch() {
		return lastModifyBranch;
	}

	/**
	 * 设置 最后修改网点
	 *
	 * @param lastModifyBranch 最后修改网点
	 */
	public void setLastModifyBranch(String lastModifyBranch) {
		this.lastModifyBranch = lastModifyBranch;
	}

	/**
	 * 获取 确认状态 0：未确认 1：已确认
	 *
	 * @return confirmState 确认状态 0：未确认 1：已确认
	 */
	public Integer getConfirmState() {
		return confirmState;
	}

	/**
	 * 设置 确认状态 0：未确认 1：已确认
	 *
	 * @param confirmState 确认状态 0：未确认 1：已确认
	 */
	public void setConfirmState(Integer confirmState) {
		this.confirmState = confirmState;
	}

	/**
	 * 获取 确认人
	 *
	 * @return comfirmer 确认人
	 */
	public Integer getConfirmer() {
		return confirmer;
	}

	/**
	 * 设置 确认人
	 *
	 * @param comfirmer 确认人
	 */
	public void setConfirmer(Integer confirmer) {
		this.confirmer = confirmer;
	}

	/**
	 * 获取 确认时间
	 *
	 * @return confirmTime 确认时间
	 */
	public Date getConfirmTime() {
		return confirmTime;
	}

	/**
	 * 设置 确认时间
	 *
	 * @param confirmTime 确认时间
	 */
	public void setConfirmTime(Date confirmTime) {
		this.confirmTime = confirmTime;
	}

	/**
	 * 获取 手工算费
	 *
	 * @return manual 手工算费
	 */
	public Integer getManual() {
		return manual;
	}

	/**
	 * 设置 手工算费
	 *
	 * @param manual 手工算费
	 */
	public void setManual(Integer manual) {
		this.manual = manual;
	}
}
