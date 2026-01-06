/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;

/**
 * 接货派车明细Service接口
 *
 * @author Lance.Lin
 */
public interface IPickupDispatchDetailService {
	/**
	 * 添加派车明细
	 *
	 * @param pickupDispatchDetail
	 * @return 返回受影响的行数
	 */
	public Integer insertPickupDispatchDetail(PickupDispatchDetail pickupDispatchDetail) throws Exception;

	/**
	 * 根据出车编号查询接货派车明细表
	 *
	 * @param pickupDispatchDetail 接货派车明细对象参数的传入
	 * @return
	 */
	public List<WayBill> findDispatchNo(PickupDispatchDetail pickupDispatchDetail) throws Exception;

	/**
	 * 根据租户ID、出车编号删除对应的派车明细记录
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @return 返回受影响的行数
	 */
	public Integer deletePickupDispatchDetail(Integer tenantId, String dispatchNo) throws Exception;

	/**
	 * 根据租户ID、出车编号查询派车明细列表
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @return 返回实体对象列表
	 */
	public List<PickupDispatchDetail> findPickupDispatchDetail(Integer tenantId, String dispatchNo) throws Exception;
}
