/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.service;

import java.util.List;

import com.chenlai.cloud.dms.waybill.entity.Waybill;

/**
 * DMS运单Service
 * 
 * @author swing.luo
 */
public interface IWaybillService {

	/**
	 * 
	 * 运单录入批量保存
	 *
	 * @param tenantId 租户id
	 * @param creatorCode 操作员编号
	 * @param createBranch 操作网点
	 * @param waybills 保存的运单信息
	 */
	public void saveWaybills(Integer tenantId, List<Waybill> waybills);

	/**
	 * 
	 * 根据运单号查询运单信息
	 * 
	 * @param tenantId 租户ID
	 * @param waybillNo 运单号
	 */
	public Waybill findWaybillByWaybillNo(Integer tenantId, String waybillNo);

	/**
	 * 
	 * 批量查询单号，用于判断是否存在重复。
	 *
	 * @param tenantId
	 * @param waybills
	 */
	public List<String> queryInCodes(Integer tenantId, List<Waybill> waybills);
}
