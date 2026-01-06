/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 中心收款单管理服务层
 *
 * @author infi.wang
 */
public interface ICollectOrderService {

	/**
	 *
	 * 保存中心收款单
	 *
	 * @param tenantId 租户编号
	 * @param branchCode 用户所属网点编号
	 * @param userId 用户ID
	 * @param collectOrderBoCode 中心收款单业务编码
	 * @param entity 中心收款单数据
	 * @return
	 */
	public String save(Integer tenantId, String branchCode, Integer userId, String collectOrderBoCode, DynamicExchangeEntity entity);

	/**
	 *
	 * 查询收款单数据
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param includeChildBranch 查询是否包括下级网点 0不包括 1包括
	 * @param collectOrderNos 收款编号数组
	 * @param collectType 收款类型（收入种类）
	 * @param payMethod 收款方式
	 * @param collectTimeStart 订单创建开始时间
	 * @param collectTimeEnd 订单创建结束时间
	 * @return 返回收款单列表
	 */
	public List<CollectOrderStaticEntity> findCollectOrderByCriteria(Integer tenantId, String branchCode, Integer includeChildBranch,
			List<String> collectOrderNos, Integer collectType, Integer payMethod, Date collectTimeStart, Date collectTimeEnd, String collectBranch);

	/**
	 *
	 * 查询月结表和回付表中的客户信息
	 *
	 * @param tenantId 租户编号
	 * @return 客户数据
	 */
	public List<IDynamicEntity> findCustomerByMonthlyBillAndBackpaid(Integer tenantId);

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
	 * 查询月结信息(中心收款管理核销时找最后一条数据)
	 *
	 * @param tenantId 租户编号
	 * @param monthlyBillNo 月结单号
	 * @return 月结数据
	 */
	public List<IDynamicEntity> findLastMonthlyBill(String monthlyBillNo, Integer tenantId);

	/**
	 *
	 * 查询回付信息(中心收款管理核销时找最后一条数据)
	 *
	 * @param tenantId 租户编号
	 * @param monthlyBillNo 回付单号
	 * @return 回付数据
	 */
	public List<IDynamicEntity> findLastBackPaid(String backPaidNo, Integer tenantId);

	/**
	 *
	 * 查询回付信息
	 *
	 * @param tenantId 租户编号
	 * @return 回付数据
	 */
	public List<IDynamicEntity> findBackPaid(Integer tenantId);

	/**
	 *
	 * 查询中心收款单统计数据
	 *
	 * @param tenantId 租户编号
	 * @param branchCode 当前登录网点编码
	 * @param entity 查询条件对象
	 * @return 收款单统计数据
	 */
	public List<IDynamicEntity> findOrderCount(Integer tenantId, String branchCode, DynamicExchangeEntity entity);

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
	public int deleteCollectOrder(Integer tenantId, String collectOrderNo);
}
