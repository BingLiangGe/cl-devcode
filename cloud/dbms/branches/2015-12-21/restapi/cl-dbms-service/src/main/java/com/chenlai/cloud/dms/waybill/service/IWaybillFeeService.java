/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.dms.waybill.entity.WaybillFee;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 运单费用
 * 
 * @author lance.lin
 */
public interface IWaybillFeeService {

	/**
	 * 
	 * 获取运单费用明细
	 *
	 * @param tenantId 租户ID
	 * @param waybillNo 运单编号
	 * @return
	 */
	public List<WaybillFee> findWaybillFeeByWaybillNo(Integer tenantId, String waybillNo);

	/**
	 * 查询运单其他费用(根据单号)
	 * 
	 * @param param 租户id
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWaybillFeeByNo(Map<String, Object> param);

	/**
	 * 保存运单的所有费用 steven.wang
	 * 
	 * @param List<Map<String, Object>> map
	 * @return boolean
	 */
	public boolean saveWayBillFee(List<Map<String, Object>> map);
}
