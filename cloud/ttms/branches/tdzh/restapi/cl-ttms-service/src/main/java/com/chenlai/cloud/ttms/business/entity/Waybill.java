/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.business.entity;

/**
 * 运单实体对象
 * 
 * @author infi.wang
 */
public class Waybill {

	private String billCode;

	private String siteCode;

	private String aimSite;

	private String aimCode;

	private String consignorCode;

	private String consignorPhone;

	private String consignor;

	private String consignorCompany;

	private String consignorAddress;

	private String receiverCode;

	private String receiverPhone;

	private String receiver;

	private String receiverCompany;

	private String receiverAddress;

	private String goodsName;

	private String packageType;

	private String count;

	private String weight;

	private String volume;

	private String supportMoney;

	private String handoverType;

	private String payType;

	private String transportType;

	private String currency;

	private String freight;

	private String deliveryPay;

	private String proxyTeceiveMoney;

	private String receiptCode;

	private String noticeLending;

	private String remarks;

	private String userId;

	private Integer status;

	/**
	 * 获取运单编号
	 *
	 * @return billCode 运单编号
	 */
	public String getBillCode() {
		return billCode;
	}

	/**
	 * 设置运单编号
	 *
	 * @param billCode 运单编号
	 */
	public void setBillCode(String billCode) {
		this.billCode = billCode;
	}

	/**
	 * 获取网点编号
	 *
	 * @return siteCode 网点编号
	 */
	public String getSiteCode() {
		return siteCode;
	}

	/**
	 * 设置网点编号
	 *
	 * @param siteCode 网点编号
	 */
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	/**
	 * 获取目的网点编号
	 *
	 * @return aimSite 目的网点编号
	 */
	public String getAimSite() {
		return aimSite;
	}

	/**
	 * 设置目的网点编号
	 *
	 * @param aimSite 目的网点编号
	 */
	public void setAimSite(String aimSite) {
		this.aimSite = aimSite;
	}

	/**
	 * 获取目的地序号
	 *
	 * @return aimCode 目的地序号
	 */
	public String getAimCode() {
		return aimCode;
	}

	/**
	 * 设置目的地序号
	 *
	 * @param aimCode 目的地序号
	 */
	public void setAimCode(String aimCode) {
		this.aimCode = aimCode;
	}

	/**
	 * 获取发货客户编号
	 *
	 * @return consignorCode 发货客户编号
	 */
	public String getConsignorCode() {
		return consignorCode;
	}

	/**
	 * 设置发货客户编号
	 *
	 * @param consignorCode 发货客户编号
	 */
	public void setConsignorCode(String consignorCode) {
		this.consignorCode = consignorCode;
	}

	/**
	 * 获取发货人手机
	 *
	 * @return consignorPhone 发货人手机
	 */
	public String getConsignorPhone() {
		return consignorPhone;
	}

	/**
	 * 设置发货人手机
	 *
	 * @param consignorPhone 发货人手机
	 */
	public void setConsignorPhone(String consignorPhone) {
		this.consignorPhone = consignorPhone;
	}

	/**
	 * 获取发货人
	 *
	 * @return consignor 发货人
	 */
	public String getConsignor() {
		return consignor;
	}

	/**
	 * 设置发货人
	 *
	 * @param consignor 发货人
	 */
	public void setConsignor(String consignor) {
		this.consignor = consignor;
	}

	/**
	 * 获取发货公司
	 *
	 * @return consignorCompany 发货公司
	 */
	public String getConsignorCompany() {
		return consignorCompany;
	}

	/**
	 * 设置发货公司
	 *
	 * @param consignorCompany 发货公司
	 */
	public void setConsignorCompany(String consignorCompany) {
		this.consignorCompany = consignorCompany;
	}

	/**
	 * 获取发货地址
	 *
	 * @return consignorAddress 发货地址
	 */
	public String getConsignorAddress() {
		return consignorAddress;
	}

	/**
	 * 设置发货地址
	 *
	 * @param consignorAddress 发货地址
	 */
	public void setConsignorAddress(String consignorAddress) {
		this.consignorAddress = consignorAddress;
	}

	/**
	 * 获取收货客户编号
	 *
	 * @return receiverCode 收货客户编号
	 */
	public String getReceiverCode() {
		return receiverCode;
	}

	/**
	 * 设置收货客户编号
	 *
	 * @param receiverCode 收货客户编号
	 */
	public void setReceiverCode(String receiverCode) {
		this.receiverCode = receiverCode;
	}

	/**
	 * 获取收货人手机
	 *
	 * @return receiverPhone 收货人手机
	 */
	public String getReceiverPhone() {
		return receiverPhone;
	}

	/**
	 * 设置收货人手机
	 *
	 * @param receiverPhone 收货人手机
	 */
	public void setReceiverPhone(String receiverPhone) {
		this.receiverPhone = receiverPhone;
	}

	/**
	 * 获取收货人
	 *
	 * @return receiver 收货人
	 */
	public String getReceiver() {
		return receiver;
	}

	/**
	 * 设置收货人
	 *
	 * @param receiver 收货人
	 */
	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	/**
	 * 获取收货公司
	 *
	 * @return receiverCompany 收货公司
	 */
	public String getReceiverCompany() {
		return receiverCompany;
	}

	/**
	 * 设置收货公司
	 *
	 * @param receiverCompany 收货公司
	 */
	public void setReceiverCompany(String receiverCompany) {
		this.receiverCompany = receiverCompany;
	}

	/**
	 * 获取收货地址
	 *
	 * @return receiverAddress 收货地址
	 */
	public String getReceiverAddress() {
		return receiverAddress;
	}

	/**
	 * 设置收货地址
	 *
	 * @param receiverAddress 收货地址
	 */
	public void setReceiverAddress(String receiverAddress) {
		this.receiverAddress = receiverAddress;
	}

	/**
	 * 获取货物名称
	 *
	 * @return goodsName 货物名称
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * 设置货物名称
	 *
	 * @param goodsName 货物名称
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * 获取包装类型
	 *
	 * @return packageType 包装类型
	 */
	public String getPackageType() {
		return packageType;
	}

	/**
	 * 设置包装类型
	 *
	 * @param packageType 包装类型
	 */
	public void setPackageType(String packageType) {
		this.packageType = packageType;
	}

	/**
	 * 获取总数量
	 *
	 * @return count 总数量
	 */
	public String getCount() {
		return count;
	}

	/**
	 * 设置总数量
	 *
	 * @param count 总数量
	 */
	public void setCount(String count) {
		this.count = count;
	}

	/**
	 * 获取总重量
	 *
	 * @return weight 总重量
	 */
	public String getWeight() {
		return weight;
	}

	/**
	 * 设置总重量
	 *
	 * @param weight 总重量
	 */
	public void setWeight(String weight) {
		this.weight = weight;
	}

	/**
	 * 获取总体积
	 *
	 * @return volume 总体积
	 */
	public String getVolume() {
		return volume;
	}

	/**
	 * 设置总体积
	 *
	 * @param volume 总体积
	 */
	public void setVolume(String volume) {
		this.volume = volume;
	}

	/**
	 * 获取保价金额
	 *
	 * @return supportMoney 保价金额
	 */
	public String getSupportMoney() {
		return supportMoney;
	}

	/**
	 * 设置保价金额
	 *
	 * @param supportMoney 保价金额
	 */
	public void setSupportMoney(String supportMoney) {
		this.supportMoney = supportMoney;
	}

	/**
	 * 获取交货类型
	 *
	 * @return handoverType 交货类型
	 */
	public String getHandoverType() {
		return handoverType;
	}

	/**
	 * 设置交货类型
	 *
	 * @param handoverType 交货类型
	 */
	public void setHandoverType(String handoverType) {
		this.handoverType = handoverType;
	}

	/**
	 * 获取付款类型
	 *
	 * @return payType 付款类型
	 */
	public String getPayType() {
		return payType;
	}

	/**
	 * 设置付款类型
	 *
	 * @param payType 付款类型
	 */
	public void setPayType(String payType) {
		this.payType = payType;
	}

	/**
	 * 获取运输类型
	 *
	 * @return transportType 运输类型
	 */
	public String getTransportType() {
		return transportType;
	}

	/**
	 * 设置运输类型
	 *
	 * @param transportType 运输类型
	 */
	public void setTransportType(String transportType) {
		this.transportType = transportType;
	}

	/**
	 * 获取币别(RMB USD)
	 *
	 * @return currency 币别(RMB USD)
	 */
	public String getCurrency() {
		return currency;
	}

	/**
	 * 设置币别(RMB USD)
	 *
	 * @param currency 币别(RMB USD)
	 */
	public void setCurrency(String currency) {
		this.currency = currency;
	}

	/**
	 * 获取总运费
	 *
	 * @return freight 总运费
	 */
	public String getFreight() {
		return freight;
	}

	/**
	 * 设置总运费
	 *
	 * @param freight 总运费
	 */
	public void setFreight(String freight) {
		this.freight = freight;
	}

	/**
	 * 获取派送费
	 *
	 * @return deliveryPay 派送费
	 */
	public String getDeliveryPay() {
		return deliveryPay;
	}

	/**
	 * 设置派送费
	 *
	 * @param deliveryPay 派送费
	 */
	public void setDeliveryPay(String deliveryPay) {
		this.deliveryPay = deliveryPay;
	}

	/**
	 * 获取代收款金额
	 *
	 * @return proxyReceiveMoney 代收款金额
	 */
	public String getProxyTeceiveMoney() {
		return proxyTeceiveMoney;
	}

	/**
	 * 设置代收款金额
	 *
	 * @param proxyReceiveMoney 代收款金额
	 */
	public void setProxyTeceiveMoney(String proxyTeceiveMoney) {
		this.proxyTeceiveMoney = proxyTeceiveMoney;
	}

	/**
	 * 获取回单编号
	 *
	 * @return receiptCode 回单编号
	 */
	public String getReceiptCode() {
		return receiptCode;
	}

	/**
	 * 设置回单编号
	 *
	 * @param receiptCode 回单编号
	 */
	public void setReceiptCode(String receiptCode) {
		this.receiptCode = receiptCode;
	}

	/**
	 * 获取等通知放货(Y/N)
	 *
	 * @return noticeLending 等通知放货(Y/N)
	 */
	public String getNoticeLending() {
		return noticeLending;
	}

	/**
	 * 设置等通知放货(Y/N)
	 *
	 * @param noticeLending 等通知放货(Y/N)
	 */
	public void setNoticeLending(String noticeLending) {
		this.noticeLending = noticeLending;
	}

	/**
	 * 获取备注
	 *
	 * @return remarks 备注
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * 设置备注
	 *
	 * @param remarks 备注
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * 获取用户ID
	 *
	 * @return userId 用户ID
	 */
	public String getUserId() {
		return userId;
	}

	/**
	 * 设置用户ID
	 *
	 * @param userId 用户ID
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	/**
	 * 获取上传状态:0-失败；1-成功
	 *
	 * @return status 上传状态:0-失败；1-成功
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * 设置上传状态:0-失败；1-成功
	 *
	 * @param status 上传状态:0-失败；1-成功
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Waybill [billCode=" + billCode + ", siteCode=" + siteCode + ", aimSite=" + aimSite + ", aimCode=" + aimCode + ", consignorCode="
				+ consignorCode + ", consignorPhone=" + consignorPhone + ", consignor=" + consignor + ", consignorCompany=" + consignorCompany
				+ ", consignorAddress=" + consignorAddress + ", receiverCode=" + receiverCode + ", receiverPhone=" + receiverPhone + ", receiver="
				+ receiver + ", receiverCompany=" + receiverCompany + ", receiverAddress=" + receiverAddress + ", goodsName=" + goodsName
				+ ", packageType=" + packageType + ", count=" + count + ", weight=" + weight + ", volume=" + volume + ", supportMoney="
				+ supportMoney + ", handoverType=" + handoverType + ", payType=" + payType + ", transportType=" + transportType + ", currency="
				+ currency + ", freight=" + freight + ", deliveryPay=" + deliveryPay + ", proxyTeceiveMoney=" + proxyTeceiveMoney + ", receiptCode="
				+ receiptCode + ", noticeLending=" + noticeLending + ", remarks=" + remarks + ", userId=" + userId + ", status=" + status + "]";
	}

}
