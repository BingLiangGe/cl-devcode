/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 配载单明细查询实体(也包括预配载确认实体)
 * 
 * @author infi.wang
 */
public class StowageDetail extends AbstractStaticEntity {
	private static final long serialVersionUID = 4350866781571183825L;

	private Integer tenantId;

	private Integer receiveRcustomerId;

	private String receiveRcustomer;

	private String senderBranch;

	private String senderBranchName;

	private String receiverBranch;

	private String receiverBranchName;

	private String createTime;

	private String waybillNo;

	private String goodsId;

	private String goodsName;

	private Integer totalQuantity;

	private double totalVolume;

	private double totalWeight;

	private Integer currStock;

	private Integer quantity;

	private double volume;

	private double weight;

	private Integer transPortTypeId;

	private String transPortTypeName;

	private String shippingMethodId;

	private String shippingMethodName;

	private String pickupMethodId;

	private String pickupMethodName;

	private String remark;

	private Integer billDetailId;

	private String receiver;

	private String receiverDestination;

	private String destinationName;

	private Integer stockQuantity;

	private Integer stockVolume;

	private Integer stockWeight;

	private String stockBranchCode;

	private String stockBranchName;

	private String preStowageNo;// 预配载编号

	private String keyStr;

	private Integer arrivalCount;

	private Integer arrivalVolume;

	private Integer arrivalWeight;

	private double unitOfVolume;

	private double unitOfWeight;

	private Integer permissionQuantity;

	private double permissionVolume;

	private double permissionWeight;

	private Integer subsidiaryQuantity;

	private String stowageNo;

	private Integer isStowed;

	/**
	 * 获取这件货物在本配载单号中是否已经配载过
	 *
	 * @return isStowed 这件货物在本配载单号中是否已经配载过
	 */
	public Integer getIsStowed() {
		return isStowed;
	}

	/**
	 * 设置这件货物在本配载单号中是否已经配载过
	 *
	 * @param isStowed 这件货物在本配载单号中是否已经配载过
	 */
	public void setIsStowed(Integer isStowed) {
		this.isStowed = isStowed;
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
	 * 原来的配载数，用于辅助计算
	 *
	 * @return subsidiaryQuantity 原来的配载数，用于辅助计算
	 */
	public Integer getSubsidiaryQuantity() {
		return subsidiaryQuantity;
	}

	/**
	 * 设置原来的配载数，用于辅助计算
	 *
	 * @param subsidiaryQuantity 原来的配载数，用于辅助计算
	 */
	public void setSubsidiaryQuantity(Integer subsidiaryQuantity) {
		this.subsidiaryQuantity = subsidiaryQuantity;
	}

	/**
	 * 获取可用数量
	 *
	 * @return permissionQuantity 可用数量
	 */
	public Integer getPermissionQuantity() {
		return permissionQuantity;
	}

	/**
	 * 设置可用数量
	 *
	 * @param permissionQuantity 可用数量
	 */
	public void setPermissionQuantity(Integer permissionQuantity) {
		this.permissionQuantity = permissionQuantity;
	}

	/**
	 * 获取可用体积
	 *
	 * @return permissionVolume 可用体积
	 */
	public double getPermissionVolume() {
		return permissionVolume;
	}

	/**
	 * 设置可用体积
	 *
	 * @param permissionVolume 可用体积
	 */
	public void setPermissionVolume(double permissionVolume) {
		this.permissionVolume = permissionVolume;
	}

	/**
	 * 获取可用重量
	 *
	 * @return permissionWeight 可用重量
	 */
	public double getPermissionWeight() {
		return permissionWeight;
	}

	/**
	 * 设置可用重量
	 *
	 * @param permissionWeight 可用重量
	 */
	public void setPermissionWeight(double permissionWeight) {
		this.permissionWeight = permissionWeight;
	}

	/**
	 * 获取单位体积
	 *
	 * @return unitOfVolume 单位体积
	 */
	public double getUnitOfVolume() {
		return unitOfVolume;
	}

	/**
	 * 设置单位体积
	 *
	 * @param unitOfVolume 单位体积
	 */
	public void setUnitOfVolume(double unitOfVolume) {
		this.unitOfVolume = unitOfVolume;
	}

	/**
	 * 获取单位重量
	 *
	 * @return unitOfWeight 单位重量
	 */
	public double getUnitOfWeight() {
		return unitOfWeight;
	}

	/**
	 * 设置单位重量
	 *
	 * @param unitOfWeight 单位重量
	 */
	public void setUnitOfWeight(double unitOfWeight) {
		this.unitOfWeight = unitOfWeight;
	}

	/**
	 * 获取到货数量
	 *
	 * @return arrivalCount 到货数量
	 */
	public Integer getArrivalCount() {
		return arrivalCount;
	}

	/**
	 * 设置到货数量
	 *
	 * @param arrivalCount 到货数量
	 */
	public void setArrivalCount(Integer arrivalCount) {
		this.arrivalCount = arrivalCount;
	}

	/**
	 * 获取到货体积
	 *
	 * @return arrivalVolume 到货体积
	 */
	public Integer getArrivalVolume() {
		return arrivalVolume;
	}

	/**
	 * 设置到货体积
	 *
	 * @param arrivalVolume 到货体积
	 */
	public void setArrivalVolume(Integer arrivalVolume) {
		this.arrivalVolume = arrivalVolume;
	}

	/**
	 * 获取到货重量
	 *
	 * @return arrivalWeight 到货重量
	 */
	public Integer getArrivalWeight() {
		return arrivalWeight;
	}

	/**
	 * 设置到货重量
	 *
	 * @param arrivalWeight 到货重量
	 */
	public void setArrivalWeight(Integer arrivalWeight) {
		this.arrivalWeight = arrivalWeight;
	}

	/**
	 * 获取预配载数据联合主键：预配载编号-运单明细编号-货物编号
	 *
	 * @return keyStr 预配载数据联合主键：预配载编号-运单明细编号-货物编号
	 */
	public String getKeyStr() {
		return keyStr;
	}

	/**
	 * 设置预配载数据联合主键：预配载编号-运单明细编号-货物编号
	 *
	 * @param keyStr 预配载数据联合主键：预配载编号-运单明细编号-货物编号
	 */
	public void setKeyStr(String keyStr) {
		this.keyStr = keyStr;
	}

	/**
	 * 获取 预配载编号
	 *
	 * @return preStowageNo 预配载编号
	 */
	public String getPreStowageNo() {
		return preStowageNo;
	}

	/**
	 * 设置 预配载编号
	 *
	 * @param preStowageNo 预配载编号
	 */
	public void setPreStowageNo(String preStowageNo) {
		this.preStowageNo = preStowageNo;
	}

	/**
	 * 获取库存中货物所在网点编号
	 *
	 * @return stockBranchCode 库存中货物所在网点编号
	 */
	public String getStockBranchCode() {
		return stockBranchCode;
	}

	/**
	 * 设置库存中货物所在网点编号
	 *
	 * @param stockBranchCode 库存中货物所在网点编号
	 */
	public void setStockBranchCode(String stockBranchCode) {
		this.stockBranchCode = stockBranchCode;
	}

	/**
	 * 获取库存中货物所在网点名称
	 *
	 * @return stockBranchName 库存中货物所在网点名称
	 */
	public String getStockBranchName() {
		return stockBranchName;
	}

	/**
	 * 设置库存中货物所在网点名称
	 *
	 * @param stockBranchName 库存中货物所在网点名称
	 */
	public void setStockBranchName(String stockBranchName) {
		this.stockBranchName = stockBranchName;
	}

	/**
	 * 获取客户联系人
	 *
	 * @return receiver 客户联系人
	 */
	public String getReceiver() {
		return receiver;
	}

	/**
	 * 设置客户联系人
	 *
	 * @param receiver 客户联系人
	 */
	public void setReceiver(String receiver) {
		this.receiver = receiver;
	}

	/**
	 * 获取目的地
	 *
	 * @return receiverDestination 目的地
	 */
	public String getReceiverDestination() {
		return receiverDestination;
	}

	/**
	 * 设置目的地
	 *
	 * @param receiverDestination 目的地
	 */
	public void setReceiverDestination(String receiverDestination) {
		this.receiverDestination = receiverDestination;
	}

	/**
	 * 获取目的地名称
	 *
	 * @return destinationName 目的地名称
	 */
	public String getDestinationName() {
		return destinationName;
	}

	/**
	 * 设置目的地名称
	 *
	 * @param destinationName 目的地名称
	 */
	public void setDestinationName(String destinationName) {
		this.destinationName = destinationName;
	}

	/**
	 * 获取仓库货物数量
	 *
	 * @return stockQuantity 仓库货物数量
	 */
	public Integer getStockQuantity() {
		return stockQuantity;
	}

	/**
	 * 设置仓库货物数量
	 *
	 * @param stockQuantity 仓库货物数量
	 */
	public void setStockQuantity(Integer stockQuantity) {
		this.stockQuantity = stockQuantity;
	}

	/**
	 * 获取仓库货物体积
	 *
	 * @return stockVolume 仓库货物体积
	 */
	public Integer getStockVolume() {
		return stockVolume;
	}

	/**
	 * 设置仓库货物体积
	 *
	 * @param stockVolume 仓库货物体积
	 */
	public void setStockVolume(Integer stockVolume) {
		this.stockVolume = stockVolume;
	}

	/**
	 * 获取仓库货物重量
	 *
	 * @return stockWeight 仓库货物重量
	 */
	public Integer getStockWeight() {
		return stockWeight;
	}

	/**
	 * 设置仓库货物重量
	 *
	 * @param stockWeight 仓库货物重量
	 */
	public void setStockWeight(Integer stockWeight) {
		this.stockWeight = stockWeight;
	}

	/**
	 * 获取租户编号
	 *
	 * @return tenantId 租户编号
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户编号
	 * 
	 * @param tenantId 租户编号
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取[获取运单明细ID]
	 *
	 * @return billDetailId [获取运单明细ID]
	 */
	public Integer getBillDetailId() {
		return billDetailId;
	}

	/**
	 * 设置[获取运单明细ID]
	 * 
	 * @param billDetailId [获取运单明细ID]
	 */
	public void setBillDetailId(Integer billDetailId) {
		this.billDetailId = billDetailId;
	}

	/**
	 * 获取收件客户id
	 *
	 * @return receiveRcustomerId 收件客户id
	 */
	public Integer getReceiveRcustomerId() {
		return receiveRcustomerId;
	}

	/**
	 * 设置收件客户id
	 * 
	 * @param receiveRcustomerId 收件客户id
	 */
	public void setReceiveRcustomerId(Integer receiveRcustomerId) {
		this.receiveRcustomerId = receiveRcustomerId;
	}

	/**
	 * 获取收件客户名称
	 *
	 * @return receiveRcustomer 收件客户名称
	 */
	public String getReceiveRcustomer() {
		return receiveRcustomer;
	}

	/**
	 * 设置收件客户名称
	 * 
	 * @param receiveRcustomer 收件客户名称
	 */
	public void setReceiveRcustomer(String receiveRcustomer) {
		this.receiveRcustomer = receiveRcustomer;
	}

	/**
	 * 获取寄件网点编号
	 *
	 * @return senderBranch 寄件网点编号
	 */
	public String getSenderBranch() {
		return senderBranch;
	}

	/**
	 * 设置寄件网点编号
	 * 
	 * @param senderBranch 寄件网点编号
	 */
	public void setSenderBranch(String senderBranch) {
		this.senderBranch = senderBranch;
	}

	/**
	 * 获取寄件网点名称
	 *
	 * @return senderBranchName 寄件网点名称
	 */
	public String getSenderBranchName() {
		return senderBranchName;
	}

	/**
	 * 设置寄件网点名称
	 * 
	 * @param senderBranchName 寄件网点名称
	 */
	public void setSenderBranchName(String senderBranchName) {
		this.senderBranchName = senderBranchName;
	}

	/**
	 * 获取目的网点编号
	 *
	 * @return receiverBranch 目的网点编号
	 */
	public String getReceiverBranch() {
		return receiverBranch;
	}

	/**
	 * 设置目的网点编号
	 * 
	 * @param receiverBranch 目的网点编号
	 */
	public void setReceiverBranch(String receiverBranch) {
		this.receiverBranch = receiverBranch;
	}

	/**
	 * 获取目的网点名称
	 *
	 * @return receiverBranchName 目的网点名称
	 */
	public String getReceiverBranchName() {
		return receiverBranchName;
	}

	/**
	 * 设置目的网点名称
	 * 
	 * @param receiverBranchName 目的网点名称
	 */
	public void setReceiverBranchName(String receiverBranchName) {
		this.receiverBranchName = receiverBranchName;
	}

	/**
	 * 获取运单日期
	 *
	 * @return createTime 运单日期
	 */
	public String getCreateTime() {
		return createTime;
	}

	/**
	 * 设置运单日期
	 * 
	 * @param createTime 运单日期
	 */
	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取运单号
	 *
	 * @return waybillNo 运单号
	 */
	public String getWaybillNo() {
		return waybillNo;
	}

	/**
	 * 设置运单号
	 * 
	 * @param waybillNo 运单号
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
	}

	/**
	 * 获取货物ID
	 *
	 * @return goodsId 货物ID
	 */
	public String getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置货物ID
	 * 
	 * @param goodsId 货物ID
	 */
	public void setGoodsId(String goodsId) {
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
	 * 获取体积
	 *
	 * @return totalVolume 体积
	 */
	public double getTotalVolume() {
		return totalVolume;
	}

	/**
	 * 设置体积
	 * 
	 * @param totalVolume 体积
	 */
	public void setTotalVolume(double totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 获取重量
	 *
	 * @return totalWeight 重量
	 */
	public double getTotalWeight() {
		return totalWeight;
	}

	/**
	 * 设置重量
	 * 
	 * @param totalWeight 重量
	 */
	public void setTotalWeight(double totalWeight) {
		this.totalWeight = totalWeight;
	}

	/**
	 * 获取库存件数
	 *
	 * @return currStock 库存件数
	 */
	public Integer getCurrStock() {
		return currStock;
	}

	/**
	 * 设置库存件数
	 * 
	 * @param currStock 库存件数
	 */
	public void setCurrStock(Integer currStock) {
		this.currStock = currStock;
	}

	/**
	 * 获取拆分件数
	 *
	 * @return quantity 拆分件数
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置拆分件数
	 * 
	 * @param quantity 拆分件数
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取拆分体积
	 *
	 * @return volume 拆分体积
	 */
	public double getVolume() {
		return volume;
	}

	/**
	 * 设置拆分体积
	 * 
	 * @param volume 拆分体积
	 */
	public void setVolume(double volume) {
		this.volume = volume;
	}

	/**
	 * 获取拆分重量
	 *
	 * @return weight 拆分重量
	 */
	public double getWeight() {
		return weight;
	}

	/**
	 * 设置拆分重量
	 * 
	 * @param weight 拆分重量
	 */
	public void setWeight(double weight) {
		this.weight = weight;
	}

	/**
	 * 获取运输类型ID
	 *
	 * @return transPortTypeId 运输类型ID
	 */
	public Integer getTransPortTypeId() {
		return transPortTypeId;
	}

	/**
	 * 设置运输类型ID
	 * 
	 * @param transPortTypeId 运输类型ID
	 */
	public void setTransPortTypeId(Integer transPortTypeId) {
		this.transPortTypeId = transPortTypeId;
	}

	/**
	 * 获取运输类型名称
	 *
	 * @return transPorttypeName 运输类型名称
	 */
	public String getTransPortTypeName() {
		return transPortTypeName;
	}

	/**
	 * 设置运输类型名称
	 * 
	 * @param transPortTypeName 运输类型名称
	 */
	public void setTransPortTypeName(String transPortTypeName) {
		this.transPortTypeName = transPortTypeName;
	}

	/**
	 * 获取送货方式ID
	 *
	 * @return shippingMethodId 送货方式ID
	 */
	public String getShippingMethodId() {
		return shippingMethodId;
	}

	/**
	 * 设置送货方式ID
	 * 
	 * @param shippingMethodId 送货方式ID
	 */
	public void setShippingMethodId(String shippingMethodId) {
		this.shippingMethodId = shippingMethodId;
	}

	/**
	 * 获取送货方式名称
	 *
	 * @return shippingMethodName 送货方式名称
	 */
	public String getShippingMethodName() {
		return shippingMethodName;
	}

	/**
	 * 设置送货方式名称
	 * 
	 * @param shippingMethodName 送货方式名称
	 */
	public void setShippingMethodName(String shippingMethodName) {
		this.shippingMethodName = shippingMethodName;
	}

	/**
	 * 获取收货方式ID
	 *
	 * @return pickupMethodId 收货方式ID
	 */
	public String getPickupMethodId() {
		return pickupMethodId;
	}

	/**
	 * 设置收货方式ID
	 * 
	 * @param pickupMethodId 收货方式ID
	 */
	public void setPickupMethodId(String pickupMethodId) {
		this.pickupMethodId = pickupMethodId;
	}

	/**
	 * 获取收货方式名称
	 *
	 * @return pickupMethodName 收货方式名称
	 */
	public String getPickupMethodName() {
		return pickupMethodName;
	}

	/**
	 * 设置收货方式名称
	 * 
	 * @param pickupMethodName 收货方式名称
	 */
	public void setPickupMethodName(String pickupMethodName) {
		this.pickupMethodName = pickupMethodName;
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
}
