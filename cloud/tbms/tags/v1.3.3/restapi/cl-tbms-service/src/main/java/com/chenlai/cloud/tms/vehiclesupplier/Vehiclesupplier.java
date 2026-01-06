/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.vehiclesupplier;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 车辆供应商实体类
 * 
 * @author summer.wu
 */
public class Vehiclesupplier extends AbstractStaticEntity {

	private static final long serialVersionUID = -393327005108700789L;

	/**
	 * 公司ID
	 */
	private Integer tenantId;

	/**
	 * 供应商编号
	 */
	private Integer supplierId;

	/**
	 * 网点编号
	 */
	private String branchCode;

	/**
	 * 供应商名称
	 */
	private String supplierName;

	/**
	 * 联系电话
	 */
	private String tel;

	/**
	 * 负责人
	 */
	private String chief;

	/**
	 * 结算周期
	 */
	private String settlementPeriod;

	/**
	 * 银行帐号
	 */
	private String bankAccount;

	/**
	 * 所属区域: 源自公司区域表，到“区/县”一级
	 */
	private String areaCode;

	/**
	 * 详细地址
	 */
	private String address;

	/**
	 * 备注
	 */
	private String remark;

	public Vehiclesupplier() {
		super();
	}

	public Vehiclesupplier(Integer tenantId, Integer supplierId, String branchCode, String supplierName, String tel, String chief,
			String settlementPeriod, String bankAccount, String areaCode, String address, String remark) {
		super();
		this.tenantId = tenantId;
		this.supplierId = supplierId;
		this.branchCode = branchCode;
		this.supplierName = supplierName;
		this.tel = tel;
		this.chief = chief;
		this.settlementPeriod = settlementPeriod;
		this.bankAccount = bankAccount;
		this.areaCode = areaCode;
		this.address = address;
		this.remark = remark;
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
	 * 获取供应商编号
	 *
	 * @return supplierId 供应商编号
	 */
	public Integer getSupplierId() {
		return supplierId;
	}

	/**
	 * 设置供应商编号
	 * 
	 * @param supplierId 供应商编号
	 */
	public void setSupplierId(Integer supplierId) {
		this.supplierId = supplierId;
	}

	/**
	 * 获取网点编号
	 *
	 * @return branchCode 网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点编号
	 * 
	 * @param branchCode 网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取供应商名称
	 *
	 * @return supplierName 供应商名称
	 */
	public String getSupplierName() {
		return supplierName;
	}

	/**
	 * 设置供应商名称
	 * 
	 * @param supplierName 供应商名称
	 */
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	/**
	 * 获取联系电话
	 *
	 * @return tel 联系电话
	 */
	public String getTel() {
		return tel;
	}

	/**
	 * 设置联系电话
	 * 
	 * @param tel 联系电话
	 */
	public void setTel(String tel) {
		this.tel = tel;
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
	 * 获取结算周期
	 *
	 * @return settlementPeriod 结算周期
	 */
	public String getSettlementPeriod() {
		return settlementPeriod;
	}

	/**
	 * 设置结算周期
	 * 
	 * @param settlementPeriod 结算周期
	 */
	public void setSettlementPeriod(String settlementPeriod) {
		this.settlementPeriod = settlementPeriod;
	}

	/**
	 * 获取银行帐号
	 *
	 * @return bankAccount 银行帐号
	 */
	public String getBankAccount() {
		return bankAccount;
	}

	/**
	 * 设置银行帐号
	 * 
	 * @param bankAccount 银行帐号
	 */
	public void setBankAccount(String bankAccount) {
		this.bankAccount = bankAccount;
	}

	/**
	 * 获取所属区域: 源自公司区域表，到“区/县”一级
	 *
	 * @return areaCode 所属区域: 源自公司区域表，到“区/县”一级
	 */
	public String getAreaCode() {
		return areaCode;
	}

	/**
	 * 设置所属区域: 源自公司区域表，到“区/县”一级
	 * 
	 * @param areaCode 所属区域: 源自公司区域表，到“区/县”一级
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

	@Override
	public String toString() {
		return "Vehiclesupplier [tenantId=" + tenantId + ", supplierId=" + supplierId + ", branchCode=" + branchCode + ", supplierName="
				+ supplierName + ", tel=" + tel + ", chief=" + chief + ", settlementPeriod=" + settlementPeriod + ", bankAccount=" + bankAccount
				+ ", areaCode=" + areaCode + ", address=" + address + ", remark=" + remark + "]";
	}

}
