/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 拣货清单
 * 
 * @author swing.luo
 */
public class PickList extends AbstractStaticEntity {

	private Integer pickListId;

	private Integer tenantId;

	private String branchCode;

	private String pickListCode;

	private java.util.Date pickUpDate;

	private Integer operator;

	private java.util.Date operateTime;

	/**
	 * 设置拣货单id
	 *
	 * @param pickListId 拣货单id
	 */
	public void setPickListId(Integer pickListId) {
		this.pickListId = pickListId;
	}

	/**
	 * 获取拣货单id
	 *
	 * @return pickListId 拣货单id
	 */
	public Integer getPickListId() {
		return this.pickListId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return this.tenantId;
	}

	/**
	 * 设置所属仓库
	 *
	 * @param branchCode 所属仓库
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取所属仓库
	 *
	 * @return branchCode 所属仓库
	 */
	public String getBranchCode() {
		return this.branchCode;
	}

	/**
	 * 设置拣货单编号
	 *
	 * @param pickListCode 拣货单编号
	 */
	public void setPickListCode(String pickListCode) {
		this.pickListCode = pickListCode;
	}

	/**
	 * 获取拣货单编号
	 *
	 * @return pickListCode 拣货单编号
	 */
	public String getPickListCode() {
		return this.pickListCode;
	}

	/**
	 * 设置下单日期
	 *
	 * @param pickUpDate 下单日期
	 */
	public void setPickUpDate(java.util.Date pickUpDate) {
		this.pickUpDate = pickUpDate;
	}

	/**
	 * 获取下单日期
	 *
	 * @return pickUpDate 下单日期
	 */
	public java.util.Date getPickUpDate() {
		return this.pickUpDate;
	}

	/**
	 * 设置操作员
	 *
	 * @param operator 操作员
	 */
	public void setOperator(Integer operator) {
		this.operator = operator;
	}

	/**
	 * 获取操作员
	 *
	 * @return operator 操作员
	 */
	public Integer getOperator() {
		return this.operator;
	}

	/**
	 * 设置操作时间
	 *
	 * @param operateTime 操作时间
	 */
	public void setOperateTime(java.util.Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 获取操作时间
	 *
	 * @return operateTime 操作时间
	 */
	public java.util.Date getOperateTime() {
		return this.operateTime;
	}
}
