/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 干线费应付确认实体类定义
 * 
 * @author arvin.yang
 */
public class FinRoutePayableConfirm extends AbstractStaticEntity {

	private static final long serialVersionUID = 228837063710088157L;

	private Integer confirmId;// 确认ID

	private Integer tenantId;// 租户ID

	private String payableBranch;// 应付网点#即发车网点

	private String receiveBranch;// 应收网点#为配载线路表中的网点，因承担了部分运费，此处需应收

	private Double needPayTotal;// 应付金额

	private Integer creator;// 确认人

	private Date createTime;// 确认时间

	private Integer confirmState;// 确认状态#可选值：0 未确认；1 已确认

	/**
	 * 获取 确认ID
	 *
	 * @return confirmId 确认ID
	 */
	public Integer getConfirmId() {
		return confirmId;
	}

	/**
	 * 设置 确认ID
	 *
	 * @param confirmId 确认ID
	 */
	public void setConfirmId(Integer confirmId) {
		this.confirmId = confirmId;
	}

	/**
	 * 获取 租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取 应付网点#即发车网点
	 *
	 * @return payableBranch 应付网点#即发车网点
	 */
	public String getPayableBranch() {
		return payableBranch;
	}

	/**
	 * 设置 应付网点#即发车网点
	 *
	 * @param payableBranch 应付网点#即发车网点
	 */
	public void setPayableBranch(String payableBranch) {
		this.payableBranch = payableBranch;
	}

	/**
	 * 获取 应收网点#为配载线路表中的网点，因承担了部分运费，此处需应收
	 *
	 * @return receiveBranch 应收网点#为配载线路表中的网点，因承担了部分运费，此处需应收
	 */
	public String getReceiveBranch() {
		return receiveBranch;
	}

	/**
	 * 设置 应收网点#为配载线路表中的网点，因承担了部分运费，此处需应收
	 *
	 * @param receiveBranch 应收网点#为配载线路表中的网点，因承担了部分运费，此处需应收
	 */
	public void setReceiveBranch(String receiveBranch) {
		this.receiveBranch = receiveBranch;
	}

	/**
	 * 获取 应付金额
	 *
	 * @return needPayTotal 应付金额
	 */
	public Double getNeedPayTotal() {
		return needPayTotal;
	}

	/**
	 * 设置 应付金额
	 *
	 * @param needPayTotal 应付金额
	 */
	public void setNeedPayTotal(Double needPayTotal) {
		this.needPayTotal = needPayTotal;
	}

	/**
	 * 获取 确认人
	 *
	 * @return creator 确认人
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置 确认人
	 *
	 * @param creator 确认人
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取 确认时间
	 *
	 * @return createTime 确认时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置 确认时间
	 *
	 * @param createTime 确认时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取 确认状态#可选值：0 未确认；1 已确认
	 *
	 * @return confirmState 确认状态#可选值：0 未确认；1 已确认
	 */
	public Integer getConfirmState() {
		return confirmState;
	}

	/**
	 * 设置 确认状态#可选值：0 未确认；1 已确认
	 *
	 * @param confirmState 确认状态#可选值：0 未确认；1 已确认
	 */
	public void setConfirmState(Integer confirmState) {
		this.confirmState = confirmState;
	}

}
