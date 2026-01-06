/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.stowage.topeerorderdetail;

import java.util.List;

/**
 * 转同行运单明细服务接口
 *
 * @author Summer.Wu
 */
public interface IToPeerOrderDetailService {

	/**
	 * 添加转同行明细对象
	 *
	 * @param toPeerOrderDetail 转同行明细对象作为参数
	 */
	public void insertToPeerOrderDetail(ToPeerOrderDetail toPeerOrderDetail);

	/**
	 * 查询转同行运单编号
	 *
	 * @param toPeerOrderDetail 转同行明细对象作为参数
	 * @return List<toPeerOrderDetail>
	 */
	public List<ToPeerOrderDetail> findToPeerOrderDetail(ToPeerOrderDetail toPeerOrderDetail);

	/**
	 * 验证运单编号在转同行运单明细表里是否已经存在
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单编号
	 * @return Boolean result 返回一个布尔值结果
	 */
	public Boolean confirmWayBillNo(int tenantId, String wayBillNo);

	/**
	 * 通过转同行运单号删除
	 *
	 * @param toPeerOrderNo -转同行单号
	 * @param tenantId -租户ID
	 */
	public void deleteEntityByToPeerOrderNo(String toPeerOrderNo, Integer tenantId);

}
