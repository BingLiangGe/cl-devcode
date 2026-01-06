/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.warehouse.entity;

import java.util.List;

/**
 * 库位号线路序列
 * 
 * @author swing.luo
 */
public class WarehouseSequence {
	private Integer tenantId;

	private String branchCode;

	private String areaCode;

	private String warehouseCode;

	private Integer seqNo;

	private List<String> warehouseCodes;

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
	 * 设置分区编号
	 *
	 * @param areaCode 分区编号
	 */
	public void setAreaCode(String areaCode) {
		this.areaCode = areaCode;
	}

	/**
	 * 获取分区编号
	 *
	 * @return areaCode 分区编号
	 */
	public String getAreaCode() {
		return this.areaCode;
	}

	/**
	 * 设置库位编号
	 *
	 * @param warehouseCode 库位编号
	 */
	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode;
	}

	/**
	 * 获取库位编号
	 *
	 * @return warehouseCode 库位编号
	 */
	public String getWarehouseCode() {
		return this.warehouseCode;
	}

	/**
	 * 设置排序号
	 *
	 * @param seqNo 排序号
	 */
	public void setSeqNo(Integer seqNo) {
		this.seqNo = seqNo;
	}

	/**
	 * 获取排序号
	 *
	 * @return seqNo 排序号
	 */
	public Integer getSeqNo() {
		return this.seqNo;
	}

	/**
	 * 
	 * 多个库位号，用作查询条件
	 *
	 * @return
	 */
	public List<String> getWarehouseCodes() {
		return warehouseCodes;
	}

	/**
	 * 
	 * 多个库位号，用作查询条件
	 *
	 * @param warehouseCodes
	 */
	public void setWarehouseCodes(List<String> warehouseCodes) {
		this.warehouseCodes = warehouseCodes;
	}

}
