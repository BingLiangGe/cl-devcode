/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;

/**
 * 接货派车Service接口
 *
 * @author Lance.Lin
 */
public interface IPickupDispatchService {

	/**
	 * 接货派车查询
	 *
	 * @param pickupDispatch 接货派车对象参数的传入
	 * @return
	 */
	public List<PickupDispatch> findPickupDispatch(PickupDispatch pickupDispatch) throws Exception;

	/**
	 * 根据租户ID、出车编号查询派车信息、费用信息及绑定关系列表
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @param branchCode 操作网点编码
	 * @return
	 * @throws Exception
	 */
	public DynamicExchangeEntity query(Integer tenantId, String dispatchNo, String branchCode) throws Exception;

	/**
	 * 添加派车信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属网点编码
	 * @param userId 操作人ID
	 * @param entity 派车动态实体对象
	 * @return true:新增成功 false:新增失败
	 */
	public boolean insert(Integer tenantId, String branchCode, Integer userId, DynamicExchangeEntity entity) throws Exception;

	/**
	 * 更新派车信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属网点编码
	 * @param userId 操作人ID
	 * @param entity 派车动态实体对象
	 * @return true:更新成功 false:更新失败
	 */
	public boolean update(Integer tenantId, String branchCode, Integer userId, DynamicExchangeEntity entity) throws Exception;

	/**
	 * 根据租户ID、出车编号查询派车记录
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @return 返回实体对象
	 */
	public PickupDispatch findPickupDispatchByKey(Integer tenantId, String dispatchNo) throws Exception;
}
