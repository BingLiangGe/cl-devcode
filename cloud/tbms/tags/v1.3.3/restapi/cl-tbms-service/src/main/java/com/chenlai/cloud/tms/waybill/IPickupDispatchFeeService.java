/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;

/**
 * 接货派车费用明细Service接口
 *
 * @author Lance.Lin
 */
public interface IPickupDispatchFeeService {
	/**
	 * 添加派车费用
	 *
	 * @param pickupDispatchFee
	 * @return 返回受影响的行数
	 */
	public Integer insertPickupDispatchFee(PickupDispatchFee pickupDispatchFee) throws Exception;

	/**
	 * 根据租户ID、出车编号删除对应的派车费用
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @return 返回受影响的行数
	 */
	public Integer deletePickupDispatchFee(Integer tenantId, String dispatchNo) throws Exception;

	/**
	 * 根据租户ID、出车编号查询派车费用列表
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @return 返回实体对象列表
	 */
	public List<PickupDispatchFee> findPickupDispatchFee(Integer tenantId, String dispatchNo) throws Exception;
}
