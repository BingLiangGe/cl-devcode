/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.troublebill.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 问题件回复实体类
 * 
 * @author Lance.Lin
 */
public class TroublePackageReply extends AbstractStaticEntity {

	private static final long serialVersionUID = 1888514195165480642L;

	private Integer replyId;

	private Integer tenantId;

	private Integer troublePackageId;

	private Integer replyer;

	private String replyBranchCode;

	private Date replyTime;

	private String replyContent;

	private List<String> replyInfo;

	/**
	 * 获取回复ID
	 *
	 * @return replyId 回复ID
	 */
	public Integer getReplyId() {
		return replyId;
	}

	/**
	 * 设置回复ID
	 *
	 * @param replyId 回复ID
	 */
	public void setReplyId(Integer replyId) {
		this.replyId = replyId;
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
	 * 获取问题件ID
	 *
	 * @return troublePackageId 问题件ID
	 */
	public Integer getTroublePackageId() {
		return troublePackageId;
	}

	/**
	 * 设置问题件ID
	 *
	 * @param troublePackageId 问题件ID
	 */
	public void setTroublePackageId(Integer troublePackageId) {
		this.troublePackageId = troublePackageId;
	}

	/**
	 * 获取回复人编号
	 *
	 * @return replyer 回复人编号
	 */
	public Integer getReplyer() {
		return replyer;
	}

	/**
	 * 设置回复人编号
	 *
	 * @param replyer 回复人编号
	 */
	public void setReplyer(Integer replyer) {
		this.replyer = replyer;
	}

	/**
	 * 获取回复网点编号
	 *
	 * @return replyBranchCode 回复网点编号
	 */
	public String getReplyBranchCode() {
		return replyBranchCode;
	}

	/**
	 * 设置回复网点编号
	 *
	 * @param replyBranchCode 回复网点编号
	 */
	public void setReplyBranchCode(String replyBranchCode) {
		this.replyBranchCode = replyBranchCode;
	}

	/**
	 * 获取回复时间
	 *
	 * @return replyTime 回复时间
	 */
	public Date getReplyTime() {
		return replyTime;
	}

	/**
	 * 设置回复时间
	 *
	 * @param replyTime 回复时间
	 */
	public void setReplyTime(Date replyTime) {
		this.replyTime = replyTime;
	}

	/**
	 * 获取回复内容
	 *
	 * @return replyContent 回复内容
	 */
	public String getReplyContent() {
		return replyContent;
	}

	/**
	 * 设置回复内容
	 *
	 * @param replyContent 回复内容
	 */
	public void setReplyContent(String replyContent) {
		this.replyContent = replyContent;
	}

	/**
	 * 获取回复信息
	 *
	 * @return replyInfo 回复信息
	 */
	public List<String> getReplyInfo() {
		return replyInfo;
	}

	/**
	 * 设置回复信息
	 * 
	 * @param replyInfo 回复信息
	 */
	public void setReplyInfo(List<String> replyInfo) {
		this.replyInfo = replyInfo;
	}
}
