/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.allocation.service;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.wms.stockin.allocation.entity.Allocation;
import com.chenlai.cloud.wms.stockin.allocation.entity.AllocationDetail;

/**
 * 上架预分配详细信息服务类
 *
 * @author Bill XU
 */
public interface IAllocationDetailService {

	/**
	 * 根据入库订单号查询预分配信息
	 *
	 * @param orderId
	 * @return
	 * @author Bill XU
	 */
	public List<AllocationDetail> getAllocationDetailById(Integer tenantId, String orderId);

	/**
	 *
	 * 保存预分配的商品数据
	 *
	 * @param sessionUser 当前用户对象
	 * @param entity 保存数据对象
	 * @param allocationCode 分配编号（单号规则自动生成）
	 */
	public void saveGoodsFromAllocation(UserSession sessionUser, DynamicExchangeEntity entity, String allocationCode);

	/**
	 *
	 * 保存入库确认数据
	 *
	 * @param sessionUser 当前用户对象
	 * @param entity 保存数据对象
	 * @param allocationCode 分配编号（单号规则自动生成）
	 */
	public void saveGoodsFromStockDetail(UserSession sessionUser, DynamicExchangeEntity entity, String allocationCode);

	/**
	 *
	 * 新增分配明细表数据
	 *
	 * @param allocationDetails 分配明细数据列表
	 */
	public void addAllocationDetail(List<AllocationDetail> allocationDetails);

	/**
	 *
	 * 新增分配主表数据
	 *
	 * @param allocations 分配主表数据列表
	 */
	public void addAllocation(Allocation allocations);
}
