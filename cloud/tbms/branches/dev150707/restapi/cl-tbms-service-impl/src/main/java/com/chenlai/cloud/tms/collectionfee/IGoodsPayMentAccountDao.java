/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.collectionfee;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 代收货款台帐Dao接口
 *
 * @author jerry.chen
 */
public interface IGoodsPayMentAccountDao extends ITbmsMarker {

	/**
	 * 新增代收货款台帐
	 *
	 * @param account
	 */
	public void add(GoodsPaymentAccount account);

	/**
	 * 修改代收货款台帐
	 *
	 * @param account
	 */
	public void update(GoodsPaymentAccount account);

	/**
	 * 修改代收货款台帐
	 *
	 * @param account
	 */
	public void updateReceive(GoodsPaymentAccount account);

	/**
	 * 查询代收货款台帐
	 *
	 * @param account
	 * @return List<GoodsPaymentAccount>
	 */
	public List<GoodsPaymentAccount> find(GoodsPaymentAccount account);

	/**
	 * 查找货款登记
	 *
	 * @param account
	 * @return List<GoodsPaymentAccount>
	 */
	public List<GoodsPaymentAccount> findCollectAccount(GoodsPaymentAccount account);

	/**
	 * 根据运单号查找代收货款台账表
	 *
	 * @param tenantId
	 * @param waybillNo
	 * @return List<GoodsPaymentAccount>
	 */
	public List<GoodsPaymentAccount> findAccountByWaybillNo(@Param("tenantId") Integer tenantId, @Param("waybillNo") String waybillNo);

	/**
	 * 根据租户ID和运单号批量更改应付货款
	 *
	 * @param tenantId : 租户id
	 * @param waybillNo : 运单编号
	 * @param payAmount ： 应付货款
	 */
	public void updatePayAmount(@Param("tenantId") Integer tenantId, @Param("waybillNo") String waybillNo, @Param("payAmount") Double payAmount);

	/**
	 * 更新路由
	 *
	 * @param tenantId
	 * @param waybillNo
	 * @param routeBranchStr
	 */
	public void updateRoute(@Param("tenantId") Integer tenantId, @Param("waybillNo") String waybillNo, @Param("routeBranchStr") String routeBranchStr);
}
