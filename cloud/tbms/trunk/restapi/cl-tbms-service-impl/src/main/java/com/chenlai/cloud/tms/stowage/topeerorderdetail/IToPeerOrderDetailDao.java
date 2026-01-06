/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.stowage.topeerorderdetail;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 转同行运单明细DAO
 *
 * @author Summer.Wu
 */

public interface IToPeerOrderDetailDao extends ITbmsMarker {

	/**
	 * 添加转同行明细对象
	 *
	 * @param topeerorder 转同行明细对象作为参数
	 */
	public void insertToPeerOrderDetail(ToPeerOrderDetail toPeerOrderDetail);

	/**
	 * 查询转同行运单编号
	 *
	 * @param topeerorder 转同行明细对象作为参数
	 * @return List<Topeerorderdetail>
	 */
	public List<ToPeerOrderDetail> findToPeerOrderDetail(ToPeerOrderDetail toPeerOrderDetail);

	/**
	 * 通过转同行运单号删除
	 *
	 * @param toPeerOrderNo -转同行单号
	 * @param tenantId -租户ID
	 */
	public void deleteEntityByToPeerOrderNo(@Param("toPeerOrderNo") String toPeerOrderNo, @Param("tenantId") Integer tenantId);

}
