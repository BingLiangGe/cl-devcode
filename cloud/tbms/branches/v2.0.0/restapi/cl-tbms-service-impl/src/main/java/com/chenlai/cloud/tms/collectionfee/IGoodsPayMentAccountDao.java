/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.collectionfee;

import java.util.List;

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
}
