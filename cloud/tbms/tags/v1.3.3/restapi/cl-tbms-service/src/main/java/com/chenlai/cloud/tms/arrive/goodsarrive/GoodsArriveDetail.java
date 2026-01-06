/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.goodsarrive;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 到货明细实体
 * 
 * @author Henry.liu
 */
public class GoodsArriveDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = -1289216367837906278L;

	private Integer goodsArrivalId;

	private Integer goodsarrivalId;

	private String wayBillNo;

	private String truckNo;

	private String branchCode;

	private Integer tenantId;

	private Integer goodsId;

	private String goodsName;

	private Integer billDetailId;

	private Integer totalQuantity;

	private Integer arrivalCount;

	private double totalWeight;

	private String stowageNo;

	private String vehicleNo;

	private Integer confirmState;

	private String depatureBranch;

	private String viaBranch;

	private String targetBranch;

	private String senderCustomer;

	private String pickupAddress;

	private String receiverCustomer;

	private String receiverAddress;

	private Date etd;

	private Date arrivalTime;

	private Integer isAdditional;

	/*********** 运单详细主表字段 **************/

	private double length;

	private double weight;

	private double height;

	private double volume;

	/*********** 包装类型表字段 **************/

	private String packageTypeName;

	/*********** 货物类型表字段 **************/

	private String goodsTypeName;

	private String operator;

	private Date operateTime;

	private String remark;

	private Integer creator;

	private Date createTime;

	private Date confirmTime;

	private Date etdStart;

	private Date etdEnd;

	private Date arrivalTimeStart;

	private Date arrivalTimeEnd;

	private String timeType;

	private List<String> stowageNos;

	private Integer state;

	private Integer packageTypeId;

	private Integer goodsTypeId;

	private Integer quantity;

	private Integer isVehicleArrivalNeed;

	private String defaultDestBranch;

	/**
	 * 设置[defaultDestBranch]
	 * 
	 * @param defaultDestBranch [defaultDestBranch]
	 */
	public void setDefaultDestBranch(String defaultDestBranch) {
		this.defaultDestBranch = defaultDestBranch;
	}

	/**
	 * 获取[defaultDestBranch]
	 *
	 * @return defaultDestBranch [defaultDestBranch]
	 */
	public String getDefaultDestBranch() {
		return defaultDestBranch;
	}

	/**
	 * 获取[goodsarrivalId]
	 *
	 * @return goodsarrivalId [goodsarrivalId]
	 */
	public Integer getGoodsarrivalId() {
		return goodsarrivalId;
	}

	/**
	 * 设置[goodsarrivalId]
	 * 
	 * @param goodsarrivalId [goodsarrivalId]
	 */
	public void setGoodsarrivalId(Integer goodsarrivalId) {
		this.goodsarrivalId = goodsarrivalId;
	}

	/**
	 * 获取是否需要到车确认才能到货确认
	 *
	 * @return isVehicleArrivalNeed 是否需要到车确认才能到货确认
	 */
	public Integer getIsVehicleArrivalNeed() {
		return isVehicleArrivalNeed;
	}

	/**
	 * 设置是否需要到车确认才能到货确认
	 *
	 * @param isVehicleArrivalNeed 是否需要到车确认才能到货确认
	 */
	public void setIsVehicleArrivalNeed(Integer isVehicleArrivalNeed) {
		this.isVehicleArrivalNeed = isVehicleArrivalNeed;
	}

	/**
	 * 获取运单数量
	 *
	 * @return quantity 运单数量
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置运单数量
	 *
	 * @param quantity 运单数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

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
	 * 获取包装类型
	 *
	 * @return goodsTypeId 包装类型
	 */
	public Integer getGoodsTypeId() {
		return goodsTypeId;
	}

	/**
	 * 设置包装类型
	 *
	 * @param goodsTypeId 包装类型
	 */
	public void setGoodsTypeId(Integer goodsTypeId) {
		this.goodsTypeId = goodsTypeId;
	}

	/**
	 * 运单状态
	 *
	 * @return state 运单状态
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 运单状态
	 *
	 * @param state 运单状态
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取是否追加
	 *
	 * @return isAdditional 是否追加
	 */
	public Integer getIsAdditional() {
		return isAdditional;
	}

	/**
	 * 设置是否追加
	 *
	 * @param isAdditional 是否追加
	 */
	public void setIsAdditional(Integer isAdditional) {
		this.isAdditional = isAdditional;
	}

	/**
	 * 获取 配载单号，多个
	 *
	 * @return stowageNos 配载单号，多个
	 */
	public List<String> getStowageNos() {
		return stowageNos;
	}

	/**
	 * 设置 配载单号，多个
	 *
	 * @param stowageNos 配载单号，多个
	 */
	public void setStowageNos(List<String> stowageNos) {
		this.stowageNos = stowageNos;
	}

	/**
	 * 获取 时间类型
	 *
	 * @return timeType 时间类型
	 */
	public String getTimeType() {
		return timeType;
	}

	/**
	 * 设置 时间类型
	 *
	 * @param timeType 时间类型
	 */
	public void setTimeType(String timeType) {
		this.timeType = timeType;
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取运单号
	 *
	 * @return wayBillNo 运单号
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置车辆编号
	 * 
	 * @param truckNo 车辆编号
	 */
	public void setTruckNo(String truckNo) {
		this.truckNo = truckNo;
	}

	/**
	 * 获取车辆编号
	 *
	 * @return truckNo 车辆编号
	 */
	public String getTruckNo() {
		return truckNo;
	}

	/**
	 * 设置运单号
	 * 
	 * @param wayBillNo 运单号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取货物ID
	 *
	 * @return goodsId 货物ID
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置货物ID
	 * 
	 * @param goodsId 货物ID
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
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
	 * 获取件数
	 *
	 * @return totalQuantity 件数
	 */
	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 设置件数
	 * 
	 * @param totalQuantity 件数
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 获取已到件数
	 *
	 * @return arrivalCount 已到件数
	 */
	public Integer getArrivalCount() {
		return arrivalCount;
	}

	/**
	 * 设置已到件数
	 * 
	 * @param arrivalCount 已到件数
	 */
	public void setArrivalCount(Integer arrivalCount) {
		this.arrivalCount = arrivalCount;
	}

	/**
	 * 获取总重量
	 *
	 * @return totalWeight 总重量
	 */
	public double getTotalWeight() {
		return totalWeight;
	}

	/**
	 * 设置总重量
	 * 
	 * @param totalWeight 总重量
	 */
	public void setTotalWeight(double totalWeight) {
		this.totalWeight = totalWeight;
	}

	/**
	 * 获取寄件客户
	 *
	 * @return senderCustomer 寄件客户
	 */
	public String getSenderCustomer() {
		return senderCustomer;
	}

	/**
	 * 设置寄件客户
	 * 
	 * @param senderCustomer 寄件客户
	 */
	public void setSenderCustomer(String senderCustomer) {
		this.senderCustomer = senderCustomer;
	}

	/**
	 * 获取寄件地址
	 *
	 * @return pickupAddress 寄件地址
	 */
	public String getPickupAddress() {
		return pickupAddress;
	}

	/**
	 * 设置寄件地址
	 * 
	 * @param pickupAddress 寄件地址
	 */
	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	/**
	 * 获取收件客户
	 *
	 * @return receiverCustomer 收件客户
	 */
	public String getReceiverCustomer() {
		return receiverCustomer;
	}

	/**
	 * 设置收件客户
	 * 
	 * @param receiverCustomer 收件客户
	 */
	public void setReceiverCustomer(String receiverCustomer) {
		this.receiverCustomer = receiverCustomer;
	}

	/**
	 * 获取收件地址
	 *
	 * @return receiverAddress 收件地址
	 */
	public String getReceiverAddress() {
		return receiverAddress;
	}

	/**
	 * 设置收件地址
	 * 
	 * @param receiverAddress 收件地址
	 */
	public void setReceiverAddress(String receiverAddress) {
		this.receiverAddress = receiverAddress;
	}

	/**
	 * 获取长
	 *
	 * @return length 长
	 */
	public double getLength() {
		return length;
	}

	/**
	 * 设置长
	 * 
	 * @param length 长
	 */
	public void setLength(double length) {
		this.length = length;
	}

	/**
	 * 获取宽
	 *
	 * @return weight 宽
	 */
	public double getWeight() {
		return weight;
	}

	/**
	 * 设置宽
	 * 
	 * @param width 宽
	 */
	public void setWeight(double weight) {
		this.weight = weight;
	}

	/**
	 * 获取高
	 *
	 * @return height 高
	 */
	public double getHeight() {
		return height;
	}

	/**
	 * 设置高
	 * 
	 * @param height 高
	 */
	public void setHeight(double height) {
		this.height = height;
	}

	/**
	 * 获取体积
	 *
	 * @return volume 体积
	 */
	public double getVolume() {
		return volume;
	}

	/**
	 * 设置体积
	 * 
	 * @param volume 体积
	 */
	public void setVolume(double volume) {
		this.volume = volume;
	}

	/**
	 * 获取包装类型名称
	 *
	 * @return packageTypeName 包装类型名称
	 */
	public String getPackageTypeName() {
		return packageTypeName;
	}

	/**
	 * 设置包装类型名称
	 * 
	 * @param packageTypeName 包装类型名称
	 */
	public void setPackageTypeName(String packageTypeName) {
		this.packageTypeName = packageTypeName;
	}

	/**
	 * 获取货物类型名称
	 *
	 * @return goodsTypeName 货物类型名称
	 */
	public String getGoodsTypeName() {
		return goodsTypeName;
	}

	/**
	 * 设置货物类型名称
	 * 
	 * @param goodsTypeName 货物类型名称
	 */
	public void setGoodsTypeName(String goodsTypeName) {
		this.goodsTypeName = goodsTypeName;
	}

	/**
	 * 获取配载单号
	 *
	 * @return stowageNo 配载单号
	 */
	public String getStowageNo() {
		return stowageNo;
	}

	/**
	 * 设置配载单号
	 * 
	 * @param stowageNo 配载单号
	 */
	public void setStowageNo(String stowageNo) {
		this.stowageNo = stowageNo;
	}

	/**
	 * 获取货物到达ID
	 *
	 * @return goodsArrivalId 货物到达ID
	 */
	public Integer getGoodsArrivalId() {
		return goodsArrivalId;
	}

	/**
	 * 设置货物到达ID
	 * 
	 * @param goodsArrivalId 货物到达ID
	 */
	public void setGoodsArrivalId(Integer goodsArrivalId) {
		this.goodsArrivalId = goodsArrivalId;
	}

	/**
	 * 获取网点编码
	 *
	 * @return branchCode 网点编码
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点编码
	 * 
	 * @param branchCode 网点编码
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取操作人
	 *
	 * @return operator 操作人
	 */
	public String getOperator() {
		return operator;
	}

	/**
	 * 设置操作人
	 * 
	 * @param operator 操作人
	 */
	public void setOperator(String operator) {
		this.operator = operator;
	}

	/**
	 * 获取操作时间
	 *
	 * @return operateTime 操作时间
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置操作时间
	 * 
	 * @param operateTime 操作时间
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注
	 * 
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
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
	 * 获取车牌号码
	 *
	 * @return vehicleNo 车牌号码
	 */
	public String getVehicleNo() {
		return vehicleNo;
	}

	/**
	 * 设置车牌号码
	 * 
	 * @param vehicleNo 车牌号码
	 */
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}

	/**
	 * 获取确认状态
	 *
	 * @return confirmState 确认状态
	 */
	public Integer getConfirmState() {
		return confirmState;
	}

	/**
	 * 设置确认状态
	 * 
	 * @param confirmState 确认状态
	 */
	public void setConfirmState(Integer confirmState) {
		this.confirmState = confirmState;
	}

	/**
	 * 获取发车网点
	 *
	 * @return depatureBranch 发车网点
	 */
	public String getDepatureBranch() {
		return depatureBranch;
	}

	/**
	 * 设置发车网点
	 * 
	 * @param depatureBranch 发车网点
	 */
	public void setDepatureBranch(String depatureBranch) {
		this.depatureBranch = depatureBranch;
	}

	/**
	 * 获取途经网点
	 *
	 * @return viaBranch 途经网点
	 */
	public String getViaBranch() {
		return viaBranch;
	}

	/**
	 * 设置途经网点
	 * 
	 * @param viaBranch 途经网点
	 */
	public void setViaBranch(String viaBranch) {
		this.viaBranch = viaBranch;
	}

	/**
	 * 获取目的网点
	 *
	 * @return targetBranch 目的网点
	 */
	public String getTargetBranch() {
		return targetBranch;
	}

	/**
	 * 设置目的网点
	 * 
	 * @param targetBranch 目的网点
	 */
	public void setTargetBranch(String targetBranch) {
		this.targetBranch = targetBranch;
	}

	/**
	 * 获取发车时间
	 *
	 * @return etd 发车时间
	 */
	public Date getEtd() {
		return etd;
	}

	/**
	 * 设置发车时间
	 * 
	 * @param etd 发车时间
	 */
	public void setEtd(Date etd) {
		this.etd = etd;
	}

	/**
	 * 获取车辆到达时间
	 *
	 * @return arrivalTime 车辆到达时间
	 */
	public Date getArrivalTime() {
		return arrivalTime;
	}

	/**
	 * 设置车辆到达时间
	 * 
	 * @param arrivalTime 车辆到达时间
	 */
	public void setArrivalTime(Date arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	/**
	 * 获取确认时间
	 *
	 * @return confirmTime 确认时间
	 */
	public Date getConfirmTime() {
		return confirmTime;
	}

	/**
	 * 设置确认时间
	 * 
	 * @param confirmTime 确认时间
	 */
	public void setConfirmTime(Date confirmTime) {
		this.confirmTime = confirmTime;
	}

	/**
	 * 获取发车时间起
	 *
	 * @return etdStart 发车时间起
	 */
	public Date getEtdStart() {
		return etdStart;
	}

	/**
	 * 设置发车时间起
	 * 
	 * @param etdStart 发车时间起
	 */
	public void setEtdStart(Date etdStart) {
		this.etdStart = etdStart;
	}

	/**
	 * 获取发车时间止
	 *
	 * @return etdEnd 发车时间止
	 */
	public Date getEtdEnd() {
		return etdEnd;
	}

	/**
	 * 设置发车时间止
	 * 
	 * @param etdEnd 发车时间止
	 */
	public void setEtdEnd(Date etdEnd) {
		this.etdEnd = etdEnd;
	}

	/**
	 * 获取到达时间起
	 *
	 * @return arrivalTimeStart 到达时间起
	 */
	public Date getArrivalTimeStart() {
		return arrivalTimeStart;
	}

	/**
	 * 设置到达时间起
	 * 
	 * @param arrivalTimeStart 到达时间起
	 */
	public void setArrivalTimeStart(Date arrivalTimeStart) {
		this.arrivalTimeStart = arrivalTimeStart;
	}

	/**
	 * 获取到达时间止
	 *
	 * @return arrivalTimeEnd 到达时间止
	 */
	public Date getArrivalTimeEnd() {
		return arrivalTimeEnd;
	}

	/**
	 * 设置到达时间止
	 * 
	 * @param arrivalTimeEnd 到达时间止
	 */
	public void setArrivalTimeEnd(Date arrivalTimeEnd) {
		this.arrivalTimeEnd = arrivalTimeEnd;
	}

	/**
	 * 获取获取运单明细ID
	 *
	 * @return billDetailId 获取运单明细ID
	 */
	public Integer getBillDetailId() {
		return billDetailId;
	}

	/**
	 * 设置获取运单明细ID
	 * 
	 * @param billDetailId 获取运单明细ID
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.billDetailId = billDetailId;
	}

	@Override
	public String toString() {
		return "GoodsArriveDetail [goodsArrivalId=" + goodsArrivalId + ", wayBillNo=" + wayBillNo + ", branchCode=" + branchCode + ", tenantId="
				+ tenantId + ", goodsId=" + goodsId + ", goodsName=" + goodsName + ", billDetailId=" + billDetailId + ", totalQuantity="
				+ totalQuantity + ", arrivalCount=" + arrivalCount + ", totalWeight=" + totalWeight + ", stowageNo=" + stowageNo + ", vehicleNo="
				+ vehicleNo + ", confirmState=" + confirmState + ", depatureBranch=" + depatureBranch + ", viaBranch=" + viaBranch
				+ ", targetBranch=" + targetBranch + ", senderCustomer=" + senderCustomer + ", pickupAddress=" + pickupAddress
				+ ", receiverCustomer=" + receiverCustomer + ", receiverAddress=" + receiverAddress + ", etd=" + etd + ", arrivalTime=" + arrivalTime
				+ ", length=" + length + ", weight=" + weight + ", height=" + height + ", volume=" + volume + ", packageTypeName=" + packageTypeName
				+ ", goodsTypeName=" + goodsTypeName + ", operator=" + operator + ", operateTime=" + operateTime + ", remark=" + remark
				+ ", creator=" + creator + ", createTime=" + createTime + ", confirmTime=" + confirmTime + ", etdStart=" + etdStart + ", etdEnd="
				+ etdEnd + ", arrivalTimeStart=" + arrivalTimeStart + ", arrivalTimeEnd=" + arrivalTimeEnd + "]";
	}

}
