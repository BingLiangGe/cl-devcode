/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.accountsheet.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 中心对账实体类
 * 
 * @author jerry.chen
 */
public class AccountSheet extends AbstractStaticEntity implements Cloneable {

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

	private List<String> orderNos;

	private Integer apDeliveryFeeIsNull;

	private Integer weightIsNull;

	private Integer destinationIsNull;

	private Integer senderBranchIsNull;

	private String receiverBranch;

	private String orderNo;

	private double realWeight;

	private String scanner;

	private Date signDateStart;

	private Date signDateEnd;

	private Date ordertTmeStart;

	private Date ordertTmeEnd;

	private String receiverProvince;

	private String receiverCity;

	private String receiverDistrict;

	private String receiverStreet;

	private String receiverAddress;

	private double totalFreight;

	private Integer payMethod;

	private Date orderTime;

	private Integer payGoodsMethod;

	private String senderBranchCode;

	private Integer settlementType;

	private Integer payGoodsMethodFalse;

	private String senderCode;

	private Integer sheetQueryType;

	private String clientCode;

	private double premium;

	private double insureMoney;

	private List<String> waybillNos;

	private boolean isEBMS;

	private List<String> branchCodes;

	private String queryType;

	private Integer queryState;

	/**
	 * 
	 * 确认状态枚举值
	 * 
	 * @author lance.lin
	 */
	public enum confirmState {

		UNCONFIRMED(0, "未确认"), CONFIRMED(1, "已确认");

		private int value;

		private String name;

		private confirmState(int value, String name) {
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

	/**
	 * 
	 * 签收状态
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date：2015年9月18日-下午3:10:55
	 */
	public enum enumSignState {
		SIGNED(1, "已签收"), UNSIGNED(0, "未签收");

		private int value;

		private String name;

		private enumSignState(int value, String name) {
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

	/**
	 * 
	 * 账单状态 枚举值（ 0:未批带 1：已批带 2：批带后修改）
	 * 
	 * @author lance.lin
	 */
	public enum sheetSate {

		NOTTOTAKE(0, "未批带"), HASBEENAPPROVED(1, "已批带"), AFTERBATCHUPDATE(1, "批带后修改");

		private int value;

		private String name;

		private sheetSate(int value, String name) {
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

	/**
	 * 
	 * 付款方式 枚举值（ 1001=寄付，1002=到付 ，1003=回付，1007=自动扣款）
	 * 
	 * @author lance.lin
	 */
	public enum settlementType {

		TOPAY(1001, "寄付"), SENDPAY(1002, "到付"), PAYBACK(1003, "回付"), DEBIT(1007, "自动扣款");

		private int value;

		private String name;

		private settlementType(int value, String name) {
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
	 * 获取订单重量为空
	 *
	 * @return weightIsNull 订单重量为空
	 */
	public Integer getWeightIsNull() {
		return weightIsNull;
	}

	/**
	 * 设置订单重量为空
	 * 
	 * @param weightIsNull 订单重量为空
	 */
	public void setWeightIsNull(Integer weightIsNull) {
		this.weightIsNull = weightIsNull;
	}

	/**
	 * 获取派件费为空
	 *
	 * @return apDeliveryFeeIsNull 派件费为空
	 */
	public Integer getApDeliveryFeeIsNull() {
		return apDeliveryFeeIsNull;
	}

	/**
	 * 设置派件费为空
	 *
	 * @param apDeliveryFeeIsNull 派件费为空
	 */
	public void setApDeliveryFeeIsNull(Integer apDeliveryFeeIsNull) {
		this.apDeliveryFeeIsNull = apDeliveryFeeIsNull;
	}

	/**
	 * 获取批量单号
	 *
	 * @return orderNos 批量单号
	 */
	public List<String> getOrderNos() {
		return orderNos;
	}

	/**
	 * 设置批量单号
	 *
	 * @param orderNos 批量单号
	 */
	public void setOrderNos(List<String> orderNos) {
		this.orderNos = orderNos;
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

	/**
	 * 获取订单编号
	 *
	 * @return orderNo 订单编号
	 */
	public String getOrderNo() {
		return orderNo;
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
	 * 获取称重重量
	 *
	 * @return realWeight 称重重量
	 */
	public double getRealWeight() {
		return realWeight;
	}

	/**
	 * 设置称重重量
	 * 
	 * @param realWeight 称重重量
	 */
	public void setRealWeight(double realWeight) {
		this.realWeight = realWeight;
	}

	/**
	 * 获取扫描人
	 *
	 * @return scanner 扫描人
	 */
	public String getScanner() {
		return scanner;
	}

	/**
	 * 设置扫描人
	 * 
	 * @param scanner 扫描人
	 */
	public void setScanner(String scanner) {
		this.scanner = scanner;
	}

	/**
	 * 获取签收开始时间
	 *
	 * @return signDateStart 签收开始时间
	 */
	public Date getSignDateStart() {
		return signDateStart;
	}

	/**
	 * 设置签收开始时间
	 * 
	 * @param signDateStart 签收开始时间
	 */
	public void setSignDateStart(Date signDateStart) {
		this.signDateStart = signDateStart;
	}

	/**
	 * 获取签收结束时间
	 *
	 * @return signDateEnd 签收结束时间
	 */
	public Date getSignDateEnd() {
		return signDateEnd;
	}

	/**
	 * 设置签收结束时间
	 * 
	 * @param signDateEnd 签收结束时间
	 */
	public void setSignDateEnd(Date signDateEnd) {
		this.signDateEnd = signDateEnd;
	}

	/**
	 * 获取订单开始时间
	 *
	 * @return ordertTmeStart 订单开始时间
	 */
	public Date getOrdertTmeStart() {
		return ordertTmeStart;
	}

	/**
	 * 设置订单开始时间
	 * 
	 * @param ordertTmeStart 订单开始时间
	 */
	public void setOrdertTmeStart(Date ordertTmeStart) {
		this.ordertTmeStart = ordertTmeStart;
	}

	/**
	 * 获取订单结束时间
	 *
	 * @return ordertTmeEnd 订单结束时间
	 */
	public Date getOrdertTmeEnd() {
		return ordertTmeEnd;
	}

	/**
	 * 设置订单结束时间
	 * 
	 * @param ordertTmeEnd 订单结束时间
	 */
	public void setOrdertTmeEnd(Date ordertTmeEnd) {
		this.ordertTmeEnd = ordertTmeEnd;
	}

	/**
	 * 获取收件人省份
	 *
	 * @return receiverProvince收件人省份
	 */
	public String getReceiverProvince() {
		return receiverProvince;
	}

	/**
	 * 设置收件人省份
	 * 
	 * @param receiverProvince 收件人省份
	 */
	public void setReceiverProvince(String receiverProvince) {
		this.receiverProvince = receiverProvince;
	}

	/**
	 * 获取收件人城市
	 *
	 * @return receiverCity 收件人城市
	 */
	public String getReceiverCity() {
		return receiverCity;
	}

	/**
	 * 设置收件人城市
	 * 
	 * @param receiverCity 收件人城市
	 */
	public void setReceiverCity(String receiverCity) {
		this.receiverCity = receiverCity;
	}

	/**
	 * 获取收件人区县
	 *
	 * @return receiverDistrict 收件人区县
	 */
	public String getReceiverDistrict() {
		return receiverDistrict;
	}

	/**
	 * 设置收件人区县
	 * 
	 * @param receiverDistrict 收件人区县
	 */
	public void setReceiverDistrict(String receiverDistrict) {
		this.receiverDistrict = receiverDistrict;
	}

	/**
	 * 获取收件人街道
	 *
	 * @return receiverStreet 收件人街道
	 */
	public String getReceiverStreet() {
		return receiverStreet;
	}

	/**
	 * 设置收件人街道
	 * 
	 * @param receiverStreet 收件人街道
	 */
	public void setReceiverStreet(String receiverStreet) {
		this.receiverStreet = receiverStreet;
	}

	/**
	 * 获取收件人详细地址
	 *
	 * @return receiverAddress 收件人详细地址
	 */
	public String getReceiverAddress() {
		return receiverAddress;
	}

	/**
	 * 设置收件人详细地址
	 * 
	 * @param receiverAddress 收件人详细地址
	 */
	public void setReceiverAddress(String receiverAddress) {
		this.receiverAddress = receiverAddress;
	}

	/**
	 * 获取运费
	 *
	 * @return totalFreight 运费
	 */
	public double getTotalFreight() {
		return totalFreight;
	}

	/**
	 * 设置运费
	 * 
	 * @param totalFreight 运费
	 */
	public void setTotalFreight(double totalFreight) {
		this.totalFreight = totalFreight;
	}

	/**
	 * 获取货款支付类型
	 *
	 * @return payMethod 货款支付类型
	 */
	public Integer getPayMethod() {
		return payMethod;
	}

	/**
	 * 设置货款支付类型
	 * 
	 * @param payMethod 货款支付类型
	 */
	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
	}

	/**
	 * 获取订单时间
	 *
	 * @return orderTime 订单时间
	 */
	public Date getOrderTime() {
		return orderTime;
	}

	/**
	 * 设置订单时间
	 * 
	 * @param orderTime 订单时间
	 */
	public void setOrderTime(Date orderTime) {
		this.orderTime = orderTime;
	}

	/**
	 * 获取目的地为空
	 *
	 * @return destinationIsNull 目的地为空
	 */
	public Integer getDestinationIsNull() {
		return destinationIsNull;
	}

	/**
	 * 设置目的地为空
	 * 
	 * @param destinationIsNull 目的地为空
	 */
	public void setDestinationIsNull(Integer destinationIsNull) {
		this.destinationIsNull = destinationIsNull;
	}

	/**
	 * 获取客户为空
	 *
	 * @return senderBranchIsNull 客户为空
	 */
	public Integer getSenderBranchIsNull() {
		return senderBranchIsNull;
	}

	/**
	 * 设置客户为空
	 * 
	 * @param senderBranchIsNull 客户为空
	 */
	public void setSenderBranchIsNull(Integer senderBranchIsNull) {
		this.senderBranchIsNull = senderBranchIsNull;
	}

	/**
	 * 获取货款支付方式
	 *
	 * @return payGoodsMethod 货款支付方式
	 */
	public Integer getPayGoodsMethod() {
		return payGoodsMethod;
	}

	/**
	 * 设置货款支付方式
	 * 
	 * @param payGoodsMethod 货款支付方式
	 */
	public void setPayGoodsMethod(Integer payGoodsMethod) {
		this.payGoodsMethod = payGoodsMethod;
	}

	/**
	 * 获取寄件网点编号
	 *
	 * @return senderBranchCode 寄件网点编号
	 */
	public String getSenderBranchCode() {
		return senderBranchCode;
	}

	/**
	 * 设置寄件网点编号
	 * 
	 * @param senderBranchCode 寄件网点编号
	 */
	public void setSenderBranchCode(String senderBranchCode) {
		this.senderBranchCode = senderBranchCode;
	}

	/**
	 * 获取付款方式 1=到付，2=寄付
	 *
	 * @return settlementType 付款方式 1=到付，2=寄付
	 */
	public Integer getSettlementType() {
		return settlementType;
	}

	/**
	 * 设置付款方式 1=到付，2=寄付
	 * 
	 * @param settlementType 付款方式 1=到付，2=寄付
	 */
	public void setSettlementType(Integer settlementType) {
		this.settlementType = settlementType;
	}

	/**
	 * 获取货款支付方式虚伪的值（用来判断对账表中的值是否为空）
	 *
	 * @return payGoodsMethodFalse 货款支付方式虚伪的值（用来判断对账表中的值是否为空）
	 */
	public Integer getPayGoodsMethodFalse() {
		return payGoodsMethodFalse;
	}

	/**
	 * 设置货款支付方式虚伪的值（用来判断对账表中的值是否为空）
	 * 
	 * @param payGoodsMethodFalse 货款支付方式虚伪的值（用来判断对账表中的值是否为空）
	 */
	public void setPayGoodsMethodFalse(Integer payGoodsMethodFalse) {
		this.payGoodsMethodFalse = payGoodsMethodFalse;
	}

	/**
	 * 派件员
	 */
	public String getSenderCode() {
		return senderCode;
	}

	/**
	 * 派件员
	 *
	 * @return senderId
	 */
	public void setSenderCode(String senderCode) {
		this.senderCode = senderCode;
	}

	@Override
	public AccountSheet clone() {
		AccountSheet accountSheet = null;
		try {
			accountSheet = (AccountSheet) super.clone();
		} catch (CloneNotSupportedException e) {
		}
		return accountSheet;
	}

	/**
	 * 获取查询状态（用来判断是否是网点对账确认的查询）
	 *
	 * @return sheetQueryType 查询状态（用来判断是否是网点对账确认的查询）
	 */
	public Integer getSheetQueryType() {
		return sheetQueryType;
	}

	/**
	 * 设置查询状态（用来判断是否是网点对账确认的查询）
	 * 
	 * @param sheetQueryType 查询状态（用来判断是否是网点对账确认的查询）
	 */
	public void setSheetQueryType(Integer sheetQueryType) {
		this.sheetQueryType = sheetQueryType;
	}

	/**
	 * 获取寄件客户编号
	 *
	 * @return clientCode 寄件客户编号
	 */
	public String getClientCode() {
		return clientCode;
	}

	/**
	 * 设置寄件客户编号
	 *
	 * @param clientCode 寄件客户编号
	 */
	public void setClientCode(String clientCode) {
		this.clientCode = clientCode;
	}

	/**
	 * 获取保费
	 *
	 * @return premium 保费
	 */
	public double getPremium() {
		return premium;
	}

	/**
	 * 设置保费
	 * 
	 * @param premium 保费
	 */
	public void setPremium(double premium) {
		this.premium = premium;
	}

	/**
	 * 获取保价金额
	 *
	 * @return insureMoney 保价金额
	 */
	public double getInsureMoney() {
		return insureMoney;
	}

	/**
	 * 设置保价金额
	 * 
	 * @param insureMoney 保价金额
	 */
	public void setInsureMoney(double insureMoney) {
		this.insureMoney = insureMoney;
	}

	/**
	 * 获取运单号集合
	 *
	 * @return waybillNos 运单号集合
	 */
	public List<String> getWaybillNos() {
		return waybillNos;
	}

	/**
	 * 设置运单号集合
	 * 
	 * @param waybillNos 运单号集合
	 */
	public void setWaybillNos(List<String> waybillNos) {
		this.waybillNos = waybillNos;
	}

	/**
	 * 获取是否是EBMS的标志
	 *
	 * @return isEBMS 是否是EBMS的标志
	 */
	public boolean isEBMS() {
		return isEBMS;
	}

	/**
	 * 设置是否是EBMS的标志
	 * 
	 * @param isEBMS 是否是EBMS的标志
	 */
	public void setEBMS(boolean isEBMS) {
		this.isEBMS = isEBMS;
	}

	/**
	 * 获取[branchCodes]
	 *
	 * @return branchCodes [branchCodes]
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置[branchCodes]
	 * 
	 * @param branchCodes [branchCodes]
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}

	/**
	 * 获取网点统计还是按时间统计
	 *
	 * @return sheetQueryType 统计类型
	 */
	public String getQueryType() {
		return queryType;
	}

	/**
	 * 设置网点统计还是按时间统计
	 *
	 * @return sheetQueryType 统计类型
	 */
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

	/**
	 * 获取[queryState]
	 *
	 * @return queryState [queryState]
	 */
	public Integer getQueryState() {
		return queryState;
	}

	/**
	 * 设置[queryState]
	 * 
	 * @param queryState [queryState]
	 */
	public void setQueryState(Integer queryState) {
		this.queryState = queryState;
	}
}
