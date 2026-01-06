/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * TODO
 * 
 * @author chenlai0030
 */
public class MaterialRelease extends AbstractStaticEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	private Integer tenantId;

	private String releaseNo;

	private Date releaseDate;

	private Integer materialId;

	private String useofBranch;

	private Integer packs;

	private Integer quantity;

	private double needReceive;

	private Integer receiveState;

	private String startNo;

	private String endNo;

	private String remark;

	private Integer checkExisting;

	private Integer operator;

	private String operateBranch;

	private Date operateTime;

	private Date startOperateTime;

	private Date endOperateTime;

	private List<String> releaseNos;

	private String branchCode;

	private String applicationNo;

	// 申购信息
	private Integer applicationId;

	private Integer applyPacks;

	private Integer applyQuantity;

	private Integer payMethod;

	private String applyBranch;

	private Integer applicant;

	private Date applyTime;

	private Integer auditState;

	private String auditBranch;

	private Integer auditor;

	private Date auditTime;

	private Integer cancelState;

	private String cancelBranch;

	private Integer cancelPeople;

	private Date cancelTime;

	private List<String> applyNos;

	private Date startTime;

	private Date endTime;

	private Integer releaseState;

	/**
	 * 
	 * @param tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 
	 * @param releaseNo 发放序号
	 */
	public String getReleaseNo() {
		return releaseNo;
	}

	/**
	 * 
	 * @param releaseNo 发放序号
	 */
	public void setReleaseNo(String releaseNo) {
		this.releaseNo = releaseNo;
	}

	/**
	 * 
	 * @param releaseDate 发放日期
	 */
	public Date getReleaseDate() {
		return releaseDate;
	}

	/**
	 * 
	 * @param releaseDate 发放日期
	 */
	public void setReleaseDate(Date releaseDate) {
		this.releaseDate = releaseDate;
	}

	/**
	 * 
	 * @param materialId 物料ID
	 */
	public Integer getMaterialId() {
		return materialId;
	}

	/**
	 * 
	 * @param materialId 物料ID
	 */
	public void setMaterialId(Integer materialId) {
		this.materialId = materialId;
	}

	/**
	 * 
	 * @param useofBranch 使用网点
	 */
	public String getUseofBranch() {
		return useofBranch;
	}

	/**
	 * 
	 * @param useofBranch 使用网点
	 */
	public void setUseofBranch(String useofBranch) {
		this.useofBranch = useofBranch;
	}

	/**
	 * 
	 * @param packs 包装数
	 */
	public Integer getPacks() {
		return packs;
	}

	/**
	 * 
	 * @param packs 包装数
	 */
	public void setPacks(Integer packs) {
		this.packs = packs;
	}

	/**
	 * 
	 * @param quantity 发放数量
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 
	 * @param quantity 发放数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 
	 * @param needReceive 应收款
	 */
	public double getNeedReceive() {
		return needReceive;
	}

	/**
	 * 
	 * @param needReceive 应收款
	 */
	public void setNeedReceive(double needReceive) {
		this.needReceive = needReceive;
	}

	/**
	 * 
	 * @param receiveState 收款状态
	 */
	public Integer getReceiveState() {
		return receiveState;
	}

	/**
	 * 
	 * @param receiveState 收款状态
	 */
	public void setReceiveState(Integer receiveState) {
		this.receiveState = receiveState;
	}

	/**
	 * 
	 * @param startNo 起始单号
	 */
	public String getStartNo() {
		return startNo;
	}

	/**
	 * 
	 * @param startNo 起始单号
	 */
	public void setStartNo(String startNo) {
		this.startNo = startNo;
	}

	/**
	 * 
	 * @param endNo 终止单号
	 */
	public String getEndNo() {
		return endNo;
	}

	/**
	 * 
	 * @param endNo 终止单号
	 */
	public void setEndNo(String endNo) {
		this.endNo = endNo;
	}

	/**
	 * 
	 * @param remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 
	 * @param checkExisting 是否检查入库
	 */
	public Integer getCheckExisting() {
		return checkExisting;
	}

	/**
	 * 
	 * @param checkExisting 是否检查入库
	 */
	public void setCheckExisting(Integer checkExisting) {
		this.checkExisting = checkExisting;
	}

	/**
	 * 
	 * @param operator 操作人
	 */
	public Integer getOperator() {
		return operator;
	}

	/**
	 * 
	 * @param operator 操作人
	 */
	public void setOperator(Integer operator) {
		this.operator = operator;
	}

	/**
	 * 
	 * @param operateBranch 操作网点
	 */
	public String getOperateBranch() {
		return operateBranch;
	}

	/**
	 * 
	 * @param operateBranch 操作网点
	 */
	public void setOperateBranch(String operateBranch) {
		this.operateBranch = operateBranch;
	}

	/**
	 * 
	 * @param operateTime 操作时间
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 
	 * @param operateTime 操作时间
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 
	 * @param releaseNos 发放单号
	 */
	public List<String> getReleaseNos() {
		return releaseNos;
	}

	/**
	 * 
	 * @param releaseNos 发放单号
	 */
	public void setReleaseNos(List<String> releaseNos) {
		this.releaseNos = releaseNos;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	/**
	 * 
	 * @param startOperateTime 开始时间
	 */
	public Date getStartOperateTime() {
		return startOperateTime;
	}

	/**
	 * 
	 * @param startOperateTime 开始时间
	 */
	public void setStartOperateTime(Date startOperateTime) {
		this.startOperateTime = startOperateTime;
	}

	/**
	 * 
	 * @param endOperateTime 结束时间
	 */
	public Date getEndOperateTime() {
		return endOperateTime;
	}

	/**
	 * 
	 * @param endOperateTime 结束时间
	 */
	public void setEndOperateTime(Date endOperateTime) {
		this.endOperateTime = endOperateTime;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getApplicationNo() {
		return applicationNo;
	}

	public void setApplicationNo(String applicationNo) {
		this.applicationNo = applicationNo;
	}

	public Integer getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(Integer applicationId) {
		this.applicationId = applicationId;
	}

	public Integer getApplyPacks() {
		return applyPacks;
	}

	public void setApplyPacks(Integer applyPacks) {
		this.applyPacks = applyPacks;
	}

	public Integer getApplyQuantity() {
		return applyQuantity;
	}

	public void setApplyQuantity(Integer applyQuantity) {
		this.applyQuantity = applyQuantity;
	}

	public Integer getPayMethod() {
		return payMethod;
	}

	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
	}

	public String getApplyBranch() {
		return applyBranch;
	}

	public void setApplyBranch(String applyBranch) {
		this.applyBranch = applyBranch;
	}

	public Integer getApplicant() {
		return applicant;
	}

	public void setApplicant(Integer applicant) {
		this.applicant = applicant;
	}

	public Date getApplyTime() {
		return applyTime;
	}

	public void setApplyTime(Date applyTime) {
		this.applyTime = applyTime;
	}

	public Integer getAuditState() {
		return auditState;
	}

	public void setAuditState(Integer auditState) {
		this.auditState = auditState;
	}

	public String getAuditBranch() {
		return auditBranch;
	}

	public void setAuditBranch(String auditBranch) {
		this.auditBranch = auditBranch;
	}

	public Integer getAuditor() {
		return auditor;
	}

	public void setAuditor(Integer auditor) {
		this.auditor = auditor;
	}

	public Date getAuditTime() {
		return auditTime;
	}

	public void setAuditTime(Date auditTime) {
		this.auditTime = auditTime;
	}

	public Integer getCancelState() {
		return cancelState;
	}

	public void setCancelState(Integer cancelState) {
		this.cancelState = cancelState;
	}

	public String getCancelBranch() {
		return cancelBranch;
	}

	public void setCancelBranch(String cancelBranch) {
		this.cancelBranch = cancelBranch;
	}

	public Integer getCancelPeople() {
		return cancelPeople;
	}

	public void setCancelPeople(Integer cancelPeople) {
		this.cancelPeople = cancelPeople;
	}

	public Date getCancelTime() {
		return cancelTime;
	}

	public void setCancelTime(Date cancelTime) {
		this.cancelTime = cancelTime;
	}

	public List<String> getApplyNos() {
		return applyNos;
	}

	public void setApplyNos(List<String> applyNos) {
		this.applyNos = applyNos;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getEndTime() {
		return endTime;
	}

	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	public Integer getReleaseState() {
		return releaseState;
	}

	public void setReleaseState(Integer releaseState) {
		this.releaseState = releaseState;
	}

}
