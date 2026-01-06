/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.dms.waybill.entity.Waybill;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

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

	/**
	 * 
	 * 查找运单
	 * 
	 * @param param 条件参数
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWaybill(Map<String, Object> param);

	/**
	 * 根据租户ID、运单号查找运单详细
	 *
	 * @param tenantId 租户ID
	 * @param waybillNo 运单编号
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWaybillDetailById(Map<String, Object> param);

	/**
	 * 
	 * 更新运单
	 *
	 * @param list 参数列表
	 */
	public boolean waybillUpdate(List<? extends IDynamicEntity> list);
}
