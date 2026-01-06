/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.waybill.entity.WaybillFee;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 运单其它费用
 * 
 * @author lance.lin
 */
public interface IWaybillFeeDao extends IDbmsMarker {
	/**
	 * 
	 * 获取运单费用明细
	 *
	 * @param tenantId 租户ID
	 * @param waybillNo 运单编号
	 * @return
	 */
	public List<WaybillFee> findWaybillFeeByWaybillNo(@Param("tenantId") Integer tenantId, @Param("waybillNo") String waybillNo);

	/**
	 * 查找运单费用信息
	 *
	 * @param map
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWaybillFeeByNo(Map<String, Object> param);

	/**
	 * 保存运单信息
	 *
	 * @param map
	 * @return
	 */
	public void saveWayBillFee(Map<String, Object> entity);

	/**
	 * 删除费用信息
	 *
	 * @param map
	 * @return
	 */
	public void deleteWayBillFee(Map<String, Object> map);
}
