/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.allocation.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.allocation.entity.Allocation;
import com.chenlai.cloud.wms.stockin.allocation.entity.AllocationDetail;

/**
 * 上架预分配详细信息
 *
 * @author Bill XU
 */
public interface IAllocationDetailDao extends IWbmsMarker {

	// @@check 缺失tenantid参数 - Tony
	/**
	 * 根据入库订单编号查询上架于分配详细信息
	 *
	 * @param orderId
	 * @return
	 * @author Bill XU
	 */
	public List<AllocationDetail> findDetailById(@Param("tenantId") Integer tenantId, @Param("orderId") String orderId);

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
	 * @param allocation 分配主表数据列表
	 * @return 返回主键ID
	 */
	public Integer addAllocation(Allocation allocation);

}
