/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.backpaid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 回付DAO
 *
 * @author wolf.lang
 */
public interface IBackPaidDao extends ITbmsMarker {

	/**
	 * 查询回付单列表
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findBackPaidList(Map<String, Object> params);

	/**
	 * 通过编号查询回付明细
	 *
	 * @param tenantId
	 * @param backPaidListNo
	 * @return
	 */
	List<String> findBackPaidDetailById(@Param("tenantId") Integer tenantId, @Param("backPaidListNo") Object backPaidListNo);

	/**
	 * 更新回付信息
	 *
	 * @param entity
	 */
	void update(Object entity);

	/**
	 * 添加回付信息
	 *
	 * @param entity
	 */
	void insert(IDynamicEntity entity);

	/**
	 * 查询运单集合
	 *
	 * @param params
	 * @return
	 */
	List<? extends IDynamicEntity> findWaybills(Map<String, Object> params);

	/**
	 * 插入detail
	 *
	 * @param params
	 */
	void insertDetail(Map<String, Object> params);

	/**
	 * 回付现金收入查询
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findBackPaidCash(Map<String, Object> params);

	/**
	 * 收款单的查询
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findCollectOrder(Map<String, Object> params);

	/**
	 * 插入收款单
	 *
	 * @param entity
	 */
	void insertCollectOrder(IDynamicEntity entity);

	/**
	 * 查询修改的List
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findBackPaidModifyList(Map<String, Object> params);

	/**
	 * 删除detail信息
	 *
	 * @param params
	 */
	void deleteDetail(Map<String, Object> params);

	/**
	 * 删除回付主表数据
	 *
	 * @param params
	 */
	void delete(Map<String, Object> params);

	/**
	 * 查询收款信息
	 *
	 * @param params
	 * @return
	 */
	List<IDynamicEntity> findCollector(Map<String, Object> params);

	/**
	 * 通过运单编号查找回付单明细
	 *
	 * @param tenantId -租户ID
	 * @param wayBillNo -运单编号
	 * @return
	 */
	String findBywayBillNo(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo);

	/**
	 * 通过回付单号查找回付单
	 *
	 * @param params
	 * @return
	 */
	HashMap<String, Object> findBybackPaidListNo(Map<String, Object> params);

	/**
	 * 修改回付清单的实收金额
	 *
	 * @param tenantId -租户ID
	 * @param backPaidListId -回付单ID
	 * @param paidAmount -实收金额
	 */
	public void updatePaidAmount(@Param("tenantId") Integer tenantId, @Param("backPaidListId") Integer backPaidListId,
			@Param("paidAmount") Double paidAmount);

	/**
	 * 获取
	 *
	 * @param entity
	 * @return
	 */
	public Map<String, Object> findBackPaid(IDynamicEntity entity);

	/**
	 * 修改未核销月结单金额
	 *
	 * @param params
	 */
	public void calculateUnVerifyPaidAmount(Map<String, Object> params);
}