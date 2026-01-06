/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.topeerorder;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 转同行运单dao
 *
 * @author Summer.Wu
 */

public interface IToPeerOrderDao extends ITbmsMarker {

	/**
	 * 添加转同行运单记录
	 *
	 */
	public void insertToPeerOrder(ToPeerOrder toPeerOrder);

	/**
	 * 模糊查询转同行运单信息
	 *
	 * @param topeerorder 转同行信息对象作为参数
	 */
	public List<ToPeerOrder> findToPeerOrder(ToPeerOrder toPeerOrder);

	/**
	 * 通过转同行运单号删除
	 *
	 * @param toPeerOrderNo -转同行单号
	 * @param tenantId -租户ID
	 */
	public void deleteEntityByToPeerOrderNo(@Param("toPeerOrderNo") String toPeerOrderNo, @Param("tenantId") Integer tenantId);

	/**
	 * 通过转同行单号查询
	 *
	 * @param toPeerOrder
	 * @return
	 */
	public ToPeerOrder findByToPeerOrderNo(ToPeerOrder toPeerOrder);

}
