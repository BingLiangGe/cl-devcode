/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 中心收款管理DAO层
 *
 * @author infi.wang
 */
public interface ICollectOrderDao extends ITbmsMarker {
	/**
	 *
	 * 查询收款单数据
	 *
	 * @param tenantId 租户Id
	 * @param branchCode 网点编号
	 * @param includeChildBranch 查询是否包括下级网点 0不包括 1包括
	 * @param collectOrderNos 收款编号数组
	 * @param collectType 收款类型（收入种类）
	 * @param payMethod TODO
	 * @param collectTimeStart 订单创建开始时间
	 * @param collectTimeEnd 订单创建结束时间
	 * @return 返回收款单列表
	 */
	public List<CollectOrderStaticEntity> findCollectOrderByCriteria(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("includeChildBranch") Integer includeChildBranch, @Param("collectOrderNos") List<String> collectOrderNos,
			@Param("collectType") Integer collectType, @Param("payMethod") Integer payMethod, @Param("collectTimeStart") Date collectTimeStart,
			@Param("collectTimeEnd") Date collectTimeEnd, @Param("collectBranch") String collectBranch);

	/**
	 *
	 * 查询月结表和回付表中的客户信息
	 *
	 * @param tenantId 租户编号
	 * @return 客户数据
	 */
	public List<IDynamicEntity> findCustomerByMonthlyBillAndBackpaid(@Param("tenantId") Integer tenantId);

	/**
	 *
	 * 查询月结信息
	 *
	 * @param tenantId 租户编号
	 * @return 月结数据
	 */
	public List<IDynamicEntity> findMonthlyBill(Integer tenantId);

	/**
	 *
	 * 查询月结信息(中心收款管理核销时，查找最后条数据)
	 *
	 * @param tenantId 租户编号
	 * @param monthlyBillNo 月结单号
	 * @return 月结数据
	 */
	public List<IDynamicEntity> findLastMonthlyBill(@Param("monthlyBillNo") String monthlyBillNo, @Param("tenantId") Integer tenantId);

	/**
	 *
	 * 查询回付信息(中心收款管理核销时，查找最后条数据)
	 *
	 * @param tenantId 租户编号
	 * @param monthlyBillNo 回付单号
	 * @return 月结数据
	 */
	public List<IDynamicEntity> findLastBackPaid(@Param("BackPaidNo") String BackPaidNo, @Param("tenantId") Integer tenantId);

	/**
	 *
	 * 查询回付信息
	 *
	 * @param tenantId 租户编号
	 * @return 回付数据
	 */
	public List<IDynamicEntity> findBackPaid(@Param("tenantId") Integer tenantId);

	/**
	 *
	 * 查询中心收款单统计数据
	 *
	 * @param tenantId 租户编号
	 * @param branchCode 网点编号
	 * @param collectType 收入种类
	 * @param payMethod 收款方式
	 * @param collectTimeStart 查询开始时间
	 * @param collectTimeEnd 查询结束时间
	 * @return 收款单统计数据
	 */
	public List<IDynamicEntity> findOrderCount(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("collectType") Integer collectType, @Param("payMethod") Integer payMethod, @Param("collectTimeStart") Date collectTimeStart,
			@Param("collectTimeEnd") Date collectTimeEnd);

	/**
	 * 根据单号查询
	 *
	 * @param tenantId
	 * @param collectOrderNo
	 * @return
	 */
	public CollectOrderStaticEntity findByOrderNo(@Param("tenantId") Integer tenantId, @Param("collectOrderNo") String collectOrderNo);

	/**
	 * 根据单号修改
	 *
	 * @param entity
	 */
	public void updateByOrderNo(Object entity);

	/**
	 * 根据租户ID、收款单号删除唯一的收款明细记录
	 *
	 * @param tenantId 租户ID
	 * @param collectOrderNo 收款单号
	 * @return
	 */
	public int deleteCollectOrder(@Param("tenantId") Integer tenantId, @Param("collectOrderNo") String collectOrderNo);
}
