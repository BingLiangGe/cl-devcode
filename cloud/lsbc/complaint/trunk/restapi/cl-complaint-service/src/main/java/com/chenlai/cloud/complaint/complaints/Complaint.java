/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.complaint.complaints;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 投诉管理实体类
 * 
 * @author hardy.cui
 */
public class Complaint extends AbstractStaticEntity {

	private static final long serialVersionUID = 656554069552368477L;

	private String auditBranch;

	private Integer auditor;

	private Integer auditState;

	private Date auditTime;

	private Double claimAmount;

	private String complaintBranch;

	private String complaintContent;

	private String complaintedBranch;

	private Integer complaintedPeople;

	private Integer complainter;

	private Integer complaintId;

	private String complaintNo;

	private Date complaintTime;

	private Integer complaintType;

	private String contactsPhone;

	private String handleBranch;

	private Integer handler;

	private String handleResult;

	private Date handleTime;

	private Double payforAmount;

	private Integer tenantId;

	private String wayBillNo;

	private Date queryTimeStart;

	private Date queryTimeEnd;

	private List<String> wayBillNos;

	private String innerCode;

	private String replyInfo;

	private String attachName;

	private String attachUrl;

	private Integer complaintWayNoTypeId;

	private List<String> branchCodeList;

	/**
	 * 获取[回复]
	 *
	 * @return replyInfo [回复]
	 */
	public String getReplyInfo() {
		return replyInfo;
	}

	/**
	 * 设置[回复]
	 * 
	 * @param replyInfo [回复]
	 */
	public void setReplyInfo(String replyInfo) {
		this.replyInfo = replyInfo;
	}

	/**
	 * 获取 网点内部编码
	 *
	 * @return innerCode 网点内部编码
	 */
	public String getInnerCode() {
		return innerCode;
	}

	/**
	 * 设置 网点内部编码
	 *
	 * @param innerCode 网点内部编码
	 */
	public void setInnerCode(String innerCode) {
		this.innerCode = innerCode;
	}

	/**
	 * 获取运单号列表[wayBillNos]
	 *
	 * @return wayBillNos [wayBillNos]
	 */
	public List<String> getWayBillNos() {
		return wayBillNos;
	}

	/**
	 * 设置[wayBillNos]
	 * 
	 * @param wayBillNos [wayBillNos]
	 */
	public void setWayBillNos(List<String> wayBillNos) {
		this.wayBillNos = wayBillNos;
	}

	/**
	 * 获取 查询开始时间
	 *
	 * @return queryTimeStart 查询开始时间
	 */
	public Date getQueryTimeStart() {
		return queryTimeStart;
	}

	/**
	 * 设置 查询开始时间
	 *
	 * @param queryTimeStart 查询开始时间
	 */
	public void setQueryTimeStart(Date queryTimeStart) {
		this.queryTimeStart = queryTimeStart;
	}

	/**
	 * 获取 查询结束时间
	 *
	 * @return queryTimeEnd 查询结束时间
	 */
	public Date getQueryTimeEnd() {
		return queryTimeEnd;
	}

	/**
	 * 设置 查询结束时间
	 *
	 * @param queryTimeEnd 查询结束时间
	 */
	public void setQueryTimeEnd(Date queryTimeEnd) {
		this.queryTimeEnd = queryTimeEnd;
	}

	/**
	 * 获取审批网点
	 *
	 * @return auditBranch 审批网点
	 */
	public String getAuditBranch() {
		return auditBranch;
	}

	/**
	 * 设置审批网点
	 *
	 * @param auditBranch 审批网点
	 */
	public void setAuditBranch(String auditBranch) {
		this.auditBranch = auditBranch;
	}

	/**
	 * 获取审批人
	 *
	 * @return auditor 审批人
	 */
	public Integer getAuditor() {
		return auditor;
	}

	/**
	 * 设置审批人
	 *
	 * @param auditor 审批人
	 */
	public void setAuditor(Integer auditor) {
		this.auditor = auditor;
	}

	/**
	 * 获取审批状态
	 *
	 * @return auditState 审批状态
	 */
	public Integer getAuditState() {
		return auditState;
	}

	/**
	 * 设置审批状态
	 *
	 * @param auditState 审批状态
	 */
	public void setAuditState(Integer auditState) {
		this.auditState = auditState;
	}

	/**
	 * 获取审批时间
	 *
	 * @return auditTime 审批时间
	 */
	public Date getAuditTime() {
		return auditTime;
	}

	/**
	 * 设置审批时间
	 *
	 * @param auditTime 审批时间
	 */
	public void setAuditTime(Date auditTime) {
		this.auditTime = auditTime;
	}

	/**
	 * 获取索赔金额
	 *
	 * @return claimAmount 索赔金额
	 */
	public Double getClaimAmount() {
		return claimAmount;
	}

	/**
	 * 设置索赔金额
	 *
	 * @param claimAmount 索赔金额
	 */
	public void setClaimAmount(Double claimAmount) {
		this.claimAmount = claimAmount;
	}

	/**
	 * 获取投诉网点
	 *
	 * @return complaintBranch 投诉网点
	 */
	public String getComplaintBranch() {
		return complaintBranch;
	}

	/**
	 * 设置投诉网点
	 *
	 * @param complaintBranch 投诉网点
	 */
	public void setComplaintBranch(String complaintBranch) {
		this.complaintBranch = complaintBranch;
	}

	/**
	 * 获取投诉内容
	 *
	 * @return complaintContent 投诉内容
	 */
	public String getComplaintContent() {
		return complaintContent;
	}

	/**
	 * 设置投诉内容
	 *
	 * @param complaintContent 投诉内容
	 */
	public void setComplaintContent(String complaintContent) {
		this.complaintContent = complaintContent;
	}

	/**
	 * 获取被投诉网点
	 *
	 * @return complaintedBranch 被投诉网点
	 */
	public String getComplaintedBranch() {
		return complaintedBranch;
	}

	/**
	 * 设置被投诉网点
	 *
	 * @param complaintedBranch 被投诉网点
	 */
	public void setComplaintedBranch(String complaintedBranch) {
		this.complaintedBranch = complaintedBranch;
	}

	/**
	 * 获取被投诉人
	 *
	 * @return complaintedPeople 被投诉人
	 */
	public Integer getComplaintedPeople() {
		return complaintedPeople;
	}

	/**
	 * 设置被投诉人
	 *
	 * @param complaintedPeople 被投诉人
	 */
	public void setComplaintedPeople(Integer complaintedPeople) {
		this.complaintedPeople = complaintedPeople;
	}

	/**
	 * 获取投诉人
	 *
	 * @return complainter 投诉人
	 */
	public Integer getComplainter() {
		return complainter;
	}

	/**
	 * 设置投诉人
	 *
	 * @param complainter 投诉人
	 */
	public void setComplainter(Integer complainter) {
		this.complainter = complainter;
	}

	/**
	 * 获取投诉ID
	 *
	 * @return complaintId 投诉ID
	 */
	public Integer getComplaintId() {
		return complaintId;
	}

	/**
	 * 设置投诉ID
	 *
	 * @param complaintId 投诉ID
	 */
	public void setComplaintId(Integer complaintId) {
		this.complaintId = complaintId;
	}

	/**
	 * 获取投诉流水号
	 *
	 * @return complaintNo 投诉流水号
	 */
	public String getComplaintNo() {
		return complaintNo;
	}

	/**
	 * 设置投诉流水号
	 *
	 * @param complaintNo 投诉流水号
	 */
	public void setComplaintNo(String complaintNo) {
		this.complaintNo = complaintNo;
	}

	/**
	 * 获取投诉时间
	 *
	 * @return complaintTime 投诉时间
	 */
	public Date getComplaintTime() {
		return complaintTime;
	}

	/**
	 * 设置投诉时间
	 *
	 * @param complaintTime 投诉时间
	 */
	public void setComplaintTime(Date complaintTime) {
		this.complaintTime = complaintTime;
	}

	/**
	 * 获取投诉类型
	 *
	 * @return complaintType 投诉类型
	 */
	public Integer getComplaintType() {
		return complaintType;
	}

	/**
	 * 设置投诉类型
	 *
	 * @param complaintType 投诉类型
	 */
	public void setComplaintType(Integer complaintType) {
		this.complaintType = complaintType;
	}

	/**
	 * 获取联系电话
	 *
	 * @return contactsPhone 联系电话
	 */
	public String getContactsPhone() {
		return contactsPhone;
	}

	/**
	 * 设置联系电话
	 *
	 * @param contactsPhone 联系电话
	 */
	public void setContactsPhone(String contactsPhone) {
		this.contactsPhone = contactsPhone;
	}

	/**
	 * 获取中心处理网点
	 *
	 * @return handleBranch 中心处理网点
	 */
	public String getHandleBranch() {
		return handleBranch;
	}

	/**
	 * 设置中心处理网点
	 *
	 * @param handleBranch 中心处理网点
	 */
	public void setHandleBranch(String handleBranch) {
		this.handleBranch = handleBranch;
	}

	/**
	 * 获取中心处理人
	 *
	 * @return handler 中心处理人
	 */
	public Integer getHandler() {
		return handler;
	}

	/**
	 * 设置中心处理人
	 *
	 * @param handler 中心处理人
	 */
	public void setHandler(Integer handler) {
		this.handler = handler;
	}

	/**
	 * 获取中心处理结果
	 *
	 * @return handleResult 中心处理结果
	 */
	public String getHandleResult() {
		return handleResult;
	}

	/**
	 * 设置中心处理结果
	 *
	 * @param handleResult 中心处理结果
	 */
	public void setHandleResult(String handleResult) {
		this.handleResult = handleResult;
	}

	/**
	 * 获取中心处理时间
	 *
	 * @return handleTime 中心处理时间
	 */
	public Date getHandleTime() {
		return handleTime;
	}

	/**
	 * 设置中心处理时间
	 *
	 * @param handleTime 中心处理时间
	 */
	public void setHandleTime(Date handleTime) {
		this.handleTime = handleTime;
	}

	/**
	 * 获取赔偿金额
	 *
	 * @return payforAmount 赔偿金额
	 */
	public Double getPayforAmount() {
		return payforAmount;
	}

	/**
	 * 设置赔偿金额
	 *
	 * @param payforAmount 赔偿金额
	 */
	public void setPayforAmount(Double payforAmount) {
		this.payforAmount = payforAmount;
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
	 * 获取投诉单号
	 *
	 * @return wayBillNo 投诉单号
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置投诉单号
	 *
	 * @param waybillNo 投诉单号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取附件名称
	 *
	 * @return attachName 附件名称
	 */
	public String getAttachName() {
		return attachName;
	}

	/**
	 * 设置附件名称
	 *
	 * @return attachName 附件名称
	 */
	public void setAttachName(String attachName) {
		this.attachName = attachName;
	}

	/**
	 * 获取附件地址
	 *
	 * @return attachUrl 附件地址
	 */
	public String getAttachUrl() {
		return attachUrl;
	}

	/**
	 * 设置附件地址
	 *
	 * @return attachUrl 附件地址
	 */
	public void setAttachUrl(String attachUrl) {
		this.attachUrl = attachUrl;
	}

	/**
	 * 获取投诉单号类型ID
	 * 
	 * @return complaintWayNoTypeId 投诉单号类型ID
	 */
	public Integer getComplaintWayNoTypeId() {
		return complaintWayNoTypeId;
	}

	/**
	 * 设置投诉单号类型ID
	 * 
	 * @param complaintWayNoTypeId 投诉单号类型ID
	 */
	public void setComplaintWayNoTypeId(Integer complaintWayNoTypeId) {
		this.complaintWayNoTypeId = complaintWayNoTypeId;
	}

	/**
	 * 本网点及下属网点编号数据集
	 * 
	 * @return branchCodeList 本网点及下属网点编号数据集
	 */
	public List<String> getBranchCodeList() {
		return branchCodeList;
	}

	/**
	 * 本网点及下属网点编号数据集
	 * 
	 * @param branchCodeList 本网点及下属网点编号数据集
	 */
	public void setBranchCodeList(List<String> branchCodeList) {
		this.branchCodeList = branchCodeList;
	}
}
