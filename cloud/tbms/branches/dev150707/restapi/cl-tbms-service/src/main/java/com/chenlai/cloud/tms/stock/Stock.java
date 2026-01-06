/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stock;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 库存实体类
 * 
 * @author jerry.chen
 */
public class Stock extends AbstractStaticEntity implements Serializable {

	private static final long serialVersionUID = -2059689689007750211L;

	private Integer stockId;

	private Integer tenantId;

	private String branchCode;

	private String wayBillNo;

	private Integer billDetailId;

	private Integer preStowageCount;

	private Integer stowageCount;

	private Integer currStock;

	private Integer dispatchedCount;

	private Integer backCount;

	private Integer abnormalCount;

	private String goodsState;

	private String goodsArrivalBranch;

	private String isLike;

	private String timeType;

	private String senderCustomer;

	private String senderTel;

	private String senderProvince;

	private String senderCity;

	private String pickupAddress;

	private String receiverCustomer;

	private String receiverTel;

	private String receiver;

	private String receiverProvince;

	private String receiverCity;

	private String receiverAddress;

	private String senderBranch;

	private String receiverBranch;

	private Integer shippingMethodId;

	private Integer wayBillState;

	private double goodsPayment;

	private double collectAmount;

	private double backpaidAmount;

	private String wayBillAction;

	private Date sendTime;

	private String backBillNo;

	private String backBillRemark;

	private String deliveryPwd;

	private String goodsName;

	private double weight;

	private double length;

	private double width;

	private double height;

	private double volume;

	private String calFeeMode;

	private double goodsValue;

	private double freight;

	private double insurance;

	private double transferFee;

	private double deliveryFee;

	private String packageType;

	private String goodsType;

	private Date etdStart;

	private Date etdEnd;

	private Date goodsArrivalDate;

	private Integer quantity;

	private List<String> wayBillNos;

	private String ignoreCurStock;

	private String receiverDestination;

	private String queryType;

	private Integer version;

	private Integer packageTypeId;

	/**
	 * 获取包装类型
	 *
	 * @return packageTypeId 包装类型
	 */
	public Integer getPackageTypeId() {
		return packageTypeId;
	}

	/**
	 * 设置包装类型
	 *
	 * @param packageTypeId 包装类型
	 */
	public void setPackageTypeId(Integer packageTypeId) {
		this.packageTypeId = packageTypeId;
	}

	/**
	 * 获取[版本]
	 *
	 * @return version [版本]
	 */
	public Integer getVersion() {
		return version;
	}

	/**
	 * 设置[版本]
	 * 
	 * @param version [版本]
	 */
	public void setVersion(Integer version) {
		this.version = version;
	}

	/**
	 * 获取 S:寄件库存 R:到货库存
	 *
	 * @return queryType S:寄件库存 R:到货库存
	 */
	public String getQueryType() {
		return queryType;
	}

	/**
	 * 设置 S:寄件库存 R:到货库存
	 *
	 * @param queryType S:寄件库存 R:到货库存
	 */
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

	/**
	 * 获取收件目的地
	 *
	 * @return receiverDestination 收件目的地
	 */
	public String getReceiverDestination() {
		return receiverDestination;
	}

	/**
	 * 设置收件目的地
	 *
	 * @param receiverDestination 收件目的地
	 */
	public void setReceiverDestination(String receiverDestination) {
		this.receiverDestination = receiverDestination;
	}

	/**
	 * 获取 库存ID：流水号ID 自增长
	 *
	 * @return stockId 库存ID：流水号ID 自增长
	 */
	public Integer getStockId() {
		return stockId;
	}

	/**
	 * 设置 库存ID：流水号ID 自增长
	 *
	 * @param stockId 库存ID：流水号ID 自增长
	 */
	public void setStockId(Integer stockId) {
		this.stockId = stockId;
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
	 * 获取 所在网点编号
	 *
	 * @return branchCode 所在网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 所在网点编号
	 *
	 * @param branchCode 所在网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 运单编号
	 *
	 * @return wayBillNo 运单编号
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置 运单编号
	 *
	 * @param wayBillNo 运单编号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取 运单明细ID
	 *
	 * @return billDetailId 运单明细ID
	 */
	public Integer getBillDetailId() {
		return billDetailId;
	}

	/**
	 * 设置 运单明细ID
	 *
	 * @param billDetailId 运单明细ID
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.billDetailId = billDetailId;
	}

	/**
	 * 获取 预配载数量
	 *
	 * @return preStowageCount 预配载数量
	 */
	public Integer getpreStowageCount() {
		return preStowageCount;
	}

	/**
	 * 设置 预配载数量
	 *
	 * @param preStowageCount 预配载数量
	 */
	public void setpreStowageCount(Integer preStowageCount) {
		this.preStowageCount = preStowageCount;
	}

	/**
	 * 获取 配载数量
	 *
	 * @return stowageCount 配载数量
	 */
	public Integer getStowageCount() {
		return stowageCount;
	}

	/**
	 * 设置 配载数量
	 *
	 * @param stowageCount 配载数量
	 */
	public void setStowageCount(Integer stowageCount) {
		this.stowageCount = stowageCount;
	}

	/**
	 * 获取 当前库存
	 *
	 * @return currStock 当前库存
	 */
	public Integer getCurrStock() {
		return currStock;
	}

	/**
	 * 设置 当前库存
	 *
	 * @param currStock 当前库存
	 */
	public void setCurrStock(Integer currStock) {
		this.currStock = currStock;
	}

	/**
	 * 获取 已派送数量
	 *
	 * @return dispatchedCount 已派送数量
	 */
	public Integer getDispatchedCount() {
		return dispatchedCount;
	}

	/**
	 * 设置 已派送数量
	 *
	 * @param dispatchedCount 已派送数量
	 */
	public void setDispatchedCount(Integer dispatchedCount) {
		this.dispatchedCount = dispatchedCount;
	}

	/**
	 * 获取 退回数量
	 *
	 * @return backCount 退回数量
	 */
	public Integer getBackCount() {
		return backCount;
	}

	/**
	 * 设置 退回数量
	 *
	 * @param backCount 退回数量
	 */
	public void setBackCount(Integer backCount) {
		this.backCount = backCount;
	}

	/**
	 * 获取 异常数量
	 *
	 * @return abnormalCount 异常数量
	 */
	public Integer getAbnormalCount() {
		return abnormalCount;
	}

	/**
	 * 设置 异常数量
	 *
	 * @param abnormalCount 异常数量
	 */
	public void setAbnormalCount(Integer abnormalCount) {
		this.abnormalCount = abnormalCount;
	}

	/**
	 * 获取 货物状态
	 *
	 * @return goodsState 货物状态
	 */
	public String getGoodsState() {
		return goodsState;
	}

	/**
	 * 设置 货物状态
	 *
	 * @param goodsState 货物状态
	 */
	public void setGoodsState(String goodsState) {
		this.goodsState = goodsState;
	}

	/**
	 * 获取 到货确认网点
	 *
	 * @return goodsArrivalBranch 到货确认网点
	 */
	public String getGoodsArrivalBranch() {
		return goodsArrivalBranch;
	}

	/**
	 * 设置 到货确认网点
	 *
	 * @param goodsArrivalBranch 到货确认网点
	 */
	public void setGoodsArrivalBranch(String goodsArrivalBranch) {
		this.goodsArrivalBranch = goodsArrivalBranch;
	}

	/**
	 * 获取 判断是否是模糊查询
	 *
	 * @return isLike 判断是否是模糊查询
	 */
	public String getIsLike() {
		return isLike;
	}

	/**
	 * 设置 判断是否是模糊查询
	 *
	 * @param isLike 判断是否是模糊查询
	 */
	public void setIsLike(String isLike) {
		this.isLike = isLike;
	}

	/**
	 * 获取 查询时间类型
	 *
	 * @return timeType 查询时间类型
	 */
	public String getTimeType() {
		return timeType;
	}

	/**
	 * 设置 查询时间类型
	 *
	 * @param timeType 查询时间类型
	 */
	public void setTimeType(String timeType) {
		this.timeType = timeType;
	}

	/**
	 * 获取 寄件客户
	 *
	 * @return senderCustomer 寄件客户
	 */
	public String getSenderCustomer() {
		return senderCustomer;
	}

	/**
	 * 设置 寄件客户
	 *
	 * @param senderCustomer 寄件客户
	 */
	public void setSenderCustomer(String senderCustomer) {
		this.senderCustomer = senderCustomer;
	}

	/**
	 * 获取 寄件人电话
	 *
	 * @return senderTel 寄件人电话
	 */
	public String getSenderTel() {
		return senderTel;
	}

	/**
	 * 设置 寄件人电话
	 *
	 * @param senderTel 寄件人电话
	 */
	public void setSenderTel(String senderTel) {
		this.senderTel = senderTel;
	}

	/**
	 * 获取 寄件省
	 *
	 * @return senderProvince 寄件省
	 */
	public String getSenderProvince() {
		return senderProvince;
	}

	/**
	 * 设置 寄件省
	 *
	 * @param senderProvince 寄件省
	 */
	public void setSenderProvince(String senderProvince) {
		this.senderProvince = senderProvince;
	}

	/**
	 * 获取 寄件市
	 *
	 * @return senderCity 寄件市
	 */
	public String getSenderCity() {
		return senderCity;
	}

	/**
	 * 设置 寄件市
	 *
	 * @param senderCity 寄件市
	 */
	public void setSenderCity(String senderCity) {
		this.senderCity = senderCity;
	}

	/**
	 * 获取 寄件详细地址
	 *
	 * @return pickupAddress 寄件详细地址
	 */
	public String getPickupAddress() {
		return pickupAddress;
	}

	/**
	 * 设置 寄件详细地址
	 *
	 * @param pickupAddress 寄件详细地址
	 */
	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	/**
	 * 获取 收件客户
	 *
	 * @return receiverCustomer 收件客户
	 */
	public String getReceiverCustomer() {
		return receiverCustomer;
	}

	/**
	 * 设置 收件客户
	 *
	 * @param receiverCustomer 收件客户
	 */
	public void setReceiverCustomer(String receiverCustomer) {
		this.receiverCustomer = receiverCustomer;
	}

	/**
	 * 获取 收件电话
	 *
	 * @return receiverTel 收件电话
	 */
	public String getReceiverTel() {
		return receiverTel;
	}

	/**
	 * 设置 收件电话
	 *
	 * @param receiverTel 收件电话
	 */
	public void setReceiverTel(String receiverTel) {
		this.receiverTel = receiverTel;
	}

	/**
	 * 获取 收件省
	 *
	 * @return receiverProvince 收件省
	 */
	public String getReceiverProvince() {
		return receiverProvince;
	}

	/**
	 * 设置 收件省
	 *
	 * @param receiverProvince 收件省
	 */
	public void setReceiverProvince(String receiverProvince) {
		this.receiverProvince = receiverProvince;
	}

	/**
	 * 获取 收件市
	 *
	 * @return receiverCity 收件市
	 */
	public String getReceiverCity() {
		return receiverCity;
	}

	/**
	 * 设置 收件市
	 *
	 * @param receiverCity 收件市
	 */
	public void setReceiverCity(String receiverCity) {
		this.receiverCity = receiverCity;
	}

	/**
	 * 获取 收件地址
	 *
	 * @return receiverAddress 收件地址
	 */
	public String getReceiverAddress() {
		return receiverAddress;
	}

	/**
	 * 设置 收件地址
	 *
	 * @param receiverAddress 收件地址
	 */
	public void setReceiverAddress(String receiverAddress) {
		this.receiverAddress = receiverAddress;
	}

	/**
	 * 获取 寄件网点
	 *
	 * @return senderBranch 寄件网点
	 */
	public String getSenderBranch() {
		return senderBranch;
	}

	/**
	 * 设置 寄件网点
	 *
	 * @param senderBranch 寄件网点
	 */
	public void setSenderBranch(String senderBranch) {
		this.senderBranch = senderBranch;
	}

	/**
	 * 获取 目的网点
	 *
	 * @return receiverBranch 目的网点
	 */
	public String getReceiverBranch() {
		return receiverBranch;
	}

	/**
	 * 设置 目的网点
	 *
	 * @param receiverBranch 目的网点
	 */
	public void setReceiverBranch(String receiverBranch) {
		this.receiverBranch = receiverBranch;
	}

	/**
	 * 获取 送货方式id
	 *
	 * @return shippingMethodId 送货方式id
	 */
	public Integer getShippingMethodId() {
		return shippingMethodId;
	}

	/**
	 * 设置 送货方式id
	 *
	 * @param shippingMethodId 送货方式id
	 */
	public void setShippingMethodId(Integer shippingMethodId) {
		this.shippingMethodId = shippingMethodId;
	}

	/**
	 * 获取 运单状态
	 *
	 * @return wayBillState 运单状态
	 */
	public Integer getWayBillState() {
		return wayBillState;
	}

	/**
	 * 设置 运单状态
	 *
	 * @param wayBillState 运单状态
	 */
	public void setWayBillState(Integer wayBillState) {
		this.wayBillState = wayBillState;
	}

	/**
	 * 获取 代收金额
	 *
	 * @return goodsPayment 代收金额
	 */
	public double getGoodsPayment() {
		return goodsPayment;
	}

	/**
	 * 设置 代收金额
	 *
	 * @param goodsPayment 代收金额
	 */
	public void setGoodsPayment(double goodsPayment) {
		this.goodsPayment = goodsPayment;
	}

	/**
	 * 获取 到付金额
	 *
	 * @return collectAmount 到付金额
	 */
	public double getCollectAmount() {
		return collectAmount;
	}

	/**
	 * 设置 到付金额
	 *
	 * @param collectAmount 到付金额
	 */
	public void setCollectAmount(double collectAmount) {
		this.collectAmount = collectAmount;
	}

	/**
	 * 获取 回收金额
	 *
	 * @return backpaidAmount 回收金额
	 */
	public double getBackpaidAmount() {
		return backpaidAmount;
	}

	/**
	 * 设置 回收金额
	 *
	 * @param backpaidAmount 回收金额
	 */
	public void setBackpaidAmount(double backpaidAmount) {
		this.backpaidAmount = backpaidAmount;
	}

	/**
	 * 获取 判断操作方式
	 *
	 * @return wayBillAction 判断操作方式
	 */
	public String getWayBillAction() {
		return wayBillAction;
	}

	/**
	 * 设置 判断操作方式
	 *
	 * @param wayBillAction 判断操作方式
	 */
	public void setWayBillAction(String wayBillAction) {
		this.wayBillAction = wayBillAction;
	}

	/**
	 * 获取 寄货日期
	 *
	 * @return sendTime 寄货日期
	 */
	public Date getSendTime() {
		return sendTime;
	}

	/**
	 * 设置 寄货日期
	 *
	 * @param sendTime 寄货日期
	 */
	public void setSendTime(Date sendTime) {
		this.sendTime = sendTime;
	}

	/**
	 * 获取 回单号
	 *
	 * @return backBillNo 回单号
	 */
	public String getBackBillNo() {
		return backBillNo;
	}

	/**
	 * 设置 回单号
	 *
	 * @param backBillNo 回单号
	 */
	public void setBackBillNo(String backBillNo) {
		this.backBillNo = backBillNo;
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
	 * 获取 提货密码
	 *
	 * @return deliveryPwd 提货密码
	 */
	public String getDeliveryPwd() {
		return deliveryPwd;
	}

	/**
	 * 设置 提货密码
	 *
	 * @param deliveryPwd 提货密码
	 */
	public void setDeliveryPwd(String deliveryPwd) {
		this.deliveryPwd = deliveryPwd;
	}

	/**
	 * 获取 货物名称
	 *
	 * @return goodsName 货物名称
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * 设置 货物名称
	 *
	 * @param goodsName 货物名称
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * 获取 手动输入，单位：千克。
	 *
	 * @return weight 手动输入，单位：千克。
	 */
	public double getWeight() {
		return weight;
	}

	/**
	 * 设置 手动输入，单位：千克。
	 *
	 * @param weight 手动输入，单位：千克。
	 */
	public void setWeight(double weight) {
		this.weight = weight;
	}

	/**
	 * 获取 手动输入，单位：米。
	 *
	 * @return length 手动输入，单位：米。
	 */
	public double getLength() {
		return length;
	}

	/**
	 * 设置 手动输入，单位：米。
	 *
	 * @param length 手动输入，单位：米。
	 */
	public void setLength(double length) {
		this.length = length;
	}

	/**
	 * 获取 手动输入，单位：米。
	 *
	 * @return width 手动输入，单位：米。
	 */
	public double getWidth() {
		return width;
	}

	/**
	 * 设置 手动输入，单位：米。
	 *
	 * @param width 手动输入，单位：米。
	 */
	public void setWidth(double width) {
		this.width = width;
	}

	/**
	 * 获取 手动输入，单位：米。
	 *
	 * @return height 手动输入，单位：米。
	 */
	public double getHeight() {
		return height;
	}

	/**
	 * 设置 手动输入，单位：米。
	 *
	 * @param height 手动输入，单位：米。
	 */
	public void setHeight(double height) {
		this.height = height;
	}

	/**
	 * 获取 计算或手工输入，单位：立方米。
	 *
	 * @return volume 计算或手工输入，单位：立方米。
	 */
	public double getVolume() {
		return volume;
	}

	/**
	 * 设置 计算或手工输入，单位：立方米。
	 *
	 * @param volume 计算或手工输入，单位：立方米。
	 */
	public void setVolume(double volume) {
		this.volume = volume;
	}

	/**
	 * 获取 下拉选项有：1：体积，2：重量，3：件数
	 *
	 * @return calFeeMode 下拉选项有：1：体积，2：重量，3：件数
	 */
	public String getCalFeeMode() {
		return calFeeMode;
	}

	/**
	 * 设置 下拉选项有：1：体积，2：重量，3：件数
	 *
	 * @param calFeeMode 下拉选项有：1：体积，2：重量，3：件数
	 */
	public void setCalFeeMode(String calFeeMode) {
		this.calFeeMode = calFeeMode;
	}

	/**
	 * 获取 手动输入
	 *
	 * @return goodsValue 手动输入
	 */
	public double getGoodsValue() {
		return goodsValue;
	}

	/**
	 * 设置 手动输入
	 *
	 * @param goodsValue 手动输入
	 */
	public void setGoodsValue(double goodsValue) {
		this.goodsValue = goodsValue;
	}

	/**
	 * 获取 可函数进行计算，也可以手动输入。
	 *
	 * @return freight 可函数进行计算，也可以手动输入。
	 */
	public double getFreight() {
		return freight;
	}

	/**
	 * 设置 可函数进行计算，也可以手动输入。
	 *
	 * @param freight 可函数进行计算，也可以手动输入。
	 */
	public void setFreight(double freight) {
		this.freight = freight;
	}

	/**
	 * 获取 使用函数计算，不可输入
	 *
	 * @return insurance 使用函数计算，不可输入
	 */
	public double getInsurance() {
		return insurance;
	}

	/**
	 * 设置 使用函数计算，不可输入
	 *
	 * @param insurance 使用函数计算，不可输入
	 */
	public void setInsurance(double insurance) {
		this.insurance = insurance;
	}

	/**
	 * 获取 使用函数计算，不可输入
	 *
	 * @return transferFee 使用函数计算，不可输入
	 */
	public double getTransferFee() {
		return transferFee;
	}

	/**
	 * 设置 使用函数计算，不可输入
	 *
	 * @param transferFee 使用函数计算，不可输入
	 */
	public void setTransferFee(double transferFee) {
		this.transferFee = transferFee;
	}

	/**
	 * 获取 使用函数计算，此字段隐藏
	 *
	 * @return deliveryFee 使用函数计算，此字段隐藏
	 */
	public double getDeliveryFee() {
		return deliveryFee;
	}

	/**
	 * 设置 使用函数计算，此字段隐藏
	 *
	 * @param deliveryFee 使用函数计算，此字段隐藏
	 */
	public void setDeliveryFee(double deliveryFee) {
		this.deliveryFee = deliveryFee;
	}

	/**
	 * 获取 包装类型
	 *
	 * @return packageType 包装类型
	 */
	public String getPackageType() {
		return packageType;
	}

	/**
	 * 设置 包装类型
	 *
	 * @param packageType 包装类型
	 */
	public void setPackageType(String packageType) {
		this.packageType = packageType;
	}

	/**
	 * 获取 货物类型
	 *
	 * @return goodsType 货物类型
	 */
	public String getGoodsType() {
		return goodsType;
	}

	/**
	 * 设置 货物类型
	 *
	 * @param goodsType 货物类型
	 */
	public void setGoodsType(String goodsType) {
		this.goodsType = goodsType;
	}

	/**
	 * 获取 发车开始时间
	 *
	 * @return etdStart 发车开始时间
	 */
	public Date getEtdStart() {
		return etdStart;
	}

	/**
	 * 设置 发车开始时间
	 *
	 * @param etdStart 发车开始时间
	 */
	public void setEtdStart(Date etdStart) {
		this.etdStart = etdStart;
	}

	/**
	 * 获取 发车结束时间
	 *
	 * @return etdEnd 发车结束时间
	 */
	public Date getEtdEnd() {
		return etdEnd;
	}

	/**
	 * 设置 发车结束时间
	 *
	 * @param etdEnd 发车结束时间
	 */
	public void setEtdEnd(Date etdEnd) {
		this.etdEnd = etdEnd;
	}

	/**
	 * 获取 到货时间
	 *
	 * @return goodsArrivalDate 到货时间
	 */
	public Date getGoodsArrivalDate() {
		return goodsArrivalDate;
	}

	/**
	 * 设置 到货时间
	 *
	 * @param goodsArrivalDate 到货时间
	 */
	public void setGoodsArrivalDate(Date goodsArrivalDate) {
		this.goodsArrivalDate = goodsArrivalDate;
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
	 * 获取 单号(多个)
	 *
	 * @return wayBillNos 单号(多个)
	 */
	public List<String> getWayBillNos() {
		return wayBillNos;
	}

	/**
	 * 设置 单号(多个)
	 *
	 * @param wayBillNos 单号(多个)
	 */
	public void setWayBillNos(List<String> wayBillNos) {
		this.wayBillNos = wayBillNos;
	}

	/**
	 * 获取是否需要判断库存为0
	 *
	 * @return ignoreCurStock 是否需要判断库存为0
	 */
	public String getIgnoreCurStock() {
		return ignoreCurStock;
	}

	/**
	 * 设置是否需要判断库存为0
	 *
	 * @param ignoreCurStock 是否需要判断库存为0
	 */
	public void setIgnoreCurStock(String ignoreCurStock) {
		this.ignoreCurStock = ignoreCurStock;
	}

	/**
	 * 获取收件联系人
	 *
	 * @return receiver 收件联系人
	 */
	public String getReceiver() {
		return receiver;
	}

	/**
	 * 设置收件联系人
	 *
	 * @param receiver 收件联系人
	 */
	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}
}
