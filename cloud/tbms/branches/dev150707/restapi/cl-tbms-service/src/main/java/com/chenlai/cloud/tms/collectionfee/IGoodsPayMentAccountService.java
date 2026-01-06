/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.collectionfee;

import java.util.List;

/**
 * 代收货款台帐接口
 *
 * @author jerry.chen
 */
public interface IGoodsPayMentAccountService {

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
	public void update(List<GoodsPaymentAccount> accounts);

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
	 * 收款操作-修改状态为已收款，并且新增一条带付款的记录
	 *
	 * @param account
	 */
	public void updateReceive(List<GoodsPaymentAccount> accounts);

	/**
	 * 根据运单号查找代收货款台账表
	 *
	 * @param tenantId
	 * @param waybillNo
	 * @return List<GoodsPaymentAccount>
	 */
	public List<GoodsPaymentAccount> findAccountByWaybillNo(Integer tenantId, String waybillNo);

	/**
	 * 根据租户ID和运单号批量更改应付货款
	 *
	 * @param tenantId : 租户id
	 * @param waybillNo : 运单编号
	 * @param payAmount ： 应付货款
	 */
	public void updatePayAmount(Integer tenantId, String waybillNo, Double payAmount);
}
