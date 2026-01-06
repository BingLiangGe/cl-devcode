/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 物料申购实体
 * 
 * @author hardy.cui
 */
public class MaterialApplication extends AbstractStaticEntity implements Serializable {

	private static final long serialVersionUID = 6206499927750272568L;

	private Integer applicationId;

	private Integer tenantId;

	private String applicationNo;

	private Integer materialId;

	private Integer applyPacks;

	private Integer applyQuantity;

	private Double shouldPay;

	private Integer payMethod;

	private String remark;

	private String applyBranch;

	private Integer applicant;

	private Date applyTime;

	private Integer auditState;

	private Integer auditor;

	private String auditBranch;

	private Date auditTime;

	private String auditRemark;

	private Integer releaseState;

	private Date startTime;

	private Date endTime;

	private List<String> applyNos;

	private List<String> applyBranchs;

	/**
	 * 获取申购单号
	 *
	 * @return applicationId 申购单号
	 */
	public Integer getApplicationId() {
		return applicationId;
	}

	/**
	 * 设置申购单号
	 *
	 * @param applicationId 申购单号
	 */
	public void setApplicationId(Integer applicationId) {
		this.applicationId = applicationId;
	}

	/**
	 * 获取租户Id
	 *
	 * @return tenantId 租户Id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户Id
	 *
	 * @param tenantId 租户Id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 申购单号
	 *
	 * @param applicationNo 发放单号
	 */
	public String getApplicationNo() {
		return applicationNo;
	}

	/**
	 * 申购单号
	 *
	 * @param applicationNo 发放单号
	 */
	public void setApplicationNo(String applicationNo) {
		this.applicationNo = applicationNo;
	}

	/**
	 * 获取物料ID
	 *
	 * @return materialId 物料ID
	 */
	public Integer getMaterialId() {
		return materialId;
	}

	/**
	 * 设置物料ID
	 *
	 * @param materialId 物料ID
	 */
	public void setMaterialId(Integer materialId) {
		this.materialId = materialId;
	}

	/**
	 * 获取申购包数
	 *
	 * @return applyPacks 申购包数
	 */
	public Integer getApplyPacks() {
		return applyPacks;
	}

	/**
	 * 设置申购包数
	 *
	 * @param applyPacks 申购包数
	 */
	public void setApplyPacks(Integer applyPacks) {
		this.applyPacks = applyPacks;
	}

	/**
	 * 获取申购数量
	 *
	 * @return applyQuantity 申购数量
	 */
	public Integer getApplyQuantity() {
		return applyQuantity;
	}

	/**
	 * 设置申购数量
	 *
	 * @param applyQuantity 申购数量
	 */
	public void setApplyQuantity(Integer applyQuantity) {
		this.applyQuantity = applyQuantity;
	}

	/**
	 * 获取应付款
	 *
	 * @return shouldPay 应付款
	 */
	public Double getShouldPay() {
		return shouldPay;
	}

	/**
	 * 设置申购数量
	 *
	 * @param shouldPay 应付款
	 */
	public void setShouldPay(Double shouldPay) {
		this.shouldPay = shouldPay;
	}

	/**
	 * 获取付款方式
	 *
	 * @return payMethod 付款方式
	 */
	public Integer getPayMethod() {
		return payMethod;
	}

	/**
	 * 设置付款方式
	 *
	 * @param payMethod 付款方式
	 */
	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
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
	 * 获取申购网点
	 *
	 * @return applyBranch 申购网点
	 */
	public String getApplyBranch() {
		return applyBranch;
	}

	/**
	 * 设置申购网点
	 *
	 * @param applyBranch 申购网点
	 */
	public void setApplyBranch(String applyBranch) {
		this.applyBranch = applyBranch;
	}

	/**
	 * 获取申购人
	 *
	 * @return applicant 申购人
	 */
	public Integer getApplicant() {
		return applicant;
	}

	/**
	 * 设置申购人
	 *
	 * @param applicant 申购人
	 */
	public void setApplicant(Integer applicant) {
		this.applicant = applicant;
	}

	/**
	 * 获取申购时间
	 *
	 * @return applyTime 申购时间
	 */
	public Date getApplyTime() {
		return applyTime;
	}

	/**
	 * 设置申购时间
	 *
	 * @param applyTime 申购时间
	 */
	public void setApplyTime(Date applyTime) {
		this.applyTime = applyTime;
	}

	/**
	 * 获取审核状态
	 *
	 * @return auditState 审核状态
	 */
	public Integer getAuditState() {
		return auditState;
	}

	/**
	 * 设置审核状态
	 *
	 * @param auditState 审核状态
	 */
	public void setAuditState(Integer auditState) {
		this.auditState = auditState;
	}

	/**
	 * 获取审核网点
	 *
	 * @return auditBranch 审核网点
	 */
	public String getAuditBranch() {
		return auditBranch;
	}

	/**
	 * 设置审核网点
	 *
	 * @param auditBranch 审核网点
	 */
	public void setAuditBranch(String auditBranch) {
		this.auditBranch = auditBranch;
	}

	/**
	 * 获取审核人
	 *
	 * @return auditor 审核人
	 */
	public Integer getAuditor() {
		return auditor;
	}

	/**
	 * 设置审核人
	 *
	 * @param auditor 审核人
	 */
	public void setAuditor(Integer auditor) {
		this.auditor = auditor;
	}

	/**
	 * 获取审核时间
	 *
	 * @return auditTime 审核时间
	 */
	public Date getAuditTime() {
		return auditTime;
	}

	/**
	 * 设置审核时间
	 *
	 * @param auditTime 审核时间
	 */
	public void setAuditTime(Date auditTime) {
		this.auditTime = auditTime;
	}

	/**
	 * 获取操作原因
	 *
	 * @return auditRemark 操作原因
	 */
	public String getAuditRemark() {
		return auditRemark;
	}

	/**
	 * 设置操作原因
	 *
	 * @param auditRemark 操作原因
	 */
	public void setAuditRemark(String auditRemark) {
		this.auditRemark = auditRemark;
	}

	/**
	 * 发放状态
	 *
	 * @param releaseState 发放状态
	 */
	public Integer getReleaseState() {
		return releaseState;
	}

	/**
	 * 发放状态
	 *
	 * @param releaseState 发放状态
	 */
	public void setReleaseState(Integer releaseState) {
		this.releaseState = releaseState;
	}

	/**
	 * 设置开始时间
	 *
	 * @param startTime 开始时间
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置开始时间
	 *
	 * @param startTime 开始时间
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 结束时间
	 *
	 * @param endTime 结束时间
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 结束时间
	 *
	 * @param endTime 结束时间
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 获得多个单号
	 *
	 * @param applyNos 多个单号
	 */
	public List<String> getApplyNos() {
		return applyNos;
	}

	/**
	 * 设置多个单号
	 *
	 * @param applyNos 多个单号
	 */
	public void setApplyNos(List<String> applyNos) {
		this.applyNos = applyNos;
	}

	/**
	 * 获取网点集
	 *
	 * @param applyNos 多个网点集
	 */
	public List<String> getApplyBranchs() {
		return applyBranchs;
	}

	/**
	 * 设置网点集
	 *
	 * @param applyNos 多个网点集
	 */
	public void setApplyBranchs(List<String> applyBranchs) {
		this.applyBranchs = applyBranchs;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
