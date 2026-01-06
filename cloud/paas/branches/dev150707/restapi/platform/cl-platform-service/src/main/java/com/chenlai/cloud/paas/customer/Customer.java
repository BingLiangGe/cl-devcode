/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.customer;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 租户的客户信息
 * 
 * @author jerry.chen
 */
public class Customer extends DynamicEntity {
	private static final long serialVersionUID = 6954175252728679608L;

	/**
	 * 获取客户id
	 *
	 * @return customerId 客户id
	 */
	public Integer getCustomerId() {
		return this.getValue("customerId");
	}

	/**
	 * 设置客户id
	 * 
	 * @param customerId 客户id
	 */
	public void setCustomerId(Integer customerId) {
		this.setValue("customerId", customerId);
	}

	/**
	 * 获取公司id
	 *
	 * @return tenantId 公司id
	 */
	public Integer getTenantId() {
		return this.getValue("tenantId");
	}

	/**
	 * 设置公司id
	 * 
	 * @param tenantId 公司id
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取所属网点
	 *
	 * @return branchCode 所属网点
	 */
	public String getBranchCode() {
		return this.getValue("branchCode");
	}

	/**
	 * 设置所属网点
	 * 
	 * @param branchCode 所属网点
	 */
	public void setBranchCode(String branchCode) {
		this.setValue("branchCode", branchCode);
	}

	/**
	 * 获取客户编号
	 *
	 * @return customerCode 客户编号
	 */
	public String getCustomerCode() {
		return this.getValue("customerCode");
	}

	/**
	 * 设置客户编号
	 * 
	 * @param customerCode 客户编号
	 */
	public void setCustomerCode(String customerCode) {
		this.setValue("customerCode", customerCode);
	}

	/**
	 * 获取客户名称
	 *
	 * @return customerName 客户名称
	 */
	public String getCustomerName() {
		return this.getValue("customerName");
	}

	/**
	 * 设置客户名称
	 * 
	 * @param customerName 客户名称
	 */
	public void setCustomerName(String customerName) {
		this.setValue("customerName", customerName);
	}

	/**
	 * 获取客户简称
	 *
	 * @return customerShortName 客户简称
	 */
	public String getCustomerShortName() {
		return this.getValue("customerShortName");
	}

	/**
	 * 设置客户简称
	 * 
	 * @param customerShortName 客户简称
	 */
	public void setCustomerShortName(String customerShortName) {
		this.setValue("customerShortName", customerShortName);
	}

	/**
	 * 获取客户类型
	 *
	 * @return customerTypeId 客户类型
	 */
	public Integer getCustomerTypeId() {
		return this.getValue("customerTypeId");
	}

	/**
	 * 设置客户类型
	 * 
	 * @param customerTypeId 客户类型
	 */
	public void setCustomerTypeId(Integer customerTypeId) {
		this.setValue("customerTypeId", customerTypeId);
	}

	/**
	 * 获取电话。多个号码间用半角逗号隔开
	 *
	 * @return tel 电话。多个号码间用半角逗号隔开
	 */
	public String getTel() {
		return this.getValue("tel");
	}

	/**
	 * 设置电话。多个号码间用半角逗号隔开
	 * 
	 * @param tel 电话。多个号码间用半角逗号隔开
	 */
	public void setTel(String tel) {
		this.setValue("tel", tel);
	}

	/**
	 * 获取负责人
	 *
	 * @return chief 负责人
	 */
	public String getChief() {
		return this.getValue("chief");
	}

	/**
	 * 设置负责人
	 * 
	 * @param chief 负责人
	 */
	public void setChief(String chief) {
		this.setValue("chief", chief);
	}

	/**
	 * 获取联系人
	 *
	 * @return contactor 联系人
	 */
	public String getContactor() {
		return this.getValue("contactor");
	}

	/**
	 * 设置联系人
	 * 
	 * @param contactor 联系人
	 */
	public void setContactor(String contactor) {
		this.setValue("contactor", contactor);
	}

	/**
	 * 获取联系人电话。多个号码间用半角逗号隔开
	 *
	 * @return contactTel 联系人电话。多个号码间用半角逗号隔开
	 */
	public String getContactTel() {
		return this.getValue("contactTel");
	}

	/**
	 * 设置联系人电话。多个号码间用半角逗号隔开
	 * 
	 * @param contactTel 联系人电话。多个号码间用半角逗号隔开
	 */
	public void setContactTel(String contactTel) {
		this.setValue("contactTel", contactTel);
	}

	/**
	 * 获取业务员：员工id
	 *
	 * @return salesman 业务员：员工id
	 */
	public Integer getSalesman() {
		return this.getValue("salesman");
	}

	/**
	 * 设置业务员：员工id
	 * 
	 * @param salesman 业务员：员工id
	 */
	public void setSalesman(Integer salesman) {
		this.setValue("salesman", salesman);
	}

	/**
	 * 获取结算类型
	 *
	 * @return settlementTypeId 结算类型
	 */
	public Integer getSettlementTypeId() {
		return this.getValue("settlementTypeId");
	}

	/**
	 * 设置结算类型
	 * 
	 * @param settlementTypeId 结算类型
	 */
	public void setSettlementTypeId(Integer settlementTypeId) {
		this.setValue("settlementTypeId", settlementTypeId);
	}

	/**
	 * 获取银行帐号
	 *
	 * @return bankAccount 银行帐号
	 */
	public String getBankAccount() {
		return this.getValue("bankAccount");
	}

	/**
	 * 设置银行帐号
	 * 
	 * @param bankAccount 银行帐号
	 */
	public void setBankAccount(String bankAccount) {
		this.setValue("bankAccount", bankAccount);
	}

	/**
	 * 获取结算周期：5（7）、10、15、30
	 *
	 * @return settlementPeriod 结算周期：5（7）、10、15、30
	 */
	public String getSettlementPeriod() {
		return this.getValue("settlementPeriod");
	}

	/**
	 * 设置结算周期：5（7）、10、15、30
	 * 
	 * @param settlementPeriod 结算周期：5（7）、10、15、30
	 */
	public void setSettlementPeriod(String settlementPeriod) {
		this.setValue("settlementPeriod", settlementPeriod);
	}

	/**
	 * 获取[settlementFrom]
	 *
	 * @return settlementFrom [settlementFrom]
	 */
	public String getSettlementFrom() {
		return this.getValue("settlementFrom");
	}

	/**
	 * 设置[settlementFrom]
	 * 
	 * @param settlementFrom [settlementFrom]
	 */
	public void setSettlementFrom(String settlementFrom) {
		this.setValue("settlementFrom", settlementFrom);
	}

	/**
	 * 获取所属区域: 源自公司区域表，到“区/县”一级
	 *
	 * @return receiptAreaCode 所属区域: 源自公司区域表，到“区/县”一级
	 */
	public String getReceiptAreaCode() {
		return this.getValue("receiptAreaCode");
	}

	/**
	 * 设置所属区域: 源自公司区域表，到“区/县”一级
	 * 
	 * @param receiptAreaCode 所属区域: 源自公司区域表，到“区/县”一级
	 */
	public void setReceiptAreaCode(String receiptAreaCode) {
		this.setValue("receiptAreaCode", receiptAreaCode);
	}

	/**
	 * 获取取货地址
	 *
	 * @return receiptPlace 取货地址
	 */
	public String getReceiptPlace() {
		return this.getValue("receiptPlace");
	}

	/**
	 * 设置取货地址
	 * 
	 * @param receiptPlace 取货地址
	 */
	public void setReceiptPlace(String receiptPlace) {
		this.setValue("receiptPlace", receiptPlace);
	}

	/**
	 * 获取区域编码
	 *
	 * @return areaCode 区域编码
	 */
	public String getAreaCode() {
		return this.getValue("areaCode");
	}

	/**
	 * 设置区域编码
	 * 
	 * @param areaCode 区域编码
	 */
	public void setAreaCode(String areaCode) {
		this.setValue("areaCode", areaCode);
	}

	/**
	 * 获取详细地址
	 *
	 * @return address 详细地址
	 */
	public String getAddress() {
		return this.getValue("address");
	}

	/**
	 * 设置详细地址
	 * 
	 * @param address 详细地址
	 */
	public void setAddress(String address) {
		this.setValue("address", address);
	}

	/**
	 * 获取最大欠款额度
	 *
	 * @return maxArreasAmount 最大欠款额度
	 */
	public Float getMaxArreasAmount() {
		return this.getValue("maxArreasAmount");
	}

	/**
	 * 设置最大欠款额度
	 * 
	 * @param maxArreasAmount 最大欠款额度
	 */
	public void setMaxArreasAmount(Float maxArreasAmount) {
		this.setValue("maxArreasAmount", maxArreasAmount);
	}

	/**
	 * 获取已欠款
	 *
	 * @return arreasAmount 已欠款
	 */
	public Float getArreasAmount() {
		return this.getValue("arreasAmount");
	}

	/**
	 * 设置已欠款
	 * 
	 * @param arreasAmount 已欠款
	 */
	public void setArreasAmount(Float arreasAmount) {
		this.setValue("arreasAmount", arreasAmount);
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return this.getValue("remark");
	}

	/**
	 * 设置备注
	 * 
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.setValue("remark", remark);
	}

	/**
	 * 获取省份编码
	 *
	 * @return receiptProvince 省份编码
	 */
	public String getReceiptProvince() {
		return this.getValue("receiptProvince");
	}

	/**
	 * 设置省份编码
	 * 
	 * @param receiptProvince 省份编码
	 */
	public void setReceiptProvince(String receiptProvince) {
		this.setValue("receiptProvince", receiptProvince);
	}

	/**
	 * 获取城市编码
	 *
	 * @return receiptCity 城市编码
	 */
	public String getReceiptCity() {
		return this.getValue("receiptCity");
	}

	/**
	 * 设置城市编码
	 * 
	 * @param receiptCity 城市编码
	 */
	public void setReceiptCity(String receiptCity) {
		this.setValue("receiptCity", receiptCity);
	}
}
