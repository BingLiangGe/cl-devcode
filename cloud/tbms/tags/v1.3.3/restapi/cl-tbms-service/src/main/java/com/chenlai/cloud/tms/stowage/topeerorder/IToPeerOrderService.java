/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.stowage.topeerorder;

import java.util.List;
import java.util.Map;

/**
 * 转同行运单服务接口
 *
 * @author Summer.Wu
 */
public interface IToPeerOrderService {

	/**
	 * 添加转同行信息对象
	 *
	 * @param toPeerOrder 转同行信息对象作为参数
	 */
	public void insertToPeerOrder(ToPeerOrder toPeerOrder);

	/**
	 * 模糊查询转同行运单信息
	 *
	 * @param simpleCriteriaMap -Map查询数据集
	 * @param branchCode -网点编号
	 * @param tenantId -租户ID
	 * @return List<ToPeerOrder> -List转同行实体集合
	 */
	public List<ToPeerOrder> findToPeerOrder(Map<String, Object> simpleCriteriaMap, String branchCode, int tenantId);

	/**
	 * 保存转同行运单信息
	 *
	 * @param toPeerOrder -转同行实体
	 * @param toPeerOrderNo -转同行单号
	 * @param tenantId -租户ID
	 * @param branchCode -网点ID
	 * @param userId -用户ID
	 */
	public void saveToPeerOrder(ToPeerOrder toPeerOrder, String toPeerOrderNo, Integer tenantId, String branchCode, Integer userId);

	/**
	 * 保存转同行运单和转同行运单详细信息
	 *
	 * @param insertRows -List转同行实体集合
	 * @param branchCode -网点编号
	 * @param tenantId -租户ID
	 * @param userId -用户ID
	 */
	public void saveToPeerOrderAndDetail(List<ToPeerOrder> insertRows, String branchCode, int tenantId, int userId);

	/**
	 * 验证转同行运单库存与改运单是否已转出
	 *
	 * @param insertRows -转同行实体集
	 * @param innerCode -网点内部编码
	 * @param tenantId -租户ID
	 * @param branchCode 登录网点
	 * @return Map<String, Object> -返回一个结果集
	 */
	public Map<String, Object> confirmStockAndWayBillNo(List<ToPeerOrder> insertRows, String innerCode, int tenantId, String branchCode);

	/**
	 * 修改转同行运单和转同行运单详细信息
	 *
	 * @param insertRows -List转同行实体集合
	 * @param branchCode -网点编号
	 * @param tenantId -租户ID
	 * @param userId -用户ID
	 */
	public Map<String, Object> updateToPeerOrderDetail(List<ToPeerOrder> updateRows, String branchCode, String innerCode, int tenantId, int userId);

	/**
	 * 删除转同行运单及明细
	 *
	 * @param toPeerOrderNo -转同行单号
	 * @param tenantId -租户ID
	 */
	public void deleteToPeerOrderAndDetail(String toPeerOrderNo, Integer tenantId);

}
