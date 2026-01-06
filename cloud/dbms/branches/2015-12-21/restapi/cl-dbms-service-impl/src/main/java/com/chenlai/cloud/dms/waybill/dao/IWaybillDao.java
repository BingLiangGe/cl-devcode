/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.waybill.entity.Waybill;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 运单DAO
 * 
 * @author swing.luo
 */
public interface IWaybillDao extends IDbmsMarker {

	/**
	 * 
	 * 运单录入批量保存
	 *
	 * @param waybills 保存的运单信息
	 */
	public void saveWaybills(List<Waybill> waybills);

	/**
	 * 
	 * 根据运单号查询运单信息
	 * 
	 * @param tenantId 租户ID
	 * @param waybillNo 运单号
	 */
	public Waybill findWaybillByWaybillNo(@Param(value = "tenantId") Integer tenantId, @Param(value = "waybillNo") String waybillNo);

	/**
	 * 
	 * 批量查询单号，用于判断是否存在重复。
	 *
	 * @param tenantId
	 * @param waybills
	 */
	public List<String> queryInCodes(@Param("tenantId") Integer tenantId, @Param("list") List<Waybill> waybills);

	/**
	 * 
	 * 查找运单
	 * 
	 * @param param 参数列表
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWaybills(Map<String, Object> param);

	/**
	 * 根据租户ID、运单号查找订单详细
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 运单编号
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWaybillDetailById(Map<String, Object> param);

	/**
	 * 
	 * 更新运单
	 *
	 * @param list 参数列表
	 */
	public void waybillUpdate(IDynamicEntity entity);
}
