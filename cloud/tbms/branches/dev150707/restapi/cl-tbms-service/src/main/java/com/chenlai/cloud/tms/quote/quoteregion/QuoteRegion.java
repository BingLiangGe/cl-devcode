/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote.quoteregion;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 报价区域组静态实体类
 * 
 * @author Summer.Wu
 */
public class QuoteRegion extends AbstractStaticEntity {

	private static final long serialVersionUID = -4003626388605781790L;

	private Integer regionId;

	private Integer tenantId;

	private String regionName;

	private Integer regionType;

	private String destination;

	private String branchCode;

	/**
	 * 获取操作网点
	 *
	 * @return branchCode 操作网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置操作网点
	 * 
	 * @param branchCode 操作网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取目的地
	 *
	 * @return destination 目的地
	 */
	public String getDestination() {
		return destination;
	}

	/**
	 * 设置目的地
	 *
	 * @param destination 目的地
	 */
	public void setDestination(String destination) {
		this.destination = destination;
	}

	/**
	 * 获取区域组名称
	 *
	 * @return regionName 区域组名称
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * 设置区域组名称
	 *
	 * @param regionName 区域组名称
	 */
	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	/**
	 * 获取区域组ID
	 *
	 * @return regionId 区域组ID
	 */
	public Integer getRegionId() {
		return regionId;
	}

	/**
	 * 设置区域组ID
	 *
	 * @param regionId 区域组ID
	 */
	public void setRegionId(Integer regionId) {
		this.regionId = regionId;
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
	 * 获取区域组类型：1-寄件区域； 2-目的区域
	 *
	 * @return regionType 区域组类型：1-寄件区域； 2-目的区域
	 */
	public Integer getRegionType() {
		return regionType;
	}

	/**
	 * 设置区域组类型：1-寄件区域； 2-目的区域
	 *
	 * @param regionType 区域组类型：1-寄件区域； 2-目的区域
	 */
	public void setRegionType(Integer regionType) {
		this.regionType = regionType;
	}

}
