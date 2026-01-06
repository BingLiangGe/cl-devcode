/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 接货派车明细实体类
 * 
 * @author Lance.Lin
 */
public class PickupDispatchDetail extends AbstractStaticEntity {

	private static final long serialVersionUID = 6092324274532681334L;

	private Integer dispatchDetailId;

	private Integer tenantId;

	private String dispatchNo;

	private String branchCode;

	private Integer bindOrderType;

	private String bindOrderNo;

	/**
	 * 获取 接货派车明细ID，主键自增长
	 *
	 * @return dispatchDetailId 接货派车明细ID，主键自增长
	 */
	public Integer getDispatchDetailId() {
		return dispatchDetailId;
	}

	/**
	 * 设置 接货派车明细ID，主键自增长
	 *
	 * @param dispatchDetailId 接货派车明细ID，主键自增长
	 */
	public void setDispatchDetailId(Integer dispatchDetailId) {
		this.dispatchDetailId = dispatchDetailId;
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
	 * 获取 出车编号
	 *
	 * @return dispatchNo 出车编号
	 */
	public String getDispatchNo() {
		return dispatchNo;
	}

	/**
	 * 设置 出车编号
	 *
	 * @param dispatchNo 出车编号
	 */
	public void setDispatchNo(String dispatchNo) {
		this.dispatchNo = dispatchNo;
	}

	/**
	 * 获取 操作网点编号
	 *
	 * @return branchCode 操作网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 操作网点编号
	 *
	 * @param branchCode 操作网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 接单类型：1：运单接货，2：订单接货。
	 *
	 * @return bindOrderType 接单类型：1：运单接货，2：订单接货。
	 */
	public Integer getBindOrderType() {
		return bindOrderType;
	}

	/**
	 * 设置 接单类型：1：运单接货，2：订单接货。
	 *
	 * @param bindOrderType 接单类型：1：运单接货，2：订单接货。
	 */
	public void setBindOrderType(Integer bindOrderType) {
		this.bindOrderType = bindOrderType;
	}

	/**
	 * 获取 单据编号：运单号或订单号
	 *
	 * @return bindOrderNo 单据编号：运单号或订单号
	 */
	public String getBindOrderNo() {
		return bindOrderNo;
	}

	/**
	 * 设置 单据编号：运单号或订单号
	 *
	 * @param bindOrderNo 单据编号：运单号或订单号
	 */
	public void setBindOrderNo(String bindOrderNo) {
		this.bindOrderNo = bindOrderNo;
	}
}
