/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.io.Serializable;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 
 * @author jerry.chen
 */
public class AdvanceGeneralStage extends AbstractStaticEntity implements Serializable {

	private static final long serialVersionUID = -5358537833031860203L;

	private Integer generalStageId;

	private Integer tenantId;

	private Integer accountFeeTypeId;

	private Integer generalStage;

	private Integer generalCondition;

	private Integer generalAction;

	/**
	 * 获取 主键ID
	 *
	 * @return generalStageId 主键ID
	 */
	public Integer getGeneralStageId() {
		return generalStageId;
	}

	/**
	 * 设置 主键ID
	 *
	 * @param generalStageId 主键ID
	 */
	public void setGeneralStageId(Integer generalStageId) {
		this.generalStageId = generalStageId;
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
	 * 获取 预付款设置ID
	 *
	 * @return accountFeeTypeId 预付款设置ID
	 */
	public Integer getAccountFeeTypeId() {
		return accountFeeTypeId;
	}

	/**
	 * 设置 预付款设置ID
	 *
	 * @param accountFeeTypeId 预付款设置ID
	 */
	public void setAccountFeeTypeId(Integer accountFeeTypeId) {
		this.accountFeeTypeId = accountFeeTypeId;
	}

	/**
	 * 获取/ 产生环节
	 *
	 * @return generalStage / 产生环节
	 */
	public Integer getGeneralStage() {
		return generalStage;
	}

	/**
	 * 设置/ 产生环节
	 *
	 * @param generalStage / 产生环节
	 */
	public void setGeneralStage(Integer generalStage) {
		this.generalStage = generalStage;
	}

	/**
	 * 获取 产生条件
	 *
	 * @return generalCondition 产生条件
	 */
	public Integer getGeneralCondition() {
		return generalCondition;
	}

	/**
	 * 设置 产生条件
	 *
	 * @param generalCondition 产生条件
	 */
	public void setGeneralCondition(Integer generalCondition) {
		this.generalCondition = generalCondition;
	}

	/**
	 * 获取 产生动作
	 *
	 * @return generalAction 产生动作
	 */
	public Integer getGeneralAction() {
		return generalAction;
	}

	/**
	 * 设置 产生动作
	 *
	 * @param generalAction 产生动作
	 */
	public void setGeneralAction(Integer generalAction) {
		this.generalAction = generalAction;
	}
}
