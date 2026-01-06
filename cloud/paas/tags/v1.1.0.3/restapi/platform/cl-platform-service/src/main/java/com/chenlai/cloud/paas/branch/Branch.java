/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.branch;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 网点实体类
 * 
 * @author summer.wu
 */
public class Branch extends AbstractStaticEntity {

	private Integer tenantId;

	private String branchCode;

	private String branchName;

	private Integer branchType;

	private Integer manageMode;

	private Integer isSettlementCenter;

	private String settlementCenter;

	private Integer stowageRights;

	private Integer currencyId;

	private String parentBranch;

	private String areaCode;

	private String address;

	private String innerCode;

	private String chief;

	private String chiefTel;

	private String serviceTel;

	private String transferPwd;

	private Integer isFreightCollect;

	private Integer isPaymentCollect;

	private float paymentCollectLimit;

	private String dispatchRange;

	private String remark;

	private Integer isEnabled;

	private String largeArea;

	private String province;

	private String area;

	private String city;

	private String district;

	/**
	 * 获取大区
	 *
	 * @return largeArea 大区
	 */
	public String getLargeArea() {
		return largeArea;
	}

	/**
	 * 设置大区
	 *
	 * @param largeArea 大区
	 */
	public void setLargeArea(String largeArea) {
		this.largeArea = largeArea;
	}

	/**
	 * 获取省
	 *
	 * @return province 省
	 */
	public String getProvince() {
		return province;
	}

	/**
	 * 设置省
	 *
	 * @param province 省
	 */
	public void setProvince(String province) {
		this.province = province;
	}

	/**
	 * 获取片区
	 *
	 * @return area 片区
	 */
	public String getArea() {
		return area;
	}

	/**
	 * 设置片区
	 *
	 * @param area 片区
	 */
	public void setArea(String area) {
		this.area = area;
	}

	/**
	 * 获取地级市
	 *
	 * @return city 地级市
	 */
	public String getCity() {
		return city;
	}

	/**
	 * 设置地级市
	 *
	 * @param city 地级市
	 */
	public void setCity(String city) {
		this.city = city;
	}

	/**
	 * 获取区县
	 *
	 * @return district 区县
	 */
	public String getDistrict() {
		return district;
	}

	/**
	 * 设置区县
	 *
	 * @param district 区县
	 */
	public void setDistrict(String district) {
		this.district = district;
	}

	public String getInnerCode() {
		return innerCode;
	}

	public void setInnerCode(String innerCode) {
		this.innerCode = innerCode;
	}

	/**
	 * 获取公司ID
	 *
	 * @return tenantId 公司ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置公司ID
	 * 
	 * @param tenantId 公司ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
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
	 * 获取网点名字
	 *
	 * @return branchName 网点名字
	 */
	public String getBranchName() {
		return branchName;
	}

	/**
	 * 设置网点名字
	 * 
	 * @param branchName 网点名字
	 */
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	/**
	 * 获取网点类型
	 *
	 * @return branchType 网点类型
	 */
	public Integer getBranchType() {
		return branchType;
	}

	/**
	 * 设置网点类型
	 * 
	 * @param branchType 网点类型
	 */
	public void setBranchType(Integer branchType) {
		this.branchType = branchType;
	}

	/**
	 * 获取管理方式：1- 直营； 2- 加盟
	 *
	 * @return manageMode 管理方式：1- 直营； 2- 加盟
	 */
	public Integer getManageMode() {
		return manageMode;
	}

	/**
	 * 设置管理方式：1- 直营； 2- 加盟
	 * 
	 * @param manageMode 管理方式：1- 直营； 2- 加盟
	 */
	public void setManageMode(Integer manageMode) {
		this.manageMode = manageMode;
	}

	/**
	 * 获取是否财务中心： 1-是 0-否
	 *
	 * @return isSettlementCenter 是否财务中心： 1-是 0-否
	 */
	public Integer getIsSettlementCenter() {
		return isSettlementCenter;
	}

	/**
	 * 设置是否财务中心： 1-是 0-否
	 * 
	 * @param isSettlementCenter 是否财务中心： 1-是 0-否
	 */
	public void setIsSettlementCenter(Integer isSettlementCenter) {
		this.isSettlementCenter = isSettlementCenter;
	}

	/**
	 * 获取财务中心
	 *
	 * @return settlementCenter 财务中心
	 */
	public String getSettlementCenter() {
		return settlementCenter;
	}

	/**
	 * 设置财务中心
	 * 
	 * @param settlementCenter 财务中心
	 */
	public void setSettlementCenter(String settlementCenter) {
		this.settlementCenter = settlementCenter;
	}

	/**
	 * 获取配载权限： 1- 短驳； 2- 干线
	 *
	 * @return stowageRights 配载权限： 1- 短驳； 2- 干线
	 */
	public Integer getStowageRights() {
		return stowageRights;
	}

	/**
	 * 设置配载权限： 1- 短驳； 2- 干线
	 * 
	 * @param stowageRights 配载权限： 1- 短驳； 2- 干线
	 */
	public void setStowageRights(Integer stowageRights) {
		this.stowageRights = stowageRights;
	}

	/**
	 * 获取币种id
	 *
	 * @return currencyId 币种id
	 */
	public Integer getCurrencyId() {
		return currencyId;
	}

	/**
	 * 设置币种id
	 * 
	 * @param currencyId 币种id
	 */
	public void setCurrencyId(Integer currencyId) {
		this.currencyId = currencyId;
	}

	/**
	 * 获取所属网点
	 *
	 * @return parentBranch 所属网点
	 */
	public String getParentBranch() {
		return parentBranch;
	}

	/**
	 * 设置所属网点
	 * 
	 * @param parentBranch 所属网点
	 */
	public void setParentBranch(String parentBranch) {
		this.parentBranch = parentBranch;
	}

	/**
	 * 获取所属区域
	 *
	 * @return areaCode 所属区域
	 */
	public String getAreaCode() {
		return areaCode;
	}

	/**
	 * 设置所属区域
	 * 
	 * @param areaCode 所属区域
	 */
	public void setAreaCode(String areaCode) {
		this.areaCode = areaCode;
	}

	/**
	 * 获取详细地址
	 *
	 * @return address 详细地址
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * 设置详细地址
	 * 
	 * @param address 详细地址
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * 获取负责人
	 *
	 * @return chief 负责人
	 */
	public String getChief() {
		return chief;
	}

	/**
	 * 设置负责人
	 * 
	 * @param chief 负责人
	 */
	public void setChief(String chief) {
		this.chief = chief;
	}

	/**
	 * 获取负责人电话
	 *
	 * @return chiefTel 负责人电话
	 */
	public String getChiefTel() {
		return chiefTel;
	}

	/**
	 * 设置负责人电话
	 * 
	 * @param chiefTel 负责人电话
	 */
	public void setChiefTel(String chiefTel) {
		this.chiefTel = chiefTel;
	}

	/**
	 * 获取客服电话
	 *
	 * @return serviceTel 客服电话
	 */
	public String getServiceTel() {
		return serviceTel;
	}

	/**
	 * 设置客服电话
	 * 
	 * @param serviceTel 客服电话
	 */
	public void setServiceTel(String serviceTel) {
		this.serviceTel = serviceTel;
	}

	/**
	 * 获取转账密码
	 *
	 * @return transferPwd 转账密码
	 */
	public String getTransferPwd() {
		return transferPwd;
	}

	/**
	 * 设置转账密码
	 * 
	 * @param transferPwd 转账密码
	 */
	public void setTransferPwd(String transferPwd) {
		this.transferPwd = transferPwd;
	}

	/**
	 * 获取是否到付
	 *
	 * @return isFreightCollect 是否到付
	 */
	public Integer getIsFreightCollect() {
		return isFreightCollect;
	}

	/**
	 * 设置是否到付
	 * 
	 * @param isFreightCollect 是否到付
	 */
	public void setIsFreightCollect(Integer isFreightCollect) {
		this.isFreightCollect = isFreightCollect;
	}

	/**
	 * 获取是否代收
	 *
	 * @return isPaymentCollect 是否代收
	 */
	public Integer getIsPaymentCollect() {
		return isPaymentCollect;
	}

	/**
	 * 设置是否代收
	 * 
	 * @param isPaymentCollect 是否代收
	 */
	public void setIsPaymentCollect(Integer isPaymentCollect) {
		this.isPaymentCollect = isPaymentCollect;
	}

	/**
	 * 获取代收金额额度
	 *
	 * @return paymentCollectLimit 代收金额额度
	 */
	public float getPaymentCollectLimit() {
		return paymentCollectLimit;
	}

	/**
	 * 设置代收金额额度
	 * 
	 * @param paymentCollectLimit 代收金额额度
	 */
	public void setPaymentCollectLimit(float paymentCollectLimit) {
		this.paymentCollectLimit = paymentCollectLimit;
	}

	/**
	 * 获取送货范围
	 *
	 * @return dispatchRange 送货范围
	 */
	public String getDispatchRange() {
		return dispatchRange;
	}

	/**
	 * 设置送货范围
	 * 
	 * @param dispatchRange 送货范围
	 */
	public void setDispatchRange(String dispatchRange) {
		this.dispatchRange = dispatchRange;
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
	 * 获取是否启用
	 *
	 * @return isEnabled 是否启用
	 */
	public Integer getIsEnabled() {
		return isEnabled;
	}

	/**
	 * 设置是否启用
	 * 
	 * @param isEnabled 是否启用
	 */
	public void setIsEnabled(Integer isEnabled) {
		this.isEnabled = isEnabled;
	}

}