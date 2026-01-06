/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.business.entity;

/**
 * 操作记录登记实体类
 * 
 * @author lance.lin
 */
public class OperationRecords {

	private Integer operationId;

	private String billCode;

	private String operation;

	private String signSite;

	private String lnSite;

	private String stakeholderId;

	private String signerId;

	private String signTime;

	private String remarks;

	private String vehiclelogo;

	/**
	 * 获取操作单主键
	 *
	 * @return operationId 操作单主键
	 */
	public Integer getOperationId() {
		return operationId;
	}

	/**
	 * 设置操作单主键
	 * 
	 * @param operationId 操作单主键
	 */
	public void setOperationId(Integer operationId) {
		this.operationId = operationId;
	}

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
	 * 获取操作编号(119)
	 *
	 * @return operation 操作编号(119)
	 */
	public String getOperation() {
		return operation;
	}

	/**
	 * 设置操作编号(119)
	 * 
	 * @param operation 操作编号(119)
	 */
	public void setOperation(String operation) {
		this.operation = operation;
	}

	/**
	 * 获取登记网点编号
	 *
	 * @return signSite 登记网点编号
	 */
	public String getSignSite() {
		return signSite;
	}

	/**
	 * 设置登记网点编号
	 * 
	 * @param signSite 登记网点编号
	 */
	public void setSignSite(String signSite) {
		this.signSite = signSite;
	}

	/**
	 * 获取上/下一网点编号
	 *
	 * @return lnSite 上/下一网点编号
	 */
	public String getLnSite() {
		return lnSite;
	}

	/**
	 * 设置上/下一网点编号
	 * 
	 * @param lnSite 上/下一网点编号
	 */
	public void setLnSite(String lnSite) {
		this.lnSite = lnSite;
	}

	/**
	 * 获取相关人员ID(派送登记记录派送员,其他为空值或当前用户)
	 *
	 * @return stakeholderId 相关人员ID(派送登记记录派送员,其他为空值或当前用户)
	 */
	public String getStakeholderId() {
		return stakeholderId;
	}

	/**
	 * 设置相关人员ID(派送登记记录派送员,其他为空值或当前用户)
	 * 
	 * @param stakeholderId 相关人员ID(派送登记记录派送员,其他为空值或当前用户)
	 */
	public void setStakeholderId(String stakeholderId) {
		this.stakeholderId = stakeholderId;
	}

	/**
	 * 获取登记员ID
	 *
	 * @return signerId 登记员ID
	 */
	public String getSignerId() {
		return signerId;
	}

	/**
	 * 设置登记员ID
	 * 
	 * @param signerId 登记员ID
	 */
	public void setSignerId(String signerId) {
		this.signerId = signerId;
	}

	/**
	 * 获取登记时间
	 *
	 * @return signTime 登记时间
	 */
	public String getSignTime() {
		return signTime;
	}

	/**
	 * 设置登记时间
	 * 
	 * @param signTime 登记时间
	 */
	public void setSignTime(String signTime) {
		this.signTime = signTime;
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
	 * 获取车标号(02 07 时传入车标号,其他情况传空值)
	 *
	 * @return vehiclelogo 车标号(02 07 时传入车标号,其他情况传空值)
	 */
	public String getVehiclelogo() {
		return vehiclelogo;
	}

	/**
	 * 设置车标号(02 07 时传入车标号,其他情况传空值)
	 * 
	 * @param vehiclelogo 车标号(02 07 时传入车标号,其他情况传空值)
	 */
	public void setVehiclelogo(String vehiclelogo) {
		this.vehiclelogo = vehiclelogo;
	}

	@Override
	public String toString() {
		return "OperationRecords [operationId=" + operationId + ", billCode=" + billCode + ", operation=" + operation + ", signSite=" + signSite
				+ ", lnSite=" + lnSite + ", stakeholderId=" + stakeholderId + ", signerId=" + signerId + ", signTime=" + signTime + ", remarks="
				+ remarks + ", vehiclelogo=" + vehiclelogo + "]";
	}
}
